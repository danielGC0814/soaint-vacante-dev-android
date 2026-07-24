package com.soaint.appmenu.network

import com.google.gson.Gson
import com.soaint.appmenu.core.MessageError
import com.soaint.appmenu.network.model.ErrorResponse
import com.soaint.appmenu.network.model.NetworkResult
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import retrofit2.HttpException
import java.io.IOException
import java.net.SocketTimeoutException
import java.net.UnknownHostException

suspend inline fun <T> safeApiCall(
    crossinline apiCall: suspend () -> T
): NetworkResult<T> {

    return withContext(Dispatchers.IO) {

        try {

            val result = apiCall()

            NetworkResult.Success(result)

        } catch (e: HttpException) {

            val errorBody =
                e.response()?.errorBody()?.string()

            val errorDto =
                Gson().fromJson(
                    errorBody,
                    ErrorResponse::class.java
                )

            NetworkResult.Error(
                message = errorDto?.message
                    ?: MessageError.UNKNOWN.description

            )

        } catch (e: UnknownHostException) {

            NetworkResult.Error(

                message = MessageError.FAIL_NETWORK.description

            )

        } catch (e: SocketTimeoutException) {

            NetworkResult.Error(

                message = MessageError.TIMEOUT.description

            )

        } catch (e: IOException) {

            NetworkResult.Error(

                message = MessageError.ERROR_NETWORK.description

            )

        } catch (e: Exception) {

            NetworkResult.Error(

                message = e.message ?: MessageError.ERROR.description

            )

        }

    }

}