package com.codesroots.doctors.ui.vitalsignfragment

import GetVitalRequest
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope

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


    private fun vital(dateFrom: String, dateTo: String) {
        viewModelJob = viewModelScope.launch {
            vitalUseCase(
              GetVitalRequest(dateFrom = dateFrom,dateTo =dateTo).buildRequestBody()
            ).collect { response ->
                _uiState.update { currentUiState ->
                    currentUiState.copy(
                        isLoadingFullScreen = response.loading,
                        userMessage = VitalMessageState(response.errorEntity),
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
