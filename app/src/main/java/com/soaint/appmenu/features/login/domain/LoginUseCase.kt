package com.soaint.appmenu.features.login.domain

import com.soaint.appmenu.features.login.domain.model.LoginRequest
import com.soaint.appmenu.features.login.domain.model.LoginResponse
import com.soaint.appmenu.network.model.NetworkResult
import javax.inject.Inject

class LoginUseCase @Inject constructor(
    private val repository: LoginRepository
){

    suspend operator fun invoke(
        username: String,
        password: String
    ): NetworkResult<LoginResponse> {

        return repository.login(
            LoginRequest(usuario = username, passwd = password)
        )

    }

}