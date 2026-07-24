package com.soaint.appmenu.features.transaction.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName="transactionTab")
data class TransactionEntity (
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val date: String,
    val status: String,
    val description: String,
    val noTransaction: String,
    val typeCard: String,
    val brandCard: String
)