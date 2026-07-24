package com.soaint.appmenu.navigation

sealed class Screen(val route: String) {

    data object Splash : Screen("splash")

    data object Login : Screen("login")

    data object Home : Screen("home")

    data object RecordCreation : Screen("recordCreation")

    data object RecordQuery : Screen("recordQuery")

    data object Transaction: Screen("transaction")



}