package com.soaint.appmenu.features.record.creation.presentation

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel

@Composable
fun RecordCreationScreen(
    viewModel: RecordCreationViewModel = hiltViewModel(),
    onFinish: () -> Unit
) {

    val state = viewModel.uiState

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)

    ) {

        OutlinedTextField(
            value = state.name,
            onValueChange = viewModel::onNameChange,
            label = {
                Text("Nombre")
            }
        )

        Spacer(
            Modifier.height(16.dp)
        )

        OutlinedTextField(
            value = state.age.toString(),
            onValueChange = viewModel::onAgeChange,
            label = {
                Text("Edad")
            }
        )

        Spacer(
            Modifier.height(24.dp)
        )

        OutlinedTextField(
            value = state.levelOfEducation,
            onValueChange = viewModel::levelOfEducationChange,
            label = {
                Text("Nivel de Estudios")
            }
        )

        Spacer(
            Modifier.height(16.dp)
        )

        Button(

            modifier = Modifier.fillMaxWidth(),
            onClick = {
                viewModel.saveRecord {
                    onFinish()
                }
            }
        ) {
            Text("Guardar")
        }
    }
}