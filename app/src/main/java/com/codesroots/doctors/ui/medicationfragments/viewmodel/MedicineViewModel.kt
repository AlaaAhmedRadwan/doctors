package com.codesroots.doctors.ui.medicationfragments.viewmodel

import GetVitalRequest
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.codesroots.data.models.request.medicine.DeleteMedicineReminder
import com.codesroots.data.models.request.medicine.GetMedicineRequest

import com.codesroots.doctors.ui.reportsfragment.uistate.ReportsMessageState
import com.codesroots.doctors.ui.reportsfragment.uistate.ReportsUiState
import com.codesroots.domain.usecase.medicine.DeleteMedicineReminderUseCase
import com.codesroots.domain.usecase.medicine.MedicineUseCase
import com.codesroots.domain.usecase.vital.VitalUseCase

import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Job
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class MedicineViewModel @Inject constructor(
    val medicineUseCase: MedicineUseCase,
    val deleteMedicineUseCase: DeleteMedicineReminderUseCase,
) : ViewModel() {

    private var viewModelJob: Job? = null

    val intentChannel = Channel<MedicineIntent>(Channel.UNLIMITED)

    private val _uiState = MutableStateFlow(MedicineUiState())
    val uiState: StateFlow<MedicineUiState> get() = _uiState
    private val _deleteEvent = MutableLiveData<Event<Boolean>>()
    val deleteEvent: LiveData<Event<Boolean>> = _deleteEvent
    init {
        processIntent()
    }

    private fun processIntent() {
        viewModelScope.launch {
            intentChannel.consumeAsFlow().collect {
                when (it) {
                    is MedicineIntent.UserMessageShown -> userMessageShown()
                    is MedicineIntent.Medicine -> loadMedicines()
                    is MedicineIntent.DeleteMedicineReminder -> deleteMedicineReminder(it.id)
                }
            }
        }
    }

    private fun loadMedicines() {
        if (uiState.value.data.isNullOrEmpty()) {
            viewModelJob?.cancel()
            viewModelJob = viewModelScope.launch {
                try {
                    val requestBody = GetMedicineRequest().buildRequestBody()
                    medicineUseCase(requestBody).collect { response ->
                        _uiState.update { currentUiState ->
                            currentUiState.copy(
                                isLoadingFullScreen = response.loading,
                                userMessage = MedicineMessageState(response.errorEntity),
                                data = response.data,
                                message = response.message
                            )
                        }
                    }
                } catch (e: Exception) {
                    _uiState.update { currentUiState ->
                        currentUiState.copy(
                            // Handle any errors or updates as needed
                        )
                    }
                }
            }
        }
    }

    private fun deleteMedicineReminder(id: String) {
        viewModelJob = viewModelScope.launch {
            deleteMedicineUseCase(DeleteMedicineReminder(id).buildRequestBody()).collect { response ->
                _uiState.update { currentUiState ->
                    currentUiState.copy(
                        isLoadingFullScreen = response.loading,
                        deleteReminderResponse = response.data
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
