package com.codesroots.domain.entity.auth.login

data class LoginData(
    val token: String?=null,
    val user: User?=null
)