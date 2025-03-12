package com.codesroots.data.models.request.auth.login

data class LoginRequest(
    val username: String,
    val password: String,
    val fcm_id: String,
)
