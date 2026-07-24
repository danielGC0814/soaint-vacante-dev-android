package com.soaint.appmenu.features.menu.domain

import com.soaint.appmenu.core.TpRol
import com.soaint.appmenu.core.security.TokenManager
import javax.inject.Inject

class LogoutUseCase @Inject constructor(
    private val tokenManager: TokenManager
) {

    operator fun invoke() {
        val token = tokenManager.clear()
    }

}