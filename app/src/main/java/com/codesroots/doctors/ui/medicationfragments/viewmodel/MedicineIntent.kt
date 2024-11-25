package com.codesroots.doctors.ui.medicationfragments.viewmodel

import java.io.File


sealed interface MedicineIntent {
    data object UserMessageShown : MedicineIntent
    data object Medicine : MedicineIntent
    data class AddMedicine(
        val name: String?, val amount: Int?, val duration: Int?,
        val alarm: Int,
        val repeat: Int,
        val weeklyrepeat: Int,
        val dailyrepeat: Int,
        val notes: String,
        val photo: File?,
    ) : MedicineIntent

    data class DeleteMedicineReminder(val id: String) : MedicineIntent


}