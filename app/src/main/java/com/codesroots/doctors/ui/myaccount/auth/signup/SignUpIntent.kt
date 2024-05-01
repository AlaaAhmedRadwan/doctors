package com.codesroots.doctors.ui.myaccount.auth.signup

sealed interface SignUpIntent {
    data object UserMessageShown : SignUpIntent
    data class SignUp(
        val first_name: String,
        val last_name: String,
        val username: String,
        val mobile: String,
        val userGroup: String,
        val email: String,
        val nationalId: String,
        val password: String,
    ) : SignUpIntent
}