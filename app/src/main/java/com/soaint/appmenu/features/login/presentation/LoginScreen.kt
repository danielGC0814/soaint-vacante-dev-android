package com.soaint.appmenu.features.login.presentation

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.compose.rememberNavController

@Composable
fun LoginScreen(

    onLoginSuccess: () -> Unit,

    viewModel: LoginViewModel = hiltViewModel()

) {

    val navController = rememberNavController()

    val state = viewModel.uiState

    Column(

        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),

        verticalArrangement = Arrangement.Center

    ) {

        Text(
            text = "Login",
            style = MaterialTheme.typography.headlineMedium
        )

        Spacer(modifier = Modifier.height(16.dp))

        OutlinedTextField(

            value = state.username,

            onValueChange = viewModel::onUsernameChange,

            label = {
                Text("Usuario")
            },

            modifier = Modifier.fillMaxWidth()

        )

        Spacer(modifier = Modifier.height(12.dp))

        OutlinedTextField(

            value = state.password,

            onValueChange = viewModel::onPasswordChange,

            label = {
                Text("Password")
            },

            visualTransformation = PasswordVisualTransformation(),

            modifier = Modifier.fillMaxWidth()

        )

        Spacer(modifier = Modifier.height(16.dp))

        Button(

            modifier = Modifier.fillMaxWidth(),

            onClick = {

                viewModel.login(
                    onSuccess = onLoginSuccess
                )

            }

        ) {

            Text("Ingresar")

        }

        if (state.error != null) {

            Spacer(modifier = Modifier.height(12.dp))

            Text(
                text = state.error,
                color = MaterialTheme.colorScheme.error
            )
        }

        if (state.isLoading) {

            Spacer(modifier = Modifier.height(12.dp))

            CircularProgressIndicator()
        }

    }

}