package com.soaint.appmenu.features.transaction.presentation

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.soaint.appmenu.core.toUI
import com.soaint.appmenu.features.transaction.domain.GetTransactionsUseCase
import com.soaint.appmenu.network.model.NetworkResult
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class TransactionViewModel @Inject constructor(
    private val getTransactionsUseCase: GetTransactionsUseCase
) : ViewModel() {

    var uiState by mutableStateOf(TransactionUiState())
        private set

    init {
        uiState = uiState.copy(
            isLoading = true,
            transactions = emptyList(),
            error = null
        )
        loadRecords()
    }

    private fun loadRecords() {
        viewModelScope.launch {
            getTransactionsUseCase().collect { transactions ->

                when(transactions){

                    is NetworkResult.Loading -> {

                        uiState = uiState.copy(
                            isLoading = true
                        )

                    }

                    is NetworkResult.Success -> {

                        uiState = uiState.copy(
                            isLoading = false,
                            transactions = transactions.data.map { it.toUI() }
                        )

                    }

                    is NetworkResult.Error -> {

                        uiState = uiState.copy(
                            isLoading = false,
                            error = transactions.message
                        )

                    }

                }

            }
        }
    }

}