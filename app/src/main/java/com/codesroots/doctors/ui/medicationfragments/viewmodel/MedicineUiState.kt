package com.codesroots.doctors.ui.medicationfragments.viewmodel

import com.codesroots.data.models.response.auth.login.LoginResponse
import com.codesroots.data.models.response.doctordetails.DoctorDetailsData
import com.codesroots.data.models.response.medications.addmedicine.AddMedicineResponse
import com.codesroots.data.models.ui.MedicineModel


data class MedicineUiState(
    val isLoading: Boolean = false,
    val status: Int = 0,
    val message: String ?=null,
    val isLoadingFullScreen: Boolean = false,
    val userMessage: MedicineMessageState? = null,
    val data:  List<MedicineModel>? = null,
    val addMedicineData:  AddMedicineResponse? = null,
    val deleteReminderResponse: Boolean? = null,
)