package com.codesroots.data.models.response.auth.login

data class LoginResponse(
    val data: LoginData?=null,
    var message: String?=null,
    var status: Int?=null
)