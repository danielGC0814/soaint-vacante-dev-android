package com.soaint.appmenu.features.record.creation.domain

import com.soaint.appmenu.features.record.query.domain.RecordRepository
import com.soaint.appmenu.features.record.query.domain.model.RecordsQuery
import com.soaint.appmenu.network.model.NetworkResult
import javax.inject.Inject

class RecordCreationUseCase @Inject constructor(
    private val repository: RecordRepository
){

    suspend operator fun invoke(
        name: String,
        age: Int,
        levelOfEducation: String
    ): NetworkResult<String> {
        return repository.createRecord(
            RecordsQuery(
                name = name,
                age = age,
                levelOfEducation = levelOfEducation

            )
        )
    }

}