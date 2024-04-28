package com.codesroots.data.models

data class LoginResponse(
    val `data`: LoginData?=null,
    val message: String?=null,
    val status: Int?=null
)