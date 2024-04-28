package com.codesroots.data.repositories.auth

import com.codesroots.core.network.DataState
import com.codesroots.data.models.LoginResponse
import com.codesroots.data.models.User
import com.codesroots.data.models.auth.LoginRequest

interface IAuthDataSource {
    suspend fun login(requestBody: LoginRequest): DataState<LoginResponse>

}