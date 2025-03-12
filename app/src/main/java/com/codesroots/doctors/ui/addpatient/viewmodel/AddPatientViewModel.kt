package com.codesroots.doctors.ui.addpatient.viewmodel

import android.content.ContentValues
import android.util.Log
import android.widget.Toast
import androidx.core.content.ContentProviderCompat.requireContext
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.codesroots.core.error.ErrorEntity
import com.codesroots.data.GraphqlRequest
import com.codesroots.data.models.request.addpatient.AddPatientRequest
import com.codesroots.data.models.request.addpatient.GetPatientDataRequest
import com.codesroots.data.models.request.diagnosis.GetDiagnosisRequest
import com.codesroots.data.models.request.images.GetImagesRequest
import com.codesroots.data.models.request.images.UploadImagesRequest
import com.codesroots.doctors.base.LOG_TAG
import com.codesroots.domain.usecase.addpatient.AddPatientUseCase
import com.codesroots.domain.usecase.addpatient.GetDiagnosisUseCase
import com.codesroots.domain.usecase.addpatient.GetPatientUseCase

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
    val addPatientUseCase: AddPatientUseCase,
    val getDiagnosisUseCase: GetDiagnosisUseCase,
    val getPatientUseCase: GetPatientUseCase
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
                    is addPatientIntent.AddPatient -> addPatient(
                        it.id,
                        it.tall,
                        it.weight,
                        it.pmi,
                        it.first_name,
                        it.last_name,
                        it.mobile,
                        it.email,
                        it.nationalId,
                        it.age,
                        it.patient,
                        it.basic_diagnosis,
                        it.secondary_diagnosis,
                        it.tertiary_diagnosis,
                        it.photo,
                        it.biography,
                        it.gender,
                        it.dateOfBirth,
                        it.race,
                        it.bsa,
                        it.bmi,
                        it.marital_state,
                        it.language,
                        it.address,
                        it.name_kin,
                        it.nurse_name,
                        it.team_name
                    )
                    // is LoginIntent.ContinueWithGoogle -> continueWithGoogle(it.googleSignInAccount)
                    is addPatientIntent.GetDiagnosis -> getDiagnosis()
                    is addPatientIntent.GetPatientData -> getPatientData(it.id)
                }
            }
        }
    }

    private fun addPatient(
        id: String?,
        tall: Int?,
        weight: String?,
        pmi: String?,
        first_name: String?,
        last_name: String?,
        mobile: String?,
        email: String?,
        nationalId: String?,
        age: String?,
        patient: String?,
        basic_diagnosis: String?,
        secondary_diagnosis: String?,
        tertiary_diagnosis: String?,
        photo: String?,
        biography: String?,
        gender: String?,
        dateOfBirth: String?,
        race: String?,
        bsa: String?,
        bmi: String?,
        marital_state: String?,
        language: String?,
        address: String?,
         name_kin: String?,
         nurse_name: String?,
         team_name: String?
    ) {
        viewModelJob = viewModelScope.launch {
            try {
                val requestBody = AddPatientRequest(
                    id = id?.takeIf { it.isNotEmpty() } ?: return@launch,
                    tall = tall ?: 0,
                    weight = weight ?:" 0",
                    pmi = pmi.orEmpty(),
                    first_name = first_name.orEmpty(),
                    last_name = last_name.orEmpty(),
                    mobile = mobile.orEmpty(),
                    email = email.orEmpty(),
                    nationalId = nationalId.orEmpty(),
                    age = age ?: "0",
                    patient = patient.orEmpty(),
                    basic_diagnosis = basic_diagnosis.orEmpty(),
                    secondary_diagnosis = secondary_diagnosis.orEmpty(),
                    tertiary_diagnosis = tertiary_diagnosis.orEmpty(),
                    photo = photo.orEmpty(),
                    biography = biography.orEmpty(),
                    gender = gender.orEmpty(),
                    dateOfBirth = dateOfBirth.orEmpty(),
                    race = race.orEmpty(),
                    bsa = bsa.orEmpty(),
                    bmi = bmi.orEmpty(),
                    marital_state = marital_state.orEmpty(),
                    language = language.orEmpty(),
                    address = address.orEmpty(),
                    name_kin = name_kin.orEmpty(),
                    nurse_name = nurse_name.orEmpty(),
                    team_name = team_name.orEmpty()
                ).buildRequestBody()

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

            }
        }
    }


    fun getDiagnosis() {
        viewModelScope.launch {
            try {
                val requestBody = GetDiagnosisRequest().buildRequestBody()
                getDiagnosisUseCase(requestBody).collect { response ->
                    Log.d("GetDiagnosis", "Response: $response")

                    _uiState.update { currentUiState ->
                        currentUiState.copy(
                            isLoadingFullScreen = response.loading,
                            userMessage = AddPatientMessageState(response.errorEntity),
                            diagnosisData = response.data,
                            message = response.message
                        )
                    }
                }

            } catch (e: Exception) {
                _uiState.update { currentUiState ->
                    currentUiState.copy(
                        userMessage = AddPatientMessageState(
                            errorEntity = ErrorEntity.ApiError.Unknown(e.message ?: "An unknown error occurred")
                        )
                    )
                }
            }
        }
    }



    private fun getPatientData(id: String) {
        viewModelScope.launch {
            try {
                val requestBody = GetPatientDataRequest(id).buildRequestBody()
                getPatientUseCase(requestBody).collect { response ->
                    Log.d("GetDiagnosis", "Response: $response")

                    _uiState.update { currentUiState ->
                        currentUiState.copy(
                            isLoadingFullScreen = response.loading,
                            userMessage = AddPatientMessageState(response.errorEntity),
                            patientData = response.data,
                            message = response.message
                        )
                    }
                }

            } catch (e: Exception) {
                _uiState.update { currentUiState ->
                    currentUiState.copy(
                        userMessage = AddPatientMessageState(
                            errorEntity = ErrorEntity.ApiError.Unknown(e.message ?: "An unknown error occurred")
                        )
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
