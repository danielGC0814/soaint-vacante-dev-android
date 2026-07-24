package com.soaint.appmenu.features.splash.presentation

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.hilt.navigation.compose.hiltViewModel

@Composable
fun SplashScreen(
    onNavigateHome: () -> Unit,
    onNavigateLogin: () -> Unit,
    viewModel: SplashViewModel = hiltViewModel()
) {

    when (val state = viewModel.uiState) {

        SplashUiState.Loading -> {
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                CircularProgressIndicator()
            }
        }

        SplashUiState.NavigateHome -> {
            LaunchedEffect(Unit) {
                onNavigateHome()
            }
        }

        SplashUiState.NavigateLogin -> {
            LaunchedEffect(Unit) {
                onNavigateLogin()
            }
        }
    }
}