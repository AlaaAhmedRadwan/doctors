package com.codesroots.doctors.ui.reportsfragment.uistate

import com.codesroots.data.models.response.reports.VitalSignsData


data class ReportsUiState(
    val isLoading: Boolean = false,
    val status: Int = 0,
    val message: String ?=null,
    val isLoadingFullScreen: Boolean = false,
    val userMessage: ReportsMessageState? = null,
    val data: VitalSignsData? = null
)