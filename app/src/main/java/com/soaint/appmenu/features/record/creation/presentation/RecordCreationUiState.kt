package com.soaint.appmenu.features.record.creation.presentation;

data class RecordCreationUiState (val name: String = "",
                             val age: Int = 0,
                             val levelOfEducation: String = "",
                             val isLoading: Boolean = false,
                             val error: String? = null)
