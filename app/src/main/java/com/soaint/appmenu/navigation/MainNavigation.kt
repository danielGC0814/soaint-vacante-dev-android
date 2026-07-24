package com.soaint.appmenu.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.soaint.appmenu.features.record.creation.presentation.RecordCreationScreen
import com.soaint.appmenu.features.record.query.presentation.RecordQueryScreen
import com.soaint.appmenu.features.transaction.presentation.TransactionScreen

@Composable
fun MainNavigation(
    navController: NavHostController,
    modifier: Modifier = Modifier
) {

    NavHost(

        navController = navController,

        startDestination = Screen.RecordQuery.route,

        modifier = modifier

    ) {

        composable(Screen.RecordQuery.route) {
            RecordQueryScreen()
        }

        composable(Screen.RecordCreation.route) {
            RecordCreationScreen(
                onFinish = {
                    navController.navigate(Screen.RecordQuery.route) {
                        popUpTo(Screen.RecordCreation.route) {
                            inclusive = true
                        }
                    }
                }
            )
        }

        composable(Screen.Transaction.route) {
            TransactionScreen()
        }

    }

}