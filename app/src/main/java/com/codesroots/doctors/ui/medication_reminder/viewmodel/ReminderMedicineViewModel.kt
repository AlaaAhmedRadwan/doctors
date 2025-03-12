package com.codesroots.doctors.ui.medication_reminder.viewmodel

import android.util.Log
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.codesroots.data.models.request.medicine.DelayMedicineRequest
import com.codesroots.data.models.request.medicine.GetMedicineDetailsRequest
import com.codesroots.data.models.request.medicine.takemedicine.TakeMedicineRequest
import com.codesroots.doctors.ui.medicationfragments.viewmodel.MedicineIntent
import com.codesroots.domain.usecase.medicine.DelayMedicineReminderUseCase
import com.codesroots.domain.usecase.medicine.MedicineDetailsUseCase
import com.codesroots.domain.usecase.medicine.TakeMedicineUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Job
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.consumeAsFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ReminderViewModel @Inject constructor(

    val delayMedicineReminderUseCase: DelayMedicineReminderUseCase,
    val medicineDetailsUseCase: MedicineDetailsUseCase,
    val takeMedicineUseCase: TakeMedicineUseCase,

    ) : ViewModel() {

    private var viewModelJob: Job? = null

    val intentChannel = Channel<MedicineReminderIntent>(Channel.UNLIMITED)

    private val _uiState = MutableStateFlow(ReminderMedicineUiState())
    val uiState: StateFlow<ReminderMedicineUiState> get() = _uiState

    init {
        processIntent()
    }

    private fun processIntent() {
        viewModelScope.launch {
            intentChannel.consumeAsFlow().collect {
                when (it) {
                    is MedicineReminderIntent.UserMessageShown -> userMessageShown()

                    is MedicineReminderIntent.DelayMedicineReminder -> delayMedicineTime(
                        it.medicineId,
                        it.dosetimeId
                    )
                    is MedicineReminderIntent.MedicineDetails -> getMedicineDetails(
                        it.medicineId,
                        it.patientID
                    )
                    is MedicineReminderIntent.TakeMedicine -> takeMedicine(it.id,it.patientID,it.dosetimeId)

                }
            }
        }

    }
    private fun takeMedicine(medicationId: String,patientID: String,doseTimeId:String) {
        viewModelJob = viewModelScope.launch {
            takeMedicineUseCase(
                TakeMedicineRequest(id = medicationId,doseTimeId),patientID

            ).collect { response ->
                _uiState.update { currentUiState ->
                    currentUiState.copy(
                        isLoadingFullScreen = response.loading,
                        userMessage = MedicineMessageState(
                            response.errorEntity
                        ),
                        takeMedicineData = response.data
                    )
                }
            }
        }
    }

    private fun getMedicineDetails(medicationId: String, patientID: String) {
        viewModelJob = viewModelScope.launch {
            medicineDetailsUseCase(
                GetMedicineDetailsRequest(medicationId = medicationId),
                patientID
            ).collect { response ->
                _uiState.update { currentUiState ->
                    currentUiState.copy(
                        isLoadingFullScreen = response.loading,
                        userMessage = MedicineMessageState(
                            response.errorEntity
                        ),
                        medicineDetailsData = response.data,
                        message = response.data?.message
                            ?: response.errorEntity?.errorResponse?.message
                    )
                }
            }
        }
    }

    private fun delayMedicineTime(medicationId: String, dosetimeId: String) {
        viewModelJob = viewModelScope.launch {
            delayMedicineReminderUseCase(
                DelayMedicineRequest(medicineId = medicationId, dosetimeId = dosetimeId)
            ).collect { response ->
                Log.d("ReminderViewModel", "Response received: $response") // Log the response
                _uiState.update { currentUiState ->
                    currentUiState.copy(
                        isLoadingFullScreen = response.loading,
                        userMessage = MedicineMessageState(response.errorEntity),
                        medicineReminder = response.data,
                        message = response.data?.message
                            ?: response.errorEntity?.errorResponse?.message
                    )
                }
                Log.d("ReminderViewModel", "UI State updated: ${_uiState.value}") // Log the updated state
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
