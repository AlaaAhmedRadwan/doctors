package com.codesroots.data.models.request.auth.google

data class GoogleLoginRequest(
    val email: String?,
    val first_name: String?,
    val google_id: String?,
    val last_name: String?,
    val mobile: String?,
    val nationalId: String?,
    val password: String?,
    val userGroup: String?,
    val username: String?
)