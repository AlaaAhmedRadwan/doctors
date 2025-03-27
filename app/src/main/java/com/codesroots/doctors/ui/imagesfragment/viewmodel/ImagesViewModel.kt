package com.codesroots.doctors.ui.imagesfragment.viewmodel

import android.content.ContentValues
import android.util.Log
import android.widget.Toast
import androidx.core.content.ContentProviderCompat.requireContext
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.codesroots.data.GraphqlRequest
import com.codesroots.data.mapper.images.categories.XrayCategoryMapper
import com.codesroots.data.models.request.categories.GetCategoriesRequest
import com.codesroots.data.models.request.doctordetails.DoctorDetailsRequest
import com.codesroots.data.models.request.images.GetImagesCatsRequest
import com.codesroots.data.models.request.images.GetImagesRequest
import com.codesroots.data.models.request.images.UploadImagesRequest
import com.codesroots.data.models.request.images.delete.DeleteXrayRequest
import com.codesroots.data.models.ui.images.FileItem
import com.codesroots.doctors.base.LOG_TAG
import com.codesroots.doctors.ui.appointmentsfragment.viewmodel.DoctorsMessageState
import com.codesroots.doctors.ui.doctordetailsfragment.uistate.DoctorDetailsMessageState
import com.codesroots.domain.usecase.images.DeleteXrayUseCase

import com.codesroots.domain.usecase.images.ImagesUseCase
import com.codesroots.domain.usecase.images.UploadImagesUseCase
import com.codesroots.domain.usecase.images.XrayCategoriesUseCase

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
    val xrayCategoriesUseCase: XrayCategoriesUseCase,
    val deleteXrayUseCase: DeleteXrayUseCase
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
                    is ImagesIntent.Images -> getXrayData(it.id,it.categoryId)
                    is ImagesIntent.UploadImages -> uploadImages(it.patientId,it.patient, it.xRaycatID,it.name,it.photoFile)
                    ImagesIntent.XrayCats -> getXrayCategories()
                    is ImagesIntent.DeleteXrayData -> deleteXrayData(it.id)
                }
            }
        }
    }

    private fun getXrayCategories() {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoadingFullScreen = true) } // Set loading state
            try {
                val requestBody = GetImagesCatsRequest().buildRequestBody()
                xrayCategoriesUseCase(requestBody).collect { response ->
                    _uiState.update { currentUiState ->
                        currentUiState.copy(
                            isLoadingFullScreen = response.loading,
                            userMessage = ImagesMessageState(response.errorEntity),
                            xrayCats = response.data,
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
    private fun getXrayData(id: String, categoryId: String? = null) {
        viewModelJob = viewModelScope.launch {
            imagesUseCase(id).collect { response ->
                val filteredData = response.data?.filter { item ->
                    categoryId.isNullOrEmpty() || (item.xRaycat == categoryId)
                }

                Log.d("FilterDebug", "Filtered Data: ${filteredData?.size} items") // Debugging
                Log.d("FilterDebug", "Fetching Data for ID: $id and Category: $categoryId")

                _uiState.update { currentUiState ->
                    currentUiState.copy(
                        isLoadingFullScreen = response.loading,
                        userMessage = ImagesMessageState(response.errorEntity),
                        data = filteredData,  // Update with filtered data
                        message = response.message
                    )
                }
            }
        }
    }




    private fun deleteXrayData(request: DeleteXrayRequest) {
        viewModelJob = viewModelScope.launch {
            deleteXrayUseCase(
                request
            ).collect { response ->
                _uiState.update { currentUiState ->
                    currentUiState.copy(
                        isLoadingFullScreen = response.loading,
                        userMessage = ImagesMessageState(response.errorEntity),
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
