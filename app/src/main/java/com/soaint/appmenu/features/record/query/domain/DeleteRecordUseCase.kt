package com.soaint.appmenu.features.record.query.domain

import com.soaint.appmenu.core.toEntity
import com.soaint.appmenu.features.record.data.local.dao.RecordQueryDAO
import com.soaint.appmenu.features.record.query.domain.model.RecordsQuery
import com.soaint.appmenu.network.model.NetworkResult
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import javax.inject.Inject

class DeleteRecordUseCase @Inject constructor(
    private val dao: RecordQueryDAO
){
    operator fun invoke(dataDomain: RecordsQuery): Flow<NetworkResult<String>> = flow {
        dao.delete(dataDomain.toEntity())
        emit(value = NetworkResult.Success("Registro eliminado"))
    }

}