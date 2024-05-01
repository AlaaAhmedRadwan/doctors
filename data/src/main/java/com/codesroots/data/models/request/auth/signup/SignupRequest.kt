package com.codesroots.data.models.request.auth.signup

data class SignupRequest(
    val first_name: String,
    val last_name: String,
    val username: String,
    val mobile: String,
    val userGroup: String,
    val email: String,
    val nationalId: String,
    val password: String,
)
