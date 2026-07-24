package com.soaint.appmenu.features.login.presentation

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.soaint.appmenu.features.login.domain.LoginUseCase
import com.soaint.appmenu.network.model.NetworkResult
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class LoginViewModel @Inject constructor(
    private val loginUseCase: LoginUseCase
): ViewModel() {

    var uiState by mutableStateOf(LoginUiState())
        private set

    fun onUsernameChange(value: String) {
        uiState = uiState.copy(username = value)
    }

    fun onPasswordChange(value: String) {
        uiState = uiState.copy(password = value)
    }

    fun login(
        onSuccess: () -> Unit
    ) {

        viewModelScope.launch {

            uiState = uiState.copy(
                isLoading = true,
                error = null
            )

            when (
                val respose = loginUseCase(
                    uiState.username,
                    uiState.password
                )
            ) {

                is NetworkResult.Success -> {

                    uiState = uiState.copy(
                        isLoading = false
                    )

                    onSuccess()
                }

                is NetworkResult.Error -> {

                    uiState = uiState.copy(
                        isLoading = false,
                        error = respose.message
                    )
                }

                else -> {
                    uiState = uiState.copy(
                        isLoading = false
                    )
                }
            }
        }
    }

}