package com.soaint.appmenu.features.record.query.presentation.components

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.soaint.appmenu.features.record.query.presentation.model.RecordUi


@Composable
fun RecordQueryItem(

    recordUI: RecordUi,

    canDelete: Boolean,

    onDelete: (Int) -> Unit

) {

    Card(

        modifier = Modifier
            .fillMaxWidth()
            .padding(8.dp)

    ) {

        Column(

            modifier = Modifier.padding(16.dp)

        ) {

            Text(

                text = recordUI.name,
                style = MaterialTheme.typography.titleMedium
            )

            Spacer(
                Modifier.height(4.dp)
            )

            Text(recordUI.age.toString())

            Spacer(
                Modifier.height(8.dp)
            )

            Text(recordUI.levelOfEducation)

            if (canDelete) {

                Spacer(
                    Modifier.height(12.dp)
                )

                Button(

                    onClick = {

                        onDelete(recordUI.id)

                    }

                ) {

                    Text("Eliminar")

                }

            }

        }

    }

}