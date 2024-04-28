package com.codesroots.doctor.ui.myaccount.auth.signup

sealed interface SignUpIntent {
    object UserMessageShown : SignUpIntent
    data class SignUp(
        val firstName: String,
        val lastName: String,
        val mobileNumber: String,
        val email: String,
        val password: String,
        val username : String,
        val id : String,
        val invitationCode : String
    ) : SignUpIntent
}