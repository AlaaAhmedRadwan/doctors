package com.codesroots.doctors.ui.addpatient.viewmodel

import java.io.File


sealed interface addPatientIntent {
    data object UserMessageShown : addPatientIntent
    data class AddPatient(
        val id: String = "",
        val tall: Int = 0,
        val weight: String = "0",
        val height: String = "0",
        val pmi: String = "",
        val first_name: String  ?=null,
        val last_name: String = "",
        val mobile: String = "",
        val email: String = "",
        val nationalId: String = "",
        val age: String = "0",
        val patient: String = "",
        val basic_diagnosis: String = "",
        val secondary_diagnosis: String = "",
        val tertiary_diagnosis: String = "",
        val photo: String = "",
        val biography: String = "",
        val gender: String = "",
        val dateOfBirth: String = "",
        val race: String? = null,
        val bsa: String? = null,
        val bmi: String? = null,
        val marital_state: String? = null,
        val language: String? = null,
        val address: String = "",
        val team_name: String = "",
        val nurse_name: String = "",
        val name_kin: String = "",
        //team_name
    ) : addPatientIntent


    data class GetPatientData(
        val id: String,
    ) : addPatientIntent

 class GetDiagnosis():addPatientIntent
}