package com.codesroots.doctors.ui.myaccount.auth.signup.uistate


import com.codesroots.imakeappmall.ui.main.my_account.auth.signup.uistate.SignUpMessageState

data class SignUpUiState(
    val isLoading: Boolean = false,
    val isLoadingFullScreen: Boolean = false,
    val userMessage: SignUpMessageState? = null,
    val user: User? = null,
    val signupResult: Boolean? = null
)