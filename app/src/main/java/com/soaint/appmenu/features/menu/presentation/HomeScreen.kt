package com.soaint.appmenu.features.menu.presentation

import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.soaint.appmenu.core.TpRol
import com.soaint.appmenu.features.menu.components.HomeTopBar
import com.soaint.appmenu.navigation.MainNavigation
import com.soaint.appmenu.navigation.Screen

@Composable
fun MainScreen(
    appNavController: NavHostController,
    viewModel: HomeViewModel = hiltViewModel()
) {

    val state = viewModel.uiState

    val navController = rememberNavController()

    val backStack by navController.currentBackStackEntryAsState()

    val title = when(backStack?.destination?.route){

        Screen.RecordQuery.route -> "Consulta de registros"

        Screen.RecordCreation.route -> "Alta de registro"

        Screen.Transaction.route -> "Consulta de transacciones"

        else -> "App"
    }

    Scaffold(

        topBar = {
            HomeTopBar(
                title = title,
                role = TpRol.OPERADOR,
                onMenuClick = {
                    if(it == Screen.Home.route){
                        val currentRoute = backStack?.destination?.route!!
                        appNavController.navigate(Screen.Home.route){
                                popUpTo(currentRoute) {
                                    inclusive = true
                                }
                        }
                    }else{
                        navController.navigate(it)
                    }
                },
                onLogout = {
                    viewModel.logOut()
                    appNavController.navigate(Screen.Splash.route){
                        popUpTo(Screen.Home.route) {
                            inclusive = true
                        }
                        launchSingleTop = true
                    }
                }
            )

        },
        floatingActionButton = {

            if (backStack?.destination?.route == Screen.RecordQuery.route
                && state.role == TpRol.OPERADOR) {

                FloatingActionButton(
                    onClick = {
                        navController.navigate(
                            Screen.RecordCreation.route
                        )
                    }
                ) {
                    Icon(
                        Icons.Default.Add,
                        null
                    )
                }
            }
        }

    ) { padding ->
        MainNavigation(

            navController = navController,

            modifier = Modifier.padding(padding)
        )
    }
}