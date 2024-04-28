package com.codesroots.doctors.ui.myaccount.auth.login.uistate

import com.codesroots.domain.entity.auth.User


data class LoginUiState(
    val isLoading: Boolean = false,
    val isLoadingFullScreen: Boolean = false,
    val userMessage: LoginMessageState? = null,
    val user: com.codesroots.data.models.LoginResponse? = null
)