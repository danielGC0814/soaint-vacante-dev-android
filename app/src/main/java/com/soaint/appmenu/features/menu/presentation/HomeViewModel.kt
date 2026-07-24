package com.soaint.appmenu.features.menu.presentation

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.soaint.appmenu.features.menu.domain.LogoutUseCase
import com.soaint.appmenu.features.menu.domain.ValidTpRolUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class HomeViewModel @Inject constructor(
    private val validTpRolUseCase: ValidTpRolUseCase,
    private val logoutUseCase: LogoutUseCase

): ViewModel() {

    var uiState by mutableStateOf<HomeUiState>(
        HomeUiState()
    )

    init {
        isRolOperador()
    }

    fun logOut(){
        viewModelScope.launch {
            logoutUseCase()
        }
    }

    private fun isRolOperador() {
        viewModelScope.launch {
            val tpRole = validTpRolUseCase()
            uiState = uiState.copy(
                role = tpRole
            )
        }
    }

}