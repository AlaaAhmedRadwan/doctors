package com.codesroots.data.repo.auth

import com.codesroots.core.network.DataState
import com.codesroots.data.models.request.auth.forgotpassword.ForgotPasswordRequest
import com.codesroots.data.models.response.auth.login.LoginResponse
import com.codesroots.data.models.request.auth.login.LoginRequest
import com.codesroots.data.models.request.auth.signup.SignupRequest

import com.codesroots.data.models.response.auth.signup.SignupResponse
import com.codesroots.data.models.response.forgotpassword.ForgotPasswordResponse
import com.codesroots.data.models.response.vitalsigns.VitalSignsData
import kotlinx.coroutines.flow.Flow

interface IAuthDataSource {
    suspend fun login(requestBody: LoginRequest): DataState<LoginResponse>
    suspend fun signup(requestBody: SignupRequest): DataState<SignupResponse>
    suspend fun forgotPassword(requestBody: ForgotPasswordRequest): DataState<ForgotPasswordResponse>


}