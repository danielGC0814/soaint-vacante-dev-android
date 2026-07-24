package com.soaint.appmenu.features.splash.domain

import com.soaint.appmenu.features.login.domain.LoginRepository
import kotlinx.coroutines.flow.first
import javax.inject.Inject

class IsLoggedInUseCase @Inject constructor(
    private val repository: LoginRepository
) {
    suspend operator fun invoke(): Boolean {

        val token = repository.userToken.first()

        return token.isNotBlank()
    }
}