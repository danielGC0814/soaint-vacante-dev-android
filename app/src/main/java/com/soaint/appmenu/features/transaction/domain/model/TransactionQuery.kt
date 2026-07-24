package com.soaint.appmenu.features.transaction.domain.model

data class TransactionQuery (
    val id: Int,
    val date: String,
    val status: String,
    val description: String,
    val noTransaction: String,
    val typeCard: String,
    val brandCard: String
)