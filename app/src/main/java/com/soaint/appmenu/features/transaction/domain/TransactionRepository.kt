package com.soaint.appmenu.features.transaction.domain

import com.soaint.appmenu.features.record.query.domain.model.RecordsQuery
import com.soaint.appmenu.features.transaction.domain.model.TransactionQuery
import com.soaint.appmenu.network.model.NetworkResult
import kotlinx.coroutines.flow.Flow

interface TransactionRepository {

    suspend fun syncTransactions()

    fun getTransactions(): Flow<NetworkResult<List<TransactionQuery>>>

}