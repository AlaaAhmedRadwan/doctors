package com.codesroots.domain.entity.auth

data class LoginResponse(
    val `data`: LoginData?=null,
    val message: String?=null,
    val status: Int?=null
)