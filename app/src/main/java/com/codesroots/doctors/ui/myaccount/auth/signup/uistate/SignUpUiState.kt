package com.codesroots.doctors.ui.myaccount.auth.signup.uistate

import com.codesroots.data.models.response.auth.signup.SignupResponse
import com.codesroots.data.models.response.auth.signup.User


data class SignUpUiState(
    val isLoading: Boolean = false,
    val isLoadingFullScreen: Boolean = false,
    val userMessage: SignUpMessageState? = null,
    val user: User? = null,
    val signupResult: SignupResponse? = null
)