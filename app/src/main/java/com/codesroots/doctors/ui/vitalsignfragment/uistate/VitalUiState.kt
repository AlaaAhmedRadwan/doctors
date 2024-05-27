package com.codesroots.doctors.ui.vitalsignfragment.uistate

import com.codesroots.data.models.response.auth.login.LoginResponse
import com.codesroots.data.models.response.vitalsigns.VitalSignsData
import com.codesroots.doctors.ui.myaccount.auth.login.uistate.VitalMessageState


data class VitalUiState(
    val isLoading: Boolean = false,
    val status: Int = 0,
    val message: String ?=null,
    val isLoadingFullScreen: Boolean = false,
    val userMessage: VitalMessageState? = null,
    val data: VitalSignsData? = null
)