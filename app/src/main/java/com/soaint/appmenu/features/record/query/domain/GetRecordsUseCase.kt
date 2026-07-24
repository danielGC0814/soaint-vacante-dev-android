package com.soaint.appmenu.features.record.query.domain

import com.soaint.appmenu.features.record.query.domain.model.RecordsQuery
import com.soaint.appmenu.network.model.NetworkResult
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.emitAll
import kotlinx.coroutines.flow.flow
import javax.inject.Inject

class GetRecordsUseCase @Inject constructor(
    private val repository: RecordRepository
){
    operator fun invoke(): Flow<NetworkResult<List<RecordsQuery>>> = flow {

        repository.syncRecords()

        emitAll(
            repository.getRecords()
        )

    }

}