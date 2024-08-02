package com.codesroots.doctors.ui.home.viewmodel

import GetVitalRequest
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.codesroots.data.models.request.doctordetails.GetDoctorsRequest
import com.codesroots.data.models.request.home.userinfo.GetUserInfoRequest

import com.codesroots.domain.usecase.home.HomeUseCase
import com.codesroots.domain.usecase.home.UserInfoUseCase


import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Job
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class HomeViewModel @Inject constructor(
    val homeUseCase: HomeUseCase,
    val userInfoUseCase: UserInfoUseCase
) : ViewModel() {

    private var viewModelJob: Job? = null

    val intentChannel = Channel<HomeIntent>(Channel.UNLIMITED)

    private val _uiState = MutableStateFlow(HomeUiState())
    val uiState: SharedFlow<HomeUiState> = _uiState.asSharedFlow()

    init {
        processIntent()
    }

    private fun processIntent() {
        viewModelScope.launch {
            intentChannel.consumeAsFlow().collect {
                when (it) {
                    is HomeIntent.UserMessageShown -> userMessageShown()
                    is HomeIntent.HomeReports -> homeReports(it.patientID)
                    is HomeIntent.UserInfo -> usrInfo(it.patientID)
                }
            }
        }
    }




  private  fun homeReports(patientID: String) {
        viewModelJob = viewModelScope.launch {
            try {
                homeUseCase(patientID).collect { response ->
                    _uiState.update { currentUiState ->
                        currentUiState.copy(
                            isLoadingFullScreen = response.loading,
                            userMessage = HomeMessageState(response.errorEntity),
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

  private  fun usrInfo(patientID: String) {
        viewModelJob = viewModelScope.launch {
            try {
                val requestBody = GetUserInfoRequest(patientID).buildRequestBody()

                userInfoUseCase(requestBody).collect { response ->
                    _uiState.update { currentUiState ->
                        currentUiState.copy(
                            isLoadingFullScreen = response.loading,
                            userMessage = HomeMessageState(response.errorEntity),
                            userInfoData = response.data,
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
