package com.codesroots.data.repo.auth

import com.codesroots.core.network.DataState
import com.codesroots.data.GraphqlQueryRequest
import com.codesroots.data.GraphqlRequest
import com.codesroots.data.models.request.addpatient.AddPatientRequest
import com.codesroots.data.models.request.addpatient.GetPatientDataRequest
import com.codesroots.data.models.request.auth.forgotpassword.ForgotPasswordRequest
import com.codesroots.data.models.request.auth.google.GoogleLoginRequest
import com.codesroots.data.models.response.auth.login.LoginResponse
import com.codesroots.data.models.request.auth.login.LoginRequest
import com.codesroots.data.models.request.auth.resetpassword.ResetPasswordRequest
import com.codesroots.data.models.request.auth.signup.SignupRequest
import com.codesroots.data.models.request.diagnosis.GetDiagnosisRequest
import com.codesroots.data.models.response.addpatient.getpatient.User
import com.codesroots.data.models.response.auth.google_login.GoogleLoginResponse
import com.codesroots.data.models.response.auth.resetpassword.ResetPasswordResponse

import com.codesroots.data.models.response.auth.signup.SignupResponse
import com.codesroots.data.models.response.forgotpassword.ForgotPasswordResponse
import com.codesroots.data.models.ui.addpatient.Diagnosis


import kotlinx.coroutines.flow.Flow

interface IAuthRepository {
    suspend fun login(requestBody: LoginRequest): Flow<DataState<LoginResponse>>
    suspend fun googleLogin(requestBody: GoogleLoginRequest): Flow<DataState<GoogleLoginResponse>>
    suspend fun signup(requestBody: SignupRequest): Flow<DataState<SignupResponse>>
    suspend fun forgotPassword(requestBody: ForgotPasswordRequest): Flow<DataState<ForgotPasswordResponse>>
    suspend fun resetPassword(requestBody: ResetPasswordRequest): Flow<DataState<String>>
    suspend fun addPatient(requestBody: GraphqlRequest<AddPatientRequest>):  Flow<DataState<List<User>>>
    suspend fun getDiagnosis(requestBody: GraphqlQueryRequest):  Flow<DataState<List<com.codesroots.data.models.response.diagnosis.Diagnosis>>>
    suspend fun getPatientData(requestBody: GraphqlRequest<GetPatientDataRequest>):  Flow<DataState<List<User>>>


}