package com.soaint.appmenu.features.record.query.presentation

import com.soaint.appmenu.features.record.query.presentation.model.RecordUi

data class RecordQueryUiState(
    val isLoading: Boolean = false,

    val records: List<RecordUi> = emptyList(),

    val error: String? = null,

    val isSupervisor: Boolean = false
)