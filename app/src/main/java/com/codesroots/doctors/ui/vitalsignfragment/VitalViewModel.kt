package com.codesroots.doctors.ui.vitalsignfragment

import GetVitalRequest
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.codesroots.core.error.ErrorEntity

import com.codesroots.doctors.ui.myaccount.auth.login.uistate.VitalMessageState
import com.codesroots.doctors.ui.vitalsignfragment.uistate.VitalUiState
import com.codesroots.domain.usecase.vital.VitalUseCase

import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Job
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class VitalViewModel @Inject constructor(
    val vitalUseCase: VitalUseCase,
) : ViewModel() {

    private var viewModelJob: Job? = null

    val intentChannel = Channel<VitalIntent>(Channel.UNLIMITED)

    private val _uiState = MutableStateFlow(VitalUiState())
    val uiState: SharedFlow<VitalUiState> = _uiState.asSharedFlow()

    init {
        processIntent()
    }

    private fun processIntent() {
        viewModelScope.launch {
            intentChannel.consumeAsFlow().collect {
                when (it) {
                    is VitalIntent.UserMessageShown -> userMessageShown()
                    is VitalIntent.Vital -> vital(it.dateFrom, it.dateTo)
                    // is LoginIntent.ContinueWithGoogle -> continueWithGoogle(it.googleSignInAccount)
                }
            }
        }
    }




    fun vital(dateFrom: String, dateTo: String) {
        viewModelJob?.cancel() // Cancel any previous job before starting a new one
        viewModelJob = viewModelScope.launch {
            try {
                val requestBody = GetVitalRequest(dateFrom, dateTo).buildRequestBody()
                vitalUseCase(requestBody).collect { response ->
                    _uiState.update { currentUiState ->
                        currentUiState.copy(
                            isLoadingFullScreen = response.loading,
                            userMessage = VitalMessageState(response.errorEntity),
                            data = response.data,
                            message = response.message
                        )
                    }
                }
            } catch (e: Exception) {
                // Handle exceptions and update UI state accordingly
                _uiState.update { currentUiState ->
                    currentUiState.copy(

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
