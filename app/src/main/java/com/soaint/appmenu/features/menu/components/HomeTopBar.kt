package com.soaint.appmenu.features.menu.components

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Logout
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import com.soaint.appmenu.core.TpRol
import com.soaint.appmenu.features.menu.components.MenuProvider.getMenuByRole

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeTopBar(
    title: String,
    role: TpRol,
    onMenuClick: (String) -> Unit,
    onLogout: () -> Unit
) {

    var expanded by remember {
        mutableStateOf(false)
    }

    val menu = remember(role) {
        getMenuByRole(role)
    }

    TopAppBar(

        title = {
            Text(title)
        },

        navigationIcon = {

            IconButton(
                onClick = {
                    expanded = true
                }
            ) {

                Icon(
                    Icons.Default.Menu,
                    contentDescription = null
                )

            }

            DropdownMenu(

                expanded = expanded,

                onDismissRequest = {
                    expanded = false
                }

            ) {

                menu.forEach { item ->

                    DropdownMenuItem(

                        text = {
                            Text(item.title)
                        },

                        leadingIcon = {

                            Icon(
                                imageVector = item.icon,
                                contentDescription = null
                            )

                        },

                        onClick = {

                            expanded = false
                            onMenuClick(item.route)

                        }

                    )

                }

            }

        },

        actions = {

            IconButton(
                onClick = onLogout
            ) {

                Icon(
                    Icons.AutoMirrored.Filled.Logout,
                    null
                )

            }

        }

    )
}