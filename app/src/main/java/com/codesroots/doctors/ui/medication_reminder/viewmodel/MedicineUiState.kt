package com.codesroots.doctors.ui.medication_reminder.viewmodel

import com.codesroots.data.models.request.medicine.GetMedicineListRequest
import com.codesroots.data.models.response.auth.login.LoginResponse
import com.codesroots.data.models.response.delay_reminder.DelayReminderResponse
import com.codesroots.data.models.response.doctordetails.DoctorDetailsData
import com.codesroots.data.models.response.medications.addmedicine.AddMedicineResponse
import com.codesroots.data.models.response.medications.check_medicine.CheckMedicineResponse
import com.codesroots.data.models.response.medications_time.Medicationtime
import com.codesroots.data.models.response.medicine_details.MedicineDetailsData
import com.codesroots.data.models.response.medicine_details.MedicineDetailsModel
import com.codesroots.data.models.response.medicine_list.MedicineListModel
import com.codesroots.data.models.response.takemedicine.TakeMedicineResponse
import com.codesroots.data.models.ui.MedicineModel


data class ReminderMedicineUiState(
    val isLoading: Boolean = false,
    val status: Int = 0,
    val message: String ?=null,
    val isLoadingFullScreen: Boolean = false,
    val userMessage: MedicineMessageState? = null,
    val medicineReminder:  DelayReminderResponse? = null,
    val medicineDetailsData: MedicineDetailsModel? = null,
    val takeMedicineData:  TakeMedicineResponse? = null,


    )