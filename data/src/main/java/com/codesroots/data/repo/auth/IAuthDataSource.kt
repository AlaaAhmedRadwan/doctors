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
import com.codesroots.data.models.response.diagnosis.DiagnosisResponse
import com.codesroots.data.models.response.forgotpassword.ForgotPasswordResponse
import com.codesroots.data.models.ui.addpatient.Data
import com.codesroots.data.models.ui.addpatient.Diagnosis

interface IAuthDataSource {
    suspend fun login(requestBody: LoginRequest): DataState<LoginResponse>
    suspend fun googleLogin(requestBody: GoogleLoginRequest): DataState<GoogleLoginResponse>
    suspend fun signup(requestBody: SignupRequest): DataState<SignupResponse>
    suspend fun addPatient(requestBody: GraphqlRequest<AddPatientRequest>): DataState<List<User>>
    suspend fun getDiagnosis(requestBody: GraphqlQueryRequest): DataState<List<com.codesroots.data.models.response.diagnosis.Diagnosis>>
    suspend fun getPatientData(requestBody: GraphqlRequest<GetPatientDataRequest>): DataState<List<User>>
    suspend fun forgotPassword(requestBody: ForgotPasswordRequest): DataState<ForgotPasswordResponse>
    suspend fun resetPassword(requestBody: ResetPasswordRequest): DataState<String>



}