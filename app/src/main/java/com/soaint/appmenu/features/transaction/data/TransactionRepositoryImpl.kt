package com.soaint.appmenu.features.transaction.data

import com.soaint.appmenu.core.toDomain
import com.soaint.appmenu.core.toEntity
import com.soaint.appmenu.features.transaction.data.local.dao.TransactionDAO
import com.soaint.appmenu.features.transaction.domain.TransactionRepository
import com.soaint.appmenu.features.transaction.domain.model.TransactionQuery
import com.soaint.appmenu.network.ApiNetwork
import com.soaint.appmenu.network.model.NetworkResult
import com.soaint.appmenu.network.safeApiCall
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import retrofit2.HttpException
import javax.inject.Inject

class TransactionRepositoryImpl @Inject constructor(private val apiRemote: ApiNetwork,
                                                    private val dao: TransactionDAO
): TransactionRepository {

    override suspend fun syncTransactions() {

        val response = safeApiCall(){
            val response = apiRemote.getTransactions()

            if (!response.isSuccessful) {
                throw HttpException(response)
            }

            val dto = response.body()
                ?: throw IllegalStateException("Body vacío")

            dto.data
        }

        if (response is NetworkResult.Success) {
            val listEntity = response.data.map { it.toEntity() }
            dao.saveTransaction(listEntity)
        }

    }

    override fun getTransactions(): Flow<NetworkResult<List<TransactionQuery>>> {
        return dao.getTransactions()
            .map {
                it.map { entity ->
                    entity.toDomain()
                }
            }.map { NetworkResult.Success(it) }
    }
}