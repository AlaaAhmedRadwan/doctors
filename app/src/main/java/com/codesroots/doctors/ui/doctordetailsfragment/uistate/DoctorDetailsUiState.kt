package com.codesroots.doctors.ui.doctordetailsfragment.uistate

import com.codesroots.data.models.response.auth.login.LoginResponse
import com.codesroots.data.models.response.doctordetails.DoctorDetailsData


data class DoctorDetailsUiState(
    val isLoading: Boolean = false,
    val status: Int = 0,
    val message: String ?=null,
    val isLoadingFullScreen: Boolean = false,
    val userMessage: DoctorDetailsMessageState? = null,
    val data: DoctorDetailsData? = null
)