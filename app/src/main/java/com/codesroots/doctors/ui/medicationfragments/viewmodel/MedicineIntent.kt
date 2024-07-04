package com.codesroots.doctors.ui.medicationfragments.viewmodel


sealed interface MedicineIntent {
    data object UserMessageShown : MedicineIntent
    data object Medicine : MedicineIntent
    data class DeleteMedicineReminder(val id: String) : MedicineIntent


}