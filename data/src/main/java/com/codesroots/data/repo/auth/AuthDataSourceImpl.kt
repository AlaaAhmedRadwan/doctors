package com.codesroots.data.repo.auth


import android.content.Context
import com.codesroots.core.error.ErrorHandlerImpl
import com.codesroots.core.network.BaseDataSource
import com.codesroots.core.network.DataState
import com.codesroots.data.GraphqlQueryRequest
import com.codesroots.data.GraphqlRequest
import com.codesroots.data.mapper.addpatient.AddPatientMapper
import com.codesroots.data.mapper.addpatient.getpatientdata.PatientDataMapper
import com.codesroots.data.mapper.auth.ForgotPasswordMapper
import com.codesroots.data.mapper.auth.LoginMapper
import com.codesroots.data.mapper.auth.ResetPasswordMapper
import com.codesroots.data.mapper.auth.SignupMapper
import com.codesroots.data.mapper.auth.google.GoogleLoginMapper
import com.codesroots.data.mapper.diagnosis.DiagnosisMapper
import com.codesroots.data.models.request.addpatient.AddPatientRequest
import com.codesroots.data.models.request.addpatient.GetPatientDataRequest
import com.codesroots.data.models.request.auth.forgotpassword.ForgotPasswordRequest
import com.codesroots.data.models.request.auth.google.GoogleLoginRequest
import com.codesroots.data.models.request.auth.login.LoginRequest
import com.codesroots.data.models.request.auth.resetpassword.ResetPasswordRequest
import com.codesroots.data.models.request.auth.signup.SignupRequest
import com.codesroots.data.models.response.addpatient.getpatient.User
import com.codesroots.data.models.response.auth.google_login.GoogleLoginResponse
import com.codesroots.data.models.response.auth.login.LoginResponse
import com.codesroots.data.models.response.auth.signup.SignupResponse
import com.codesroots.data.models.response.forgotpassword.ForgotPasswordResponse
import com.codesroots.data.remote.ApiService
import dagger.hilt.android.qualifiers.ApplicationContext
import javax.inject.Inject

class AuthDataSourceImpl @Inject constructor(
    private val apiService: ApiService,
    @ApplicationContext context: Context,
    errorHandler: ErrorHandlerImpl
) : BaseDataSource(context, errorHandler), IAuthDataSource {
    override suspend fun login(requestBody: LoginRequest): DataState<LoginResponse> =
        getResultRemote(LoginMapper()) { apiService.login(body = requestBody) }
    override suspend fun googleLogin(requestBody: GoogleLoginRequest): DataState<GoogleLoginResponse> =
        getResultRemote(GoogleLoginMapper()) { apiService.googleLogin(body = requestBody) }

    override suspend fun signup(requestBody: SignupRequest): DataState<SignupResponse> =
        getResultRemote(SignupMapper()) { apiService.signUp(body = requestBody) }

  override suspend fun forgotPassword(requestBody: ForgotPasswordRequest): DataState<ForgotPasswordResponse> =
        getResultRemote(ForgotPasswordMapper()) { apiService.forgotPassword(body = requestBody) }

  override suspend fun resetPassword(requestBody: ResetPasswordRequest): DataState<String> =
        getResultRemote(ResetPasswordMapper()) { apiService.resetPassword(body = requestBody) }


  override suspend fun addPatient(requestBody: GraphqlRequest<AddPatientRequest>): DataState<List<User>> =
        getResultRemote(AddPatientMapper()) { apiService.addPatient(body = requestBody) }

  override suspend fun getDiagnosis(requestBody: GraphqlQueryRequest): DataState<List<com.codesroots.data.models.response.diagnosis.Diagnosis>> =
        getResultRemote(DiagnosisMapper()) { apiService.getDiagnosis(body = requestBody) }

  override suspend fun getPatientData(requestBody: GraphqlRequest<GetPatientDataRequest>): DataState<List<User>> =
        getResultRemote(PatientDataMapper()) { apiService.getPatientData(body = requestBody) }


}