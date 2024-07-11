package com.codesroots.doctors.ui.addpatient.viewmodel

import com.codesroots.core.error.ErrorEntity

//import com.codesroots.core.error.ErrorEntity


data class AddPatientMessageState(
    val errorEntity: ErrorEntity? = null,
    val message : String? = null
)
