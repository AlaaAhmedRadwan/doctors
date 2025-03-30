package com.codesroots.doctors.ui.medicationfragments.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.codesroots.data.models.request.medicine.AddMedicineRequest
import com.codesroots.data.models.request.medicine.CheckMedicine
import com.codesroots.data.models.request.medicine.DeleteMedicineReminder
import com.codesroots.data.models.request.medicine.GetMedicineDetailsRequest
import com.codesroots.data.models.request.medicine.GetMedicineListRequest
import com.codesroots.data.models.request.medicine.GetMedicineRequest
import com.codesroots.data.models.request.medicine.takemedicine.TakeMedicineRequest
import com.codesroots.data.models.request.medicine_times.GetMedicineTimesRequest
import com.codesroots.doctors.util.FileUtils
import com.codesroots.domain.usecase.medicine.DelayMedicineReminderUseCase
import com.codesroots.domain.usecase.medicine.DeleteMedicineReminderUseCase
import com.codesroots.domain.usecase.medicine.MedicineDetailsUseCase
import com.codesroots.domain.usecase.medicine.MedicineListUseCase
import com.codesroots.domain.usecase.medicine.MedicineUseCase
import com.codesroots.domain.usecase.medicine.TakeMedicineUseCase
import com.codesroots.domain.usecase.medicine.add.AddMedicineUseCase
import com.codesroots.domain.usecase.medicine.time.CheckUseCase
import com.codesroots.domain.usecase.medicine.time.MedicineTimeUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Job
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.consumeAsFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import java.io.File
import javax.inject.Inject

@HiltViewModel
class MedicineViewModel @Inject constructor(
    val medicineUseCase: MedicineUseCase,
    val medicineListUseCase: MedicineListUseCase,
    val medicineDetailsUseCase: MedicineDetailsUseCase,
    val medicineTimeUseCase: MedicineTimeUseCase,
    val checkUseCase: CheckUseCase,
    val takeMedicineUseCase: TakeMedicineUseCase,
    val addMedicineUseCase: AddMedicineUseCase,
    val deleteMedicineUseCase: DeleteMedicineReminderUseCase,
) : ViewModel() {

    private var viewModelJob: Job? = null

    val intentChannel = Channel<MedicineIntent>(Channel.UNLIMITED)

    private val _uiState = MutableStateFlow(MedicineUiState())
    val uiState: StateFlow<MedicineUiState> get() = _uiState


    init {
        processIntent()
    }

    private fun processIntent() {
        viewModelScope.launch {
            intentChannel.consumeAsFlow().collect {
                when (it) {
                    is MedicineIntent.UserMessageShown -> userMessageShown()
                    is MedicineIntent.MedicineList -> getMedicineList(it.timeId, it.patientID)
                    is MedicineIntent.Medicine -> loadMedicines()
                    is MedicineIntent.MedicineDetails -> getMedicineDetails(
                        it.medicineId,
                        it.patientID
                    )

                    is MedicineIntent.MedicineTime -> loadMedicinesTimes()
                    is MedicineIntent.CheckMedicine -> checkMedicines(it.id, it.done)
                    is MedicineIntent.DeleteMedicineReminder -> deleteMedicineReminder(it.id)
                    is MedicineIntent.TakeMedicine -> takeMedicine(it.id,it.patientID)
                    is MedicineIntent.AddMedicine -> addMedicines(it.patientID!!,
                        it.name!!,
                        it.id,
                        it.amount!!,
                        it.duration!!,
                        it.alarm!!,
                        it.repeat!!,
                        it.route,
                        it.weeklyrepeat!!,

                        it.dailyrepeat!!,
                        it.notes!!,
                        it.form!!,
                        it.nextDoseTime,
                        it.medicationList,
                        it.dosesTimes!!,
                        it.medicationTimes!!,
                        it.photo!!
                    )
                }
            }
        }

    }

    private fun loadMedicines() {
        if (uiState.value.data.isNullOrEmpty()) {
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

    private fun loadMedicinesTimes() {
        if (uiState.value.time.isNullOrEmpty()) {

            viewModelJob = viewModelScope.launch {
                try {
                    val requestBody = GetMedicineTimesRequest().buildRequestBody()
                    medicineTimeUseCase(requestBody).collect { response ->
                        _uiState.update { currentUiState ->
                            currentUiState.copy(
                                isLoadingFullScreen = response.loading,
                                userMessage = MedicineMessageState(response.errorEntity),
                                time = response.data,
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

    private fun checkMedicines(id: String, done: String) {
        viewModelJob = viewModelScope.launch {
            try {
                val requestBody = CheckMedicine(id, done).buildRequestBody()
                checkUseCase(requestBody).collect { response ->
                    _uiState.update { currentUiState ->
                        currentUiState.copy(
                            isLoadingFullScreen = response.loading,
                            userMessage = MedicineMessageState(response.errorEntity),
                            checkMedicine = response.data,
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

    private fun takeMedicine(medicationId: String,patientID: String) {
        viewModelJob = viewModelScope.launch {
            takeMedicineUseCase(
                TakeMedicineRequest(id = medicationId,),patientID

            ).collect { response ->
                _uiState.update { currentUiState ->
                    currentUiState.copy(
                        isLoadingFullScreen = response.loading,
                        userMessage = MedicineMessageState(response.errorEntity),
                        takeMedicineData = response.data
                    )
                }
            }
        }
    }

    private fun getMedicineList(timeId: String, patientID: String) {
        viewModelJob = viewModelScope.launch {
            medicineListUseCase(
                GetMedicineListRequest(medicationtimes = timeId),
                patientID
            ).collect { response ->
                _uiState.update { currentUiState ->
                    currentUiState.copy(
                        isLoadingFullScreen = response.loading,
                        userMessage = MedicineMessageState(response.errorEntity),
                        medicineList = response.data,
                        message = response.data?.message
                            ?: response.errorEntity?.errorResponse?.message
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
                        userMessage = MedicineMessageState(response.errorEntity),
                        medicineDetails = response.data,
                        message = response.data?.message
                            ?: response.errorEntity?.errorResponse?.message
                    )
                }
            }
        }
    }

    private fun addMedicines(
         patientID: String?,
         name: String?,
         id: String?,
         amount: Int?,
         duration: Int?,
         alarm: Int?,
         repeat: Int?,
        route: String?,
         weeklyrepeat: Int?,
         dailyrepeat: Int?,
         notes: String?="",
         form: String?,
         nextDoseTime: String?="",
         medicationList: String?,
         dosesTimes:List<String>?,
         medicationtimes:  String?,
         photo: File?,
        ) {

            viewModelJob = viewModelScope.launch {
                addMedicineUseCase(
                    AddMedicineRequest(
                        name = name,
                        id =id ,
                        amount = amount,
                        duration = duration,
                        alarm = alarm,
                        repeat =repeat,
                        route = route,
                        weeklyrepeat = weeklyrepeat,
                        form = form,
                        dosesTimes = dosesTimes,
                        nextDoseTime = nextDoseTime,
                        medicationList = medicationList,
                        medicationTimes = medicationtimes,
                        dailyrepeat = dailyrepeat,
                        notes = notes,
                        photo = photo

                        )  , patientID!!
                ).collect { response ->
                    _uiState.update { currentUiState ->
                        currentUiState.copy(
                            isLoadingFullScreen = response.loading,
                            addMedicineData = response.data,
                            userMessage = MedicineMessageState(response.errorEntity)
                        )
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

    }
}
