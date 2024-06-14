package com.codesroots.doctors.ui.doctordetailsfragment

import GetVitalRequest
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.codesroots.data.models.request.doctordetails.DoctorDetailsRequest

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
    private val _isBiographyVisible = MutableLiveData(false)
    val isBiographyVisible: LiveData<Boolean> get() = _isBiographyVisible

    private val _isCertificationVisible = MutableLiveData(false)
    val isCertificationVisible: LiveData<Boolean> get() = _isCertificationVisible


    private val _isContactVisible = MutableLiveData(false)
    val isContactVisible: LiveData<Boolean> get() = _isContactVisible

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


    private fun doctorDetailsData(id: DoctorDetailsRequest) {
        viewModelJob = viewModelScope.launch {
            doctorDetailsUseCase(
                id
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


    fun toggleBiographyVisibility() {
        _isBiographyVisible.value = _isBiographyVisible.value != true
    }

    fun toggleCertificationVisibility() {
        _isCertificationVisible.value = _isCertificationVisible.value != true
    }

    fun toggleContactVisibility() {
        _isContactVisible.value = _isContactVisible.value != true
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
