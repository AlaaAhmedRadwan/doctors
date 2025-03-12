package com.codesroots.doctors.ui.myaccount.auth.signup

import android.util.Log
import android.view.View
import android.widget.Toast
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.codesroots.core.local.SharedPrefEncryptionUtil
import com.codesroots.data.models.request.auth.signup.SignupRequest
import com.codesroots.doctors.ui.myaccount.auth.signup.uistate.SignUpMessageState
import com.codesroots.doctors.ui.myaccount.auth.signup.uistate.SignUpUiState
import com.codesroots.domain.usecase.auth.SignupUseCase

import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Job
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class SignUpViewModel @Inject constructor(
    private val signupUseCase: SignupUseCase,


) : ViewModel() {

    private var viewModelJob: Job? = null

    val intentChannel = Channel<SignUpIntent>(Channel.UNLIMITED)
    private val _uiState = MutableStateFlow(SignUpUiState())
    val uiState: SharedFlow<SignUpUiState> = _uiState.asSharedFlow()
    val signUpFields = SignUpFieldsObservable()

    fun onCompleteClick() {
        if (signUpFields.validateFields()) {
            // Proceed with signup
            Log.d("SignUp", "Signup successful!")
        } else {
            Log.d("SignUp", "Please fix errors")
        }
    }
    init {
        processIntent()

    }

    private fun processIntent() {
        viewModelScope.launch {
            intentChannel.consumeAsFlow().collect {
                when (it) {
                    is SignUpIntent.UserMessageShown -> userMessageShown()
                    is SignUpIntent.SignUp -> signUp(
                        it.first_name,
                        it.last_name,
                        it.mobile,
                        it.email,
                        it.password,
                        it.username,
                        it.nationalId,
                        it.userGroup
                    )
                }
            }
        }
    }

    private fun signUp(
        firstName: String,
        lastName: String,
        mobileNumber: String,
        email: String,
        password: String,
        username: String,
        nationalId: String,
        userGroup: String,
    ) {
        viewModelJob = viewModelScope.launch {
            signupUseCase(
                SignupRequest(
                    email = email,
                    first_name = firstName,
                    last_name = lastName,
                    mobile = mobileNumber,
                    password = password,
                    userGroup = userGroup,
                    username = username,
                    nationalId = nationalId
                )
            ).collect { response ->
                _uiState.update { currentUiState ->
                    currentUiState.copy(
                        isLoadingFullScreen = response.loading,
                        signupResult = response.data,
                        userMessage = SignUpMessageState(response.errorEntity)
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
