package com.codesroots.doctors.ui.myaccount.auth.login.uistate

import com.codesroots.data.models.response.auth.google_login.GoogleLoginResponse
import com.codesroots.data.models.response.auth.login.LoginResponse
import com.codesroots.data.models.response.auth.resetpassword.ResetPasswordResponse
import com.codesroots.data.models.response.forgotpassword.ForgotPasswordResponse


data class LoginUiState(
    val isLoading: Boolean = false,
    val status: Int = 0,
    val message: String? = null,
    val resetPasswordMessage: String? = null,
    val loginMessage: String? = null,
    val isLoadingFullScreen: Boolean = false,
    val userMessage: LoginMessageState? = null,
    val user: LoginResponse? = null,
    val googleLoginData: GoogleLoginResponse? = null,
    val forgotPasswordResponse: ForgotPasswordResponse? = null,
    val resetPasswordResponse: String? = null
)
