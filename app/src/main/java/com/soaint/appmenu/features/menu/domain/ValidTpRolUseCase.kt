package com.soaint.appmenu.features.menu.domain

import com.soaint.appmenu.core.TpRol
import com.soaint.appmenu.core.security.TokenManager
import javax.inject.Inject

class ValidTpRolUseCase @Inject constructor(
    private val tokenManager: TokenManager
) {

    suspend operator fun invoke(): TpRol {
        val token = tokenManager.getRole()
        return TpRol.findFromDescription(token) ?: TpRol.OPERADOR
    }

}