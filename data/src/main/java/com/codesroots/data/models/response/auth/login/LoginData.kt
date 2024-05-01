package com.codesroots.data.models.response.auth.login

data class LoginData(
    val token: String?=null,
    val user: User?=null
)