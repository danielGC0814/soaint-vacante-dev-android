package com.soaint.appmenu.features.transaction.presentation

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.hilt.navigation.compose.hiltViewModel
import com.soaint.appmenu.features.transaction.presentation.components.TransactionItem

@Composable
fun TransactionScreen(
    modifier: Modifier = Modifier,
    viewModel: TransactionViewModel = hiltViewModel()

) {

    val state = viewModel.uiState

    when {

        state.isLoading -> {

            Box(
                modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                CircularProgressIndicator()
            }

        }

        state.error != null -> {

            Box(
                modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {

                Text(state.error)

            }

        }

        else -> {

            LazyColumn(

                modifier = modifier.fillMaxSize()

            ) {

                items(

                    items = state.transactions,

                    key = { it.id }

                ) { transaction ->

                    TransactionItem(

                        transactionUI = transaction

                    )

                }

            }

        }

    }

}