package com.soaint.appmenu.features.record.query.domain

import com.soaint.appmenu.features.record.query.domain.model.RecordsQuery
import com.soaint.appmenu.network.model.NetworkResult
import kotlinx.coroutines.flow.Flow

interface RecordRepository {

    suspend fun syncRecords()
    fun getRecords(): Flow<NetworkResult<List<RecordsQuery>>>

    suspend fun createRecord(record: RecordsQuery): NetworkResult<String>
}