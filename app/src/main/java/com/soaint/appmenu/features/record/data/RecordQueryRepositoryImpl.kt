package com.soaint.appmenu.features.record.data

import com.soaint.appmenu.core.toDomain
import com.soaint.appmenu.core.toEntity
import com.soaint.appmenu.core.toRequestDTO
import com.soaint.appmenu.features.record.data.local.dao.RecordQueryDAO
import com.soaint.appmenu.features.record.query.domain.RecordRepository
import com.soaint.appmenu.features.record.query.domain.model.RecordsQuery
import com.soaint.appmenu.network.ApiNetwork
import com.soaint.appmenu.network.model.NetworkResult
import com.soaint.appmenu.network.safeApiCall
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import retrofit2.HttpException
import javax.inject.Inject

class RecordQueryRepositoryImpl @Inject constructor(private val apiRemote: ApiNetwork,
                                                    private val dao: RecordQueryDAO
): RecordRepository {

    override suspend fun syncRecords() {

        val response = safeApiCall(){
            val response = apiRemote.getRecords()

            if (!response.isSuccessful) {
                throw HttpException(response)
            }

            val dto = response.body()
                ?: throw IllegalStateException("Body vacío")

            dto.data
        }

        if (response is NetworkResult.Success) {
            val listEntity = response.data.map { it.toEntity() }
            dao.saveRecord(listEntity)
        }

    }

    override fun getRecords(): Flow<NetworkResult<List<RecordsQuery>>> {
        return dao.getRecords()
            .map {
                it.map { entity ->
                    entity.toDomain()
                }
            }.map { NetworkResult.Success(it) }
    }

    override suspend fun createRecord(record: RecordsQuery): NetworkResult<String> {
        val response = safeApiCall {
            val response = apiRemote.recordcreation(
                record.toRequestDTO()
            )

            if (!response.isSuccessful) {
                throw HttpException(response)
            }

            val dto = response.body()
                ?: throw IllegalStateException("Body vacío")

            dto.data
        }

        if (response is NetworkResult.Success) {
            dao.saveRecord(
                listOf(record.toEntity())
            )
        }

        return response
    }

}