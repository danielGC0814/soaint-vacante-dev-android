package com.soaint.appmenu.features.login.data

import com.soaint.appmenu.core.security.TokenManager
import com.soaint.appmenu.core.toDTO
import com.soaint.appmenu.core.toDomain
import com.soaint.appmenu.features.login.domain.LoginRepository
import com.soaint.appmenu.features.login.domain.model.LoginRequest
import com.soaint.appmenu.features.login.domain.model.LoginResponse
import com.soaint.appmenu.network.ApiNetwork
import com.soaint.appmenu.network.model.NetworkResult
import com.soaint.appmenu.network.safeApiCall
import kotlinx.coroutines.flow.Flow
import retrofit2.HttpException
import javax.inject.Inject

class LoginRepositoryImpl @Inject constructor(private val apiRemote: ApiNetwork,
                                              private val tokenManager: TokenManager): LoginRepository {

    override val userToken: Flow<String> = tokenManager.getAccessToken()

    override suspend fun login(request: LoginRequest): NetworkResult<LoginResponse> {

        val response = safeApiCall(){
            val response = apiRemote.login(request.toDTO())

            if (!response.isSuccessful) {
                throw HttpException(response)
            }

            val dto = response.body()
                ?: throw IllegalStateException("Body vacío")

            dto.data.toDomain()
        }

        if (response is NetworkResult.Success) {

            val loginResponse = response.data
            val token = loginResponse.token

            tokenManager.saveTokens(token)
        }

        return response
    }
}