package com.codesroots.doctors.ui.imagesfragment.viewmodel

import android.content.ContentValues
import android.util.Log
import android.widget.Toast
import androidx.core.content.ContentProviderCompat.requireContext
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.codesroots.data.GraphqlRequest
import com.codesroots.data.models.request.images.GetImagesRequest
import com.codesroots.data.models.request.images.UploadImagesRequest
import com.codesroots.doctors.base.LOG_TAG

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
class ImagesViewModel @Inject constructor(
    val imagesUseCase: ImagesUseCase,
    val uploadImagesUseCase: UploadImagesUseCase,
) : ViewModel() {

    private var viewModelJob: Job? = null

    val intentChannel = Channel<ImagesIntent>(Channel.UNLIMITED)

    private val _uiState = MutableStateFlow(ImagesUiState())
    val uiState: SharedFlow<ImagesUiState> = _uiState.asSharedFlow()

    init {
        processIntent()
    }

    private fun processIntent() {
        viewModelScope.launch {
            intentChannel.consumeAsFlow().collect {
                when (it) {
                    is ImagesIntent.UserMessageShown -> userMessageShown()
                    is ImagesIntent.Images -> images(it.id)
                    is ImagesIntent.UploadImages -> uploadImages(it.patient, it.name,it.photoFile)
                    // is LoginIntent.ContinueWithGoogle -> continueWithGoogle(it.googleSignInAccount)
                }
            }
        }
    }


    fun images(id: String) {
        viewModelJob?.cancel() // Cancel any previous job before starting a new one
        viewModelJob = viewModelScope.launch {
            try {
                val requestBody = GetImagesRequest(id).buildRequestBody()
                imagesUseCase(requestBody).collect { response ->
                    _uiState.update { currentUiState ->
                        currentUiState.copy(
                            isLoadingFullScreen = response.loading,
                            userMessage = ImagesMessageState(response.errorEntity),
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


    fun uploadImages(patient: String, name: String, photoFiles: List<File>) {
        viewModelScope.launch {
            try {
                val requestBody = UploadImagesRequest(patient, name).buildRequestBody()
                val result = uploadImagesUseCase(requestBody, photoFiles)
                _uiState.value = _uiState.value.copy(
                    uploadData = result.data,
                    message = result.message,
                    isLoading = false
                )
            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(

                    isLoading = false
                )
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
