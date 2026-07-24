package com.soaint.appmenu.features.record.query.presentation

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.soaint.appmenu.core.TpRol
import com.soaint.appmenu.core.security.TokenManager
import com.soaint.appmenu.core.toDomain
import com.soaint.appmenu.core.toUI
import com.soaint.appmenu.features.record.query.domain.DeleteRecordUseCase
import com.soaint.appmenu.features.record.query.domain.GetRecordsUseCase
import com.soaint.appmenu.features.record.query.presentation.model.RecordUi
import com.soaint.appmenu.network.model.NetworkResult
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class RecordQueryViewModel @Inject constructor(
    private val getRecordsUseCase: GetRecordsUseCase,
    private val deleteRecordUseCase: DeleteRecordUseCase,
    private val tokenManager: TokenManager
) : ViewModel() {

    var uiState by mutableStateOf(RecordQueryUiState())
        private set

    init {
        uiState = uiState.copy(
            isLoading = true,
            records = emptyList(),
            error = null
        )
        loadRecords()
        isSupervisor()
    }

    private fun isSupervisor(){
        val token = tokenManager.getRole()
        val tpRol = TpRol.findFromDescription(token) ?: TpRol.OPERADOR
        uiState = uiState.copy(
            isSupervisor = tpRol == TpRol.SUPERVISOR
        )
    }

    fun deletRegister(uiData: RecordUi){
        viewModelScope.launch {
            deleteRecordUseCase(uiData.toDomain())
        }
    }

    private fun loadRecords() {
        viewModelScope.launch {
            getRecordsUseCase().collect { records ->

                when(records){

                    is NetworkResult.Loading -> {

                        uiState = uiState.copy(
                            isLoading = true
                        )

                    }

                    is NetworkResult.Success -> {

                        uiState = uiState.copy(
                            isLoading = false,
                            records = records.data.map { it.toUI() }
                        )

                    }

                    is NetworkResult.Error -> {

                        uiState = uiState.copy(
                            isLoading = false,
                            error = records.message
                        )

                    }

                }

            }
        }
    }

}