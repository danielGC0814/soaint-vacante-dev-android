package com.soaint.appmenu.features.menu.components

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.List
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Home
import com.soaint.appmenu.core.TpRol
import com.soaint.appmenu.navigation.Screen

object MenuProvider {

    fun getMenuByRole(role: TpRol): List<MenuItemUi> {

        val menu = mutableListOf<MenuItemUi>()

        menu.add(
            MenuItemUi(
                title = "Inicio",
                route = Screen.Home.route,
                icon = Icons.Default.Home
            )
        )

        if (role == TpRol.OPERADOR) {
            menu.add(
                MenuItemUi(
                    title = "Record Creation",
                    route = Screen.RecordCreation.route,
                    icon = Icons.Default.Add
                )
            )
        }

        menu.add(
            MenuItemUi(
                title = "Records Query",
                route = Screen.RecordQuery.route,
                icon = Icons.AutoMirrored.Filled.List
            )
        )

        menu.add(
            MenuItemUi(
                title = "Transactions",
                route = Screen.Transaction.route,
                icon = Icons.AutoMirrored.Filled.List
            )
        )

        return menu
    }

}