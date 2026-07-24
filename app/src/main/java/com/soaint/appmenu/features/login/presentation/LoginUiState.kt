package com.soaint.appmenu.features.login.presentation

data class LoginUiState (
    val username: String = "",
    val password: String = "",
    val isLoading: Boolean = false,
    val error: String? = null
)