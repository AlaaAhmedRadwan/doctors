package com.codesroots.doctors.ui.medication_reminder.viewmodel

import com.codesroots.core.error.ErrorEntity

//import com.codesroots.core.error.ErrorEntity


data class MedicineMessageState(
    val errorEntity: ErrorEntity? = null,
    val message : String? = null
)
