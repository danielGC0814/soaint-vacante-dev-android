package com.soaint.appmenu.core

import com.soaint.appmenu.features.login.data.remote.LoginRequestDTO
import com.soaint.appmenu.features.login.data.remote.LoginResponseDTO
import com.soaint.appmenu.features.login.domain.model.LoginRequest
import com.soaint.appmenu.features.login.domain.model.LoginResponse
import com.soaint.appmenu.features.record.data.local.entity.RecordQueryEntity
import com.soaint.appmenu.features.record.data.remote.RecordCreationRequestDTO
import com.soaint.appmenu.features.record.data.remote.RecordQueryResponseDTO
import com.soaint.appmenu.features.record.query.domain.model.RecordsQuery
import com.soaint.appmenu.features.record.query.presentation.model.RecordUi
import com.soaint.appmenu.features.transaction.data.local.entity.TransactionEntity
import com.soaint.appmenu.features.transaction.data.remote.TransactionResponseDTO
import com.soaint.appmenu.features.transaction.domain.model.TransactionQuery
import com.soaint.appmenu.features.transaction.presentation.model.TransactionUI

fun LoginRequest.toDTO() =
    LoginRequestDTO(usuario = usuario, passwd = passwd)

fun LoginResponseDTO.toDomain() =
    LoginResponse(rol = rol, token = token)

fun RecordsQuery.toEntity() = RecordQueryEntity(
    name = name, age = age, levelOfEducation = levelOfEducation)

fun RecordsQuery.toDTO() = RecordQueryResponseDTO(id = id?:0,
    name = name, age = age, levelOfEducation = levelOfEducation)

fun RecordsQuery.toRequestDTO() = RecordCreationRequestDTO(
    name = name, age = age, levelOfEducation = levelOfEducation)

fun RecordQueryEntity.toDomain() = RecordsQuery(id = id,
    name = name, age = age, levelOfEducation = levelOfEducation)

fun RecordQueryResponseDTO.toEntity() = RecordQueryEntity(id = id,
    name = name, age = age, levelOfEducation = levelOfEducation)

fun RecordUi.toDomain() = RecordsQuery(id = id,
    name = name, age = age, levelOfEducation = levelOfEducation)

fun RecordsQuery.toUI() = RecordUi(id = id?:0,
    name = name, age = age, levelOfEducation = levelOfEducation)


fun TransactionResponseDTO.toEntity() = TransactionEntity(id = 0,
    date = date,
    status = status,
    description = description,
    noTransaction = noTransaction,
    typeCard= typeCard,
    brandCard = brandCard
    )

fun TransactionEntity.toDomain() = TransactionQuery(
    id=id,
    date = date,
    status = status,
    description = description,
    noTransaction = noTransaction,
    typeCard= typeCard,
    brandCard = brandCard
)

fun TransactionQuery.toUI() = TransactionUI(
    id = id,
    date = date,
    status = status,
    description = description,
    noTransaction = noTransaction,
    typeCard= typeCard,
    brandCard = brandCard
)




