package com.soaint.appmenu.features.transaction.presentation

import com.soaint.appmenu.features.transaction.presentation.model.TransactionUI

data class TransactionUiState(
    val isLoading: Boolean = false,

    val transactions: List<TransactionUI> = emptyList(),

    val error: String? = null
)