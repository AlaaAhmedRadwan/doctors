package com.codesroots.data.repo

import com.codesroots.core.network.DataState
import com.codesroots.data.models.LoginResponse
import com.codesroots.data.models.User
import com.codesroots.data.models.auth.LoginRequest

import kotlinx.coroutines.flow.Flow

interface IAuthRepository {
    suspend fun login(requestBody: LoginRequest): Flow<DataState<LoginResponse>>

}