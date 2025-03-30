package com.codesroots.doctors.ui.medicationfragments.viewmodel

import java.io.File


sealed interface MedicineIntent {
    data object UserMessageShown : MedicineIntent
    data object Medicine : MedicineIntent
    data class MedicineList(val timeId: String, val patientID: String) : MedicineIntent
    data class MedicineDetails(val medicineId: String, val patientID: String) : MedicineIntent
    data object MedicineTime : MedicineIntent
    data class AddMedicine(
        val patientID: String?,
        val name: String?,
        val id: String?,
        val amount: Int?,
        val duration: Int?,
        val alarm: Int?,
        val repeat: Int?,
        val route: String?,
        val weeklyrepeat: Int?,
        val dailyrepeat: Int?,
        val notes: String?="",
        val form: String?,
        val nextDoseTime: String?="",
        val medicationList: String?,
        val dosesTimes:List<String>?,
        val medicationTimes:  String?,
        val photo: File?,
    ) : MedicineIntent

    data class DeleteMedicineReminder(val id: String) : MedicineIntent
    data class TakeMedicine(val id: String,val patientID :String) : MedicineIntent
    data class CheckMedicine(val id: String, val done: String) : MedicineIntent


}