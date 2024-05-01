package com.codesroots.domain.entity.auth.login

data class LoginResponse(
    val `data`: LoginData?=null,
    val message: String?=null,
    val status: Int?=null
)