package com.codesroots.doctors.ui.addpatient.viewmodel

import android.content.ContentValues
import android.util.Log
import android.widget.Toast
import androidx.core.content.ContentProviderCompat.requireContext
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.codesroots.data.GraphqlRequest
import com.codesroots.data.models.request.addpatient.AddPatientRequest
import com.codesroots.data.models.request.images.GetImagesRequest
import com.codesroots.data.models.request.images.UploadImagesRequest
import com.codesroots.doctors.base.LOG_TAG
import com.codesroots.domain.usecase.addpatient.AddPatientUseCase

import com.codesroots.domain.usecase.images.ImagesUseCase
import com.codesroots.domain.usecase.images.UploadImagesUseCase

import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Job
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import java.io.File
import javax.inject.Inject

@HiltViewModel
class AddPatientViewModel @Inject constructor(
    val addPatientUseCase: AddPatientUseCase

) : ViewModel() {

    private var viewModelJob: Job? = null

    val intentChannel = Channel<addPatientIntent>(Channel.UNLIMITED)

    private val _uiState = MutableStateFlow(AddPatientUiState())
    val uiState: SharedFlow<AddPatientUiState> = _uiState.asSharedFlow()

    init {
        processIntent()
    }

    private fun processIntent() {
        viewModelScope.launch {
            intentChannel.consumeAsFlow().collect {
                when (it) {
                    is addPatientIntent.UserMessageShown -> userMessageShown()
                    is addPatientIntent.AddPatient -> addPatient(it.id,it.tall,it.weight,it.pmi,it.age,it.patient,it.basic_diagnosis,it.secondary_diagnosis)
                    // is LoginIntent.ContinueWithGoogle -> continueWithGoogle(it.googleSignInAccount)
                }
            }
        }
    }


    fun addPatient(
         id: String,
         tall: Int,
         weight: Int,
         pmi: String,
         age: Int,
         patient: String,
         basic_diagnosis: String,
         secondary_diagnosis: String
    ) {
        viewModelJob?.cancel() // Cancel any previous job before starting a new one
        viewModelJob = viewModelScope.launch {
            try {
                val requestBody = AddPatientRequest(id,tall,weight,pmi,age,patient,basic_diagnosis,secondary_diagnosis).buildRequestBody()
                addPatientUseCase(requestBody).collect { response ->
                    _uiState.update { currentUiState ->
                        currentUiState.copy(
                            isLoadingFullScreen = response.loading,
                            userMessage = AddPatientMessageState(response.errorEntity),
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
