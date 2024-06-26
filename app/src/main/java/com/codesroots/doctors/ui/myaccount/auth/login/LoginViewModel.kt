package com.codesroots.doctors.ui.myaccount.auth.login

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.codesroots.data.models.request.auth.forgotpassword.ForgotPasswordRequest

import com.codesroots.data.models.request.auth.login.LoginRequest
import com.codesroots.doctors.ui.myaccount.auth.login.uistate.LoginMessageState
import com.codesroots.doctors.ui.myaccount.auth.login.uistate.LoginUiState
import com.codesroots.domain.usecase.auth.ForgotPasswordUseCase

import com.codesroots.domain.usecase.auth.LoginUseCase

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
    // private val continueWithGoogleUseCase: ContinueWithGoogleUseCase,
) : ViewModel() {

    private var viewModelJob: Job? = null

    val intentChannel = Channel<LoginIntent>(Channel.UNLIMITED)

    private val _uiState = MutableStateFlow(LoginUiState())
    val uiState: SharedFlow<LoginUiState> = _uiState.asSharedFlow()

    init {
        processIntent()
    }

    private fun processIntent() {
        viewModelScope.launch {
            intentChannel.consumeAsFlow().collect {
                when (it) {
                    is LoginIntent.UserMessageShown -> userMessageShown()
                    is LoginIntent.Login -> login(it.username, it.password)
                    is LoginIntent.ForgotPassword -> forgotPassword(it.email)
                    // is LoginIntent.ContinueWithGoogle -> continueWithGoogle(it.googleSignInAccount)
                }
            }
        }
    }

    //    private fun continueWithGoogle(googleSignInAccount: GoogleSignInAccount) {
//        viewModelJob = viewModelScope.launch {
//            continueWithGoogleUseCase(
//                googleSignInAccount
//            ).collect { response ->
//                _uiState.update { currentUiState ->
//                    currentUiState.copy(
//                        isLoadingFullScreen = response.loading,
//                        userMessage = LoginMessageState(response.errorEntity),
//                        user = response.data,
//                    )
//                }
//            }
//        }
//    }
    private fun login(username: String, password: String) {
        viewModelJob = viewModelScope.launch {
            loginUseCase(
                LoginRequest(
                    username,
                    password
                )
            ).collect { response ->
                _uiState.update { currentUiState ->
                    currentUiState.copy(
                        isLoadingFullScreen = response.loading,
                        userMessage = LoginMessageState(response.errorEntity),
                        user = response.data,
                        message = response.data?.message
                    )
                }
            }
        }
    }
    private fun forgotPassword(email: String) {
        viewModelJob = viewModelScope.launch {
            forgotPasswordUseCase(
                ForgotPasswordRequest(
                    email)
            ).collect { response ->
                _uiState.update { currentUiState ->
                    currentUiState.copy(
                        isLoadingFullScreen = response.loading,
                        userMessage = LoginMessageState(response.errorEntity),
                        forgotPasswordResponse = response.data,
                        message = response.data?.message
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

    override fun onCleared() {
        super.onCleared()
        viewModelJob?.cancel()
    }
}
