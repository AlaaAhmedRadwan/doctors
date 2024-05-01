package com.codesroots.domain.entity.auth.signup

data class SignupResponse(
    val `data`: Data,
    val message: String,
    val status: Int
)