package com.soaint.appmenu.features.transaction.presentation.model

data class TransactionUI (
    val id: Int,
    val date: String,
    val status: String,
    val description: String,
    val noTransaction: String,
    val typeCard: String,
    val brandCard: String
)