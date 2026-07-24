package com.soaint.appmenu.features.transaction.presentation.components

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
import com.soaint.appmenu.features.transaction.presentation.model.TransactionUI


@Composable
fun TransactionItem(
    transactionUI: TransactionUI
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
                text = transactionUI.noTransaction,
                style = MaterialTheme.typography.titleMedium
            )

            Spacer(
                Modifier.height(4.dp)
            )

            Text(transactionUI.date)

            Spacer(
                Modifier.height(8.dp)
            )

            Text(transactionUI.status)

            Spacer(
                Modifier.height(8.dp)
            )

            Text(transactionUI.description)

            Spacer(
                Modifier.height(8.dp)
            )

            Text(transactionUI.noTransaction)

            Spacer(
                Modifier.height(8.dp)
            )

            Text(transactionUI.typeCard)

            Spacer(
                Modifier.height(8.dp)
            )

            Text(transactionUI.brandCard)

        }

    }

}