package com.codesroots.data.models.response.auth.google_login

data class User(
    val __v: Int,
    val _id: String,
    val createdAt: String,
    val device_token: String,
    val email: String,
    val first_name: String,
    val google_id: String,
    val last_name: String,
    val mobile: String,
    val nationalId: String,
    val password: String,
    val price: Int,
    val updatedAt: String,
    val userGroup: UserGroup,
    val username: String
)