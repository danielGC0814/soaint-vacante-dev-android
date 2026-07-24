package com.soaint.appmenu.features.menu.presentation

import com.soaint.appmenu.core.TpRol

data class HomeUiState (

    val role: TpRol = TpRol.OPERADOR,

    val isLoading: Boolean = false

)