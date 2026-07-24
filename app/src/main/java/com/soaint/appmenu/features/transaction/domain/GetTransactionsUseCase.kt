package com.soaint.appmenu.features.transaction.domain

import com.soaint.appmenu.features.transaction.domain.model.TransactionQuery
import com.soaint.appmenu.network.model.NetworkResult
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.emitAll
import kotlinx.coroutines.flow.flow
import javax.inject.Inject

class GetTransactionsUseCase @Inject constructor(
    private val repository: TransactionRepository
){

    operator fun invoke(): Flow<NetworkResult<List<TransactionQuery>>> = flow {

        repository.syncTransactions()

        emitAll(
            repository.getTransactions()
        )

    }

}