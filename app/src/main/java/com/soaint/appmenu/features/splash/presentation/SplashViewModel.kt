package com.soaint.appmenu.features.splash.presentation

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.soaint.appmenu.features.splash.domain.IsLoggedInUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class SplashViewModel @Inject constructor(
    private val isLoggedInUseCase: IsLoggedInUseCase
): ViewModel() {

    var uiState by mutableStateOf<SplashUiState>(
        SplashUiState.Loading
    )
        private set

    init {
        checkSession()
    }

    private fun checkSession() {

        viewModelScope.launch {

            uiState =
                if (isLoggedInUseCase()) {

                    SplashUiState.NavigateHome

                } else {

                    SplashUiState.NavigateLogin

                }

        }

    }

}