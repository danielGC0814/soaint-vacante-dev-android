package com.soaint.appmenu.features.splash.presentation

sealed interface  SplashUiState {
    data object Loading : SplashUiState

    data object NavigateHome : SplashUiState

    data object NavigateLogin : SplashUiState
}