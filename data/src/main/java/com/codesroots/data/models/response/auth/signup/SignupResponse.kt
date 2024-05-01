package com.codesroots.data.models.response.auth.signup

data class SignupResponse(
    val `data`: Data,
    val message: String,
    val status: Int
)