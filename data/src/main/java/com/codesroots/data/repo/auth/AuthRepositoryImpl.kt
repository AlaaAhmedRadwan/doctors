package com.codesroots.data.repo.auth

import android.util.Log
import com.codesroots.core.error.ErrorEntity
import com.codesroots.core.local.SharedPrefEncryptionUtil
import com.codesroots.core.network.DataState
import com.codesroots.core.network.executeRemoteAPI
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
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.withContext
import javax.inject.Inject

class AuthRepositoryImpl @Inject constructor(
    private val remoteDataSource: AuthDataSourceImpl,
    private val prefUtil: SharedPrefEncryptionUtil
) : IAuthRepository {

    override suspend fun login(requestBody: LoginRequest): Flow<DataState<LoginResponse>> =
        withContext(Dispatchers.IO) {
            executeRemoteAPI {
                try {
                    val dataStateLogin = remoteDataSource.login(requestBody)
                    // Save user data in shared pref
                    dataStateLogin.data?.let {
                        prefUtil.isLogged(true)
                    }
                    Log.d("TAG", "logindataStateLogin: $dataStateLogin")
                    dataStateLogin
                } catch (e: Exception) {
                    Log.e("AuthRepositoryImpl", "Error during login", e)
                    DataState.error(ErrorEntity.ApiError.Network(e.toString())) // Adjust the ErrorEntity type as needed
                }
            }
        }

    override suspend fun googleLogin(requestBody: GoogleLoginRequest): Flow<DataState<GoogleLoginResponse>> =
        withContext(Dispatchers.IO) {
            executeRemoteAPI {
                try {
                    val dataStateLogin = remoteDataSource.googleLogin(requestBody)
                    // Save user data in shared pref
                    dataStateLogin.data?.let {
                        prefUtil.isLogged(true)
                    }
                    Log.d("TAG", "logindataStateLogin: $dataStateLogin")
                    dataStateLogin
                } catch (e: Exception) {
                    Log.e("AuthRepositoryImpl", "Error during googleLogin", e)
                    DataState.error(ErrorEntity.ApiError.Network(e.toString())) // Adjust the ErrorEntity type as needed
                }
            }
        }

    override suspend fun signup(requestBody: SignupRequest): Flow<DataState<SignupResponse>> =
        withContext(Dispatchers.IO) {
            executeRemoteAPI {
                try {
                    remoteDataSource.signup(requestBody)
                } catch (e: Exception) {
                    Log.e("AuthRepositoryImpl", "Error during signup", e)
                    DataState.error(ErrorEntity.ApiError.Network(e.toString())) // Adjust the ErrorEntity type as needed
                }
            }
        }

    override suspend fun forgotPassword(requestBody: ForgotPasswordRequest): Flow<DataState<ForgotPasswordResponse>> =
        withContext(Dispatchers.IO) {
            executeRemoteAPI {
                try {
                    remoteDataSource.forgotPassword(requestBody)
                } catch (e: Exception) {
                    Log.e("AuthRepositoryImpl", "Error during forgotPassword", e)
                    DataState.error(ErrorEntity.ApiError.Network(e.toString())) // Adjust the ErrorEntity type as needed
                }
            }
        }

    override suspend fun resetPassword(requestBody: ResetPasswordRequest): Flow<DataState<String>> =
        withContext(Dispatchers.IO) {
            executeRemoteAPI {
                try {
                    remoteDataSource.resetPassword(requestBody)
                } catch (e: Exception) {
                    Log.e("AuthRepositoryImpl", "Error during resetPassword", e)
                    DataState.error(ErrorEntity.ApiError.Network(e.toString())) // Adjust the ErrorEntity type as needed
                }
            }
        }

    override suspend fun addPatient(requestBody: GraphqlRequest<AddPatientRequest>): Flow<DataState<List<User>>> =
        withContext(Dispatchers.IO) {
            executeRemoteAPI {
                try {
                    remoteDataSource.addPatient(requestBody)
                } catch (e: Exception) {
                    Log.e("AuthRepositoryImpl", "Error during addPatient", e)
                    DataState.error(ErrorEntity.ApiError.Network(e.toString())) // Adjust the ErrorEntity type as needed
                }
            }
        }

    override suspend fun getDiagnosis(requestBody: GraphqlQueryRequest): Flow<DataState<List<com.codesroots.data.models.response.diagnosis.Diagnosis>>> =
        withContext(Dispatchers.IO) {
            executeRemoteAPI {
                try {
                    remoteDataSource.getDiagnosis(requestBody)
                } catch (e: Exception) {
                    Log.e("AuthRepositoryImpl", "Error during addPatient", e)
                    DataState.error(ErrorEntity.ApiError.Network(e.toString())) // Adjust the ErrorEntity type as needed
                }
            }
        }
    override suspend fun getPatientData(requestBody: GraphqlRequest<GetPatientDataRequest>): Flow<DataState<List<User>>> =
        withContext(Dispatchers.IO) {
            executeRemoteAPI {
                try {
                    remoteDataSource.getPatientData(requestBody)
                } catch (e: Exception) {
                    Log.e("AuthRepositoryImpl", "Error during addPatient", e)
                    DataState.error(ErrorEntity.ApiError.Network(e.toString())) // Adjust the ErrorEntity type as needed
                }
            }
        }
}
