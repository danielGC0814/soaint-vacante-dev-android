package com.soaint.appmenu.features.login.domain

import com.soaint.appmenu.features.login.domain.model.LoginRequest
import com.soaint.appmenu.features.login.domain.model.LoginResponse
import com.soaint.appmenu.network.model.NetworkResult
import kotlinx.coroutines.flow.Flow

interface LoginRepository {

    val userToken: Flow<String>
    suspend fun login(request: LoginRequest): NetworkResult<LoginResponse>


}