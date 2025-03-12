package com.codesroots.doctors.ui.myaccount.auth.login

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.codesroots.data.models.request.auth.forgotpassword.ForgotPasswordRequest
import com.codesroots.data.models.request.auth.google.GoogleLoginRequest

import com.codesroots.data.models.request.auth.login.LoginRequest
import com.codesroots.data.models.request.auth.resetpassword.ResetPasswordRequest
import com.codesroots.doctors.ui.myaccount.auth.login.uistate.LoginMessageState
import com.codesroots.doctors.ui.myaccount.auth.login.uistate.LoginUiState
import com.codesroots.domain.usecase.auth.ForgotPasswordUseCase
import com.codesroots.domain.usecase.auth.GoogleLoginUseCase

import com.codesroots.domain.usecase.auth.LoginUseCase
import com.codesroots.domain.usecase.auth.ResetPasswordUseCase

import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Job
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class LoginViewModel @Inject constructor(
    val loginUseCase: LoginUseCase,
    val forgotPasswordUseCase: ForgotPasswordUseCase,
    val googleLoginUseCase: GoogleLoginUseCase,
    val resetPasswordUseCase: ResetPasswordUseCase
) : ViewModel() {

    private var viewModelJob: Job? = null

    val intentChannel = Channel<LoginIntent>(Channel.UNLIMITED)

    private val _uiState = MutableStateFlow(LoginUiState())
    val uiState: StateFlow<LoginUiState> = _uiState.asStateFlow()

    init {
        processIntent()
    }

    private fun processIntent() {
        viewModelScope.launch {
            intentChannel.consumeAsFlow().collect { intent ->
                when (intent) {
                    is LoginIntent.UserMessageShown -> userMessageShown()

                    is LoginIntent.Login -> login(intent.username, intent.password,intent.fcm_id)
                    is LoginIntent.ForgotPassword -> forgotPassword(intent.email)
                    is LoginIntent.GoogleLogin -> googleLogin(
                        intent.email,
                        intent.first_name,
                        intent.google_id,
                        intent.last_name,
                        intent.mobile,
                        intent.nationalId,
                        intent.password,
                        intent.userGroup,
                        intent.username,
                    )

                    is LoginIntent.ResetPassword -> resetPassword(
                        intent.otp,
                        intent.email,
                        intent.password
                    )
                }
            }
        }
    }

    private fun login(username: String, password: String, fcm_id: String) {
        viewModelJob = viewModelScope.launch {
            loginUseCase(LoginRequest(username, password,fcm_id)).collect { response ->
                _uiState.update { currentUiState ->
                    currentUiState.copy(
                        isLoadingFullScreen = response.loading,
                        userMessage = LoginMessageState(response.errorEntity),
                        user = response.data,
                        message = response.data?.message ?: response.errorEntity?.errorResponse?.message
                    )
                }
            }
        }
    }


    private fun googleLogin(
        email: String?,
        first_name: String?,
        google_id: String?,
        last_name: String?,
        mobile: String?,
        nationalId: String?,
        password: String?,
        userGroup: String?,
        username: String?
    ) {
        viewModelJob = viewModelScope.launch {
            googleLoginUseCase(
                GoogleLoginRequest(
                    email = email,
                    first_name = first_name,
                    google_id = google_id,
                    last_name = last_name,
                    mobile = mobile,
                    nationalId = nationalId,
                    password = password,
                    userGroup = userGroup,
                    username = username
                )
            ).collect { response ->
                _uiState.update { currentUiState ->
                    currentUiState.copy(
                        isLoadingFullScreen = response.loading,
                        userMessage = LoginMessageState(response.errorEntity),
                        googleLoginData = response.data,
                        message = LoginMessageState(response.errorEntity).message
                    )
                }
            }
        }
    }

    private fun forgotPassword(email: String) {
        viewModelJob = viewModelScope.launch {
            forgotPasswordUseCase(ForgotPasswordRequest(email)).collect { response ->
                _uiState.update { currentUiState ->
                    currentUiState.copy(
                        isLoadingFullScreen = response.loading,
                        userMessage = LoginMessageState(response.errorEntity),
                        forgotPasswordResponse = response.data,
                        message = response.data?.message
                    )
                }
                clearForgotPasswordResponse() // Clear the response after handling
            }
        }
    }

    private fun resetPassword(otp: String, email: String, password: String) {
        viewModelJob = viewModelScope.launch {
            resetPasswordUseCase(ResetPasswordRequest(email, otp, password)).collect { response ->
                _uiState.update { currentUiState ->
                    currentUiState.copy(
                        isLoadingFullScreen = response.loading,
                        userMessage = LoginMessageState(response.errorEntity),
                        resetPasswordResponse = response.data,
                        resetPasswordMessage = response.data
                    )
                }
            }
        }
    }

    private fun userMessageShown() {
        _uiState.update { currentUiState ->
            currentUiState.copy(userMessage = null)
        }
    }

    private fun clearForgotPasswordResponse() {
        _uiState.update { currentUiState ->
            currentUiState.copy(forgotPasswordResponse = null)
        }
    }

    private fun clearResetPasswordResponse() {
        _uiState.update { currentUiState ->
            currentUiState.copy(resetPasswordResponse = null)
        }
    }

    override fun onCleared() {
        super.onCleared()
        viewModelJob?.cancel()
    }
}
