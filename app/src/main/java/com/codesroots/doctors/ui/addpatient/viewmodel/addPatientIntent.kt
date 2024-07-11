package com.codesroots.doctors.ui.addpatient.viewmodel

import java.io.File


sealed interface addPatientIntent {
    data object UserMessageShown : addPatientIntent
    data class AddPatient(
        val id: String,
        val tall: Int,
        val weight: Int,
        val pmi: String,
        val age: Int,
        val patient: String,
        val basic_diagnosis: String,
        val secondary_diagnosis: String
    ) : addPatientIntent

}