package com.codesroots.doctors.ui.doctordetailsfragment

import GetVitalRequest
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope

import com.codesroots.doctors.ui.doctordetailsfragment.uistate.DoctorDetailsMessageState
import com.codesroots.doctors.ui.doctordetailsfragment.uistate.DoctorDetailsUiState
import com.codesroots.doctors.ui.myaccount.auth.login.uistate.LoginMessageState


import com.codesroots.domain.usecase.doctordetails.DoctorDetailsUseCase
import com.codesroots.domain.usecase.vital.VitalUseCase

import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Job
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class DoctorsDetailsViewModel @Inject constructor(
    val doctorDetailsUseCase: DoctorDetailsUseCase,
) : ViewModel() {

    private var viewModelJob: Job? = null

    val intentChannel = Channel<DoctorDetailsIntent>(Channel.UNLIMITED)

    private val _uiState = MutableStateFlow(DoctorDetailsUiState())
    val uiState: SharedFlow<DoctorDetailsUiState> = _uiState.asSharedFlow()

    init {
        processIntent()
    }

    private fun processIntent() {
        viewModelScope.launch {
            intentChannel.consumeAsFlow().collect {
                when (it) {
                    is DoctorDetailsIntent.UserMessageShown -> userMessageShown()
                    is DoctorDetailsIntent.DoctorDetails -> doctorDetailsData(it.id)
                    // is LoginIntent.ContinueWithGoogle -> continueWithGoogle(it.googleSignInAccount)
                }
            }
        }
    }



    private fun doctorDetailsData(id: String) {
        viewModelJob = viewModelScope.launch {
            doctorDetailsUseCase(id
            ).collect { response ->
                _uiState.update { currentUiState ->
                    currentUiState.copy(
                        isLoadingFullScreen = response.loading,
                        userMessage = DoctorDetailsMessageState(response.errorEntity),
                        data = response.data,
                        message = response.message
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
