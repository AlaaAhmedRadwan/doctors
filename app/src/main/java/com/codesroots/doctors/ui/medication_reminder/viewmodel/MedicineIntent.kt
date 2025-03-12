package com.codesroots.doctors.ui.medication_reminder.viewmodel

import com.codesroots.doctors.ui.medicationfragments.viewmodel.MedicineIntent
import java.io.File


sealed interface MedicineReminderIntent {
    data object UserMessageShown : MedicineReminderIntent
    data class DelayMedicineReminder(val medicineId: String, val dosetimeId: String) : MedicineReminderIntent

    data class MedicineDetails(val medicineId: String, val patientID: String) : MedicineReminderIntent
    data class TakeMedicine(val id: String,val patientID :String, val dosetimeId: String) : MedicineReminderIntent

}