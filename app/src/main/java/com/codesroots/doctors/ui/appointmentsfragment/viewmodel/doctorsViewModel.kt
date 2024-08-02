package com.codesroots.doctors.ui.appointmentsfragment.viewmodel

import android.util.Log
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.codesroots.core.error.ErrorEntity
import com.codesroots.data.models.request.categories.GetCategoriesRequest
import com.codesroots.data.models.request.categories.filter.FilterRequestData
import com.codesroots.data.models.request.doctordetails.GetDoctorsRequest
import com.codesroots.domain.usecase.category.DoctorCategoriesUseCase
import com.codesroots.domain.usecase.doctors.DoctorsUseCase
import com.codesroots.domain.usecase.doctors.FilterDoctorsUseCase

import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Job
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import javax.inject.Inject
@HiltViewModel
class DoctorsViewModel @Inject constructor(
    val doctorsUseCase: DoctorsUseCase,
    val doctorCategoriesUseCase: DoctorCategoriesUseCase,
    val filterDoctorsUseCase: FilterDoctorsUseCase
) : ViewModel() {

    val intentChannel = Channel<DoctorsIntent>(Channel.UNLIMITED)

    // LiveData properties for filter data
    private val _selectedCategoryId = MutableLiveData<String?>()
    val selectedCategoryId: LiveData<String?> = _selectedCategoryId

    private val _selectedCityId = MutableLiveData<String?>()
    val selectedCityId: LiveData<String?> = _selectedCityId

    private val _priceRange = MutableLiveData<Pair<Float, Float>>()
    val priceRange: LiveData<Pair<Float, Float>> = _priceRange

    private val _uiState = MutableStateFlow(DoctorsUiState())
    val uiState: SharedFlow<DoctorsUiState> = _uiState.asSharedFlow()

    init {
        processIntent()
    }

    fun setSelectedCategoryId(categoryId: String?) {
        _selectedCategoryId.value = categoryId
    }

    fun setSelectedCityId(cityId: String?) {
        _selectedCityId.value = cityId
    }

    fun setPriceRange(priceFrom: Float, priceTo: Float) {
        _priceRange.value = Pair(priceFrom, priceTo)
    }

    private fun processIntent() {
        viewModelScope.launch {
            intentChannel.consumeAsFlow().collect { intent ->
                when (intent) {
                    is DoctorsIntent.UserMessageShown -> userMessageShown()
                    is DoctorsIntent.Doctors -> getDoctors(intent.id)
                    is DoctorsIntent.DoctorsCategories -> getDoctorsCategories(intent.lang)
                    is DoctorsIntent.FilterDoctors -> filterDoctors(intent.filterRequestData)
                }
            }
        }
    }

    private fun filterDoctors(filterRequestData: FilterRequestData) {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoadingFullScreen = true) }
            try {
                Log.d("DoctorsViewModel", "Starting filterDoctors with request: $filterRequestData")
                filterDoctorsUseCase(filterRequestData).collect { response ->
                    Log.d("DoctorsViewModel", "Filter response received: $response")
                    _uiState.update { currentUiState ->
                        currentUiState.copy(
                            isLoadingFullScreen = response.loading,
                            userMessage = response.errorEntity?.let { DoctorsMessageState(it) },
                            filteredData = response.data,
                            message = response.message
                        )
                    }
                }
            } catch (e: Exception) {
                Log.e("DoctorsViewModel", "Error during filterDoctors", e)
                _uiState.update { currentUiState ->
                    currentUiState.copy(
                        isLoadingFullScreen = false,
                    )
                }
            }
        }
    }

    private fun getDoctors(id: String) {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoadingFullScreen = true) } // Set loading state
            try {
                val requestBody = GetDoctorsRequest(id).buildRequestBody()
                doctorsUseCase(requestBody).collect { response ->
                    _uiState.update { currentUiState ->
                        currentUiState.copy(
                            isLoadingFullScreen = response.loading,
                            userMessage = DoctorsMessageState(response.errorEntity),
                            data = response.data,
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

    private fun getDoctorsCategories(lang: String) {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoadingFullScreen = true) } // Set loading state
            try {
                val requestBody = GetCategoriesRequest().buildRequestBody(lang)
                doctorCategoriesUseCase(requestBody).collect { response ->
                    _uiState.update { currentUiState ->
                        currentUiState.copy(
                            isLoadingFullScreen = response.loading,
                            userMessage = DoctorsMessageState(response.errorEntity),
                            categories = response.data,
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

    private fun userMessageShown() {
        _uiState.update { currentUiState ->
            currentUiState.copy(userMessage = null)
        }
    }
}
