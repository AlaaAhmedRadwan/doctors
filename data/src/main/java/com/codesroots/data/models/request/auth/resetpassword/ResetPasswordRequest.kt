package com.codesroots.data.models.request.auth.resetpassword

data class ResetPasswordRequest(
    val email: String,
    val otp: String,
    val password: String
)