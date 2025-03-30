package com.codesroots.doctors.ui.labsfragment.viewmodel

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.codesroots.data.models.request.images.GetImagesCatsRequest
import com.codesroots.data.models.request.images.delete.DeleteXrayRequest
import com.codesroots.data.models.request.labs.GetLabsCatsRequest


import com.codesroots.domain.usecase.images.ImagesUseCase
import com.codesroots.domain.usecase.images.UploadImagesUseCase
import com.codesroots.domain.usecase.labs.DeleteLabsUseCase
import com.codesroots.domain.usecase.labs.LabsCategoriesUseCase
import com.codesroots.domain.usecase.labs.LabsUseCase
import com.codesroots.domain.usecase.labs.UploadLabsUseCase

import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Job
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import java.io.File
import javax.inject.Inject

@HiltViewModel
class LabsViewModel @Inject constructor(
    val imagesUseCase: LabsUseCase,
    val uploadImagesUseCase: UploadLabsUseCase,
    val xrayCategoriesUseCase: LabsCategoriesUseCase,
    val deleteLabsUseCase: DeleteLabsUseCase
) : ViewModel() {

    private var viewModelJob: Job? = null

    val intentChannel = Channel<LabsIntent>(Channel.UNLIMITED)

    private val _uiState = MutableStateFlow(LabsUiState())
    val uiState: SharedFlow<LabsUiState> = _uiState.asSharedFlow()

    init {
        processIntent()
    }

    private fun processIntent() {
        viewModelScope.launch {
            intentChannel.consumeAsFlow().collect {
                when (it) {
                    is LabsIntent.UserMessageShown -> userMessageShown()
                    is LabsIntent.GetLabs -> getLabsData(it.id,it.categoryId)
                    is LabsIntent.UploadLabs -> uploadImages(it.patientId,it.patient, it.labCat,it.name,it.photoFile)
                    LabsIntent.LabsCats -> getLabsCategories()
                    is LabsIntent.DeleteLabsData -> deleteLabsData(it.id)
                }
            }
        }
    }

    private fun getLabsCategories() {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoadingFullScreen = true) } // Set loading state
            try {
                val requestBody = GetLabsCatsRequest().buildRequestBody()
                xrayCategoriesUseCase(requestBody).collect { response ->
                    _uiState.update { currentUiState ->
                        currentUiState.copy(
                            isLoadingFullScreen = response.loading,
                            userMessage = LabsMessageState(response.errorEntity),
                            labCats = response.data,
                            message = response.message
                        )
                    }
                }
            } catch (e: Exception) {
                // Handle exceptions and update UI state accordingly
                _uiState.update { currentUiState ->
                    currentUiState.copy(
                        isLoadingFullScreen = false // Ensure loading state is reset on error
                    )
                }
            }
        }
    }
    private fun getLabsData(id: String, categoryId: String? = null) {
        viewModelJob = viewModelScope.launch {
            imagesUseCase(id).collect { response ->
                val filteredData = response.data?.filter { item ->
                    categoryId.isNullOrEmpty() || (item.labcat == categoryId)
                }

                Log.d("FilterDebug", "Filtered Data: ${filteredData?.size} items") // Debugging
                Log.d("FilterDebug", "Fetching Data for ID: $id and Category: $categoryId")

                _uiState.update { currentUiState ->
                    currentUiState.copy(
                        isLoadingFullScreen = response.loading,
                        userMessage = LabsMessageState(response.errorEntity),
                        data = filteredData,  // Update with filtered data
                        message = response.message
                    )
                }
            }
        }
    }




    private fun deleteLabsData(request: DeleteXrayRequest) {
        viewModelJob = viewModelScope.launch {
            deleteLabsUseCase(
                request
            ).collect { response ->
                _uiState.update { currentUiState ->
                    currentUiState.copy(
                        isLoadingFullScreen = response.loading,
                        userMessage = LabsMessageState(response.errorEntity),
                        deleteResponse = response.data,
                        message = response.message
                    )
                }
            }
        }
    }



    fun uploadImages(patientID:String,patient: String, xRaycatID: String,name: String, photoFiles: List<File>) {
        viewModelScope.launch {
            try {
                _uiState.value = _uiState.value.copy(isLoading = true)

                // Call the updated use case
                val result = uploadImagesUseCase(patientID, xRaycatID,patient, name,photoFiles)

                // Update UI state with the response
                _uiState.value = _uiState.value.copy(
                    uploadData = result.data,
                    message = result.message,
                    isLoading = false
                )
            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(
                    message = e.localizedMessage ?: "Error uploading images",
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
