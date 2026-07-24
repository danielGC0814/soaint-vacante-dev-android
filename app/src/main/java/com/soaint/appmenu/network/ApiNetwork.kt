package com.soaint.appmenu.network

import com.soaint.appmenu.features.login.data.remote.LoginRequestDTO
import com.soaint.appmenu.features.login.data.remote.LoginResponseDTO
import com.soaint.appmenu.features.record.data.remote.RecordCreationRequestDTO
import com.soaint.appmenu.features.record.data.remote.RecordQueryResponseDTO
import com.soaint.appmenu.features.transaction.data.remote.TransactionResponseDTO
import com.soaint.appmenu.network.model.ResponseGlobal
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST

interface ApiNetwork {

    @POST("soaint/login")
    suspend fun login(@Body loginRequest: LoginRequestDTO): Response<ResponseGlobal<LoginResponseDTO>>

    @POST("soaint/recordcreation")
    suspend fun recordcreation(@Body request: RecordCreationRequestDTO): Response<ResponseGlobal<String>>

    @GET("soaint/getRecords")
    suspend fun getRecords(): Response<ResponseGlobal<List<RecordQueryResponseDTO>>>

    @GET("soaint/getTransactions")
    suspend fun getTransactions(): Response<ResponseGlobal<List<TransactionResponseDTO>>>

}