package com.codesroots.data.repo.auth


import android.util.Log
import com.codesroots.core.local.SharedPrefEncryptionUtil
import com.codesroots.core.network.DataState
import com.codesroots.core.network.executeRemoteAPI
import com.codesroots.data.GraphqlRequest
import com.codesroots.data.models.request.addpatient.AddPatientRequest
import com.codesroots.data.models.request.auth.forgotpassword.ForgotPasswordRequest
import com.codesroots.data.models.request.auth.google.GoogleLoginRequest
import com.codesroots.data.models.response.auth.login.LoginResponse
import com.codesroots.data.models.request.auth.login.LoginRequest
import com.codesroots.data.models.request.auth.resetpassword.ResetPasswordRequest
import com.codesroots.data.models.request.auth.signup.SignupRequest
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
                val dataStateLogin = remoteDataSource.login(requestBody)
                // Save user data in shared pref
                dataStateLogin.data?.let {
                    prefUtil.isLogged(true)
                }
                Log.d("TAG", "logindataStateLogin: $dataStateLogin")
                dataStateLogin
            }
        }
    override suspend fun googleLogin(requestBody: GoogleLoginRequest): Flow<DataState<GoogleLoginResponse>> =
        withContext(Dispatchers.IO) {
            executeRemoteAPI {
                val dataStateLogin = remoteDataSource.googleLogin(requestBody)
                // Save user data in shared pref
                dataStateLogin.data?.let {
                    prefUtil.isLogged(true)
                }
                Log.d("TAG", "logindataStateLogin: $dataStateLogin")
                dataStateLogin
            }
        }

    override suspend fun signup(requestBody: SignupRequest): Flow<DataState<SignupResponse>> =
        withContext(Dispatchers.IO) {
            executeRemoteAPI {
                remoteDataSource.signup(requestBody)
            }
        }

    override suspend fun forgotPassword(requestBody: ForgotPasswordRequest): Flow<DataState<ForgotPasswordResponse>> =
        withContext(Dispatchers.IO) {
            executeRemoteAPI {
                remoteDataSource.forgotPassword(requestBody)
            }
        }


    override suspend fun resetPassword(requestBody: ResetPasswordRequest): Flow<DataState<String>> =
        withContext(Dispatchers.IO) {
            executeRemoteAPI {
                remoteDataSource.resetPassword(requestBody)
            }
        }

    override suspend fun addPatient(requestBody: GraphqlRequest<AddPatientRequest>): Flow<DataState<List<Diagnosis>>> =
        withContext(Dispatchers.IO) {
            executeRemoteAPI {
                remoteDataSource.addPatient(requestBody)
            }
        }

        }