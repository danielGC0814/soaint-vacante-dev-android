package com.soaint.appmenu.features.record.creation.presentation

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.soaint.appmenu.features.record.creation.domain.RecordCreationUseCase
import com.soaint.appmenu.network.model.NetworkResult
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class RecordCreationViewModel @Inject constructor(
    private val recordCreationUseCase: RecordCreationUseCase
): ViewModel() {

    var uiState by mutableStateOf(RecordCreationUiState())
        private set

    fun onNameChange(value: String) {
        uiState = uiState.copy(
            name = value
        )
    }

    fun onAgeChange(value: String) {
        val finVal = if(value.isEmpty()) {"0"}else{value}
        uiState = uiState.copy(
            age = finVal.toInt()
        )
    }

    fun levelOfEducationChange(value: String) {
        uiState = uiState.copy(
            levelOfEducation = value
        )
    }

    fun saveRecord(
        onSuccess: () -> Unit
    ) {
        viewModelScope.launch {
            uiState = uiState.copy(
                isLoading = true
            )

            when (
                recordCreationUseCase(
                    name = uiState.name,
                    age = uiState.age,
                    levelOfEducation = uiState.levelOfEducation
                )
            ) {
                is NetworkResult.Success -> {
                    uiState = uiState.copy(
                        isLoading = false
                    )
                    onSuccess()
                }
                is NetworkResult.Error -> {

                    uiState = uiState.copy(

                        isLoading = false,

                        error = "Ocurrió un error"
                    )
                }

                else -> {
                    uiState = uiState.copy(

                        isLoading = false,

                        error = "Ocurrió un error"
                    )
                }
            }
        }
    }

}