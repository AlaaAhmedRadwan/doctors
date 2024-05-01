package com.codesroots.data.models.response.auth.login

data class User(
    val email: String?=null,
    val id: String?=null,
    val mobile: String?=null,
    val userGroup: String?=null,
    val username: String?=null
)