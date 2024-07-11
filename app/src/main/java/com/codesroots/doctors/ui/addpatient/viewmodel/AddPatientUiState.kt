package com.codesroots.doctors.ui.addpatient.viewmodel

import com.codesroots.data.models.ui.addpatient.Diagnosis
import com.codesroots.data.models.ui.images.Xray


data class AddPatientUiState(
    val isLoading: Boolean = false,

    val message: String ?=null,
    val isLoadingFullScreen: Boolean = false,
    val userMessage: AddPatientMessageState? = null,
    val data: List<Diagnosis>? = null,
)