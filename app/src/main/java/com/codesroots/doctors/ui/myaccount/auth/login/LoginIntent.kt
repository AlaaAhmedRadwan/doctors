package com.codesroots.doctors.ui.myaccount.auth.login


sealed interface LoginIntent {

    object UserMessageShown : LoginIntent
    data class Login(val username: String, val password: String) : LoginIntent
    data class ForgotPassword(val email: String) : LoginIntent
    data class ResetPassword(val otp:String,val email: String ,val password: String) : LoginIntent
}