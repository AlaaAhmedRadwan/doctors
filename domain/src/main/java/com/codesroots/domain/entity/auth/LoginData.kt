package com.codesroots.domain.entity.auth

data class LoginData(
    val token: String?=null,
    val user: User?=null
)