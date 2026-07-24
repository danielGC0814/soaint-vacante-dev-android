package com.soaint.appmenu.network

import com.google.gson.Gson
import com.soaint.appmenu.network.model.ErrorResponse
import com.soaint.appmenu.network.model.NetworkResult
import retrofit2.HttpException
import javax.inject.Inject
import javax.inject.Singleton
import kotlin.jvm.java

@Singleton
class ErrorParser @Inject constructor(private val gson: Gson) {
    fun parse(exception: HttpException): NetworkResult.Error {

        val json = exception.response()
            ?.errorBody()
            ?.string()

        val dto = gson.fromJson(
            json,
            ErrorResponse::class.java
        )

        return NetworkResult.Error(
            dto.message
        )

    }
}