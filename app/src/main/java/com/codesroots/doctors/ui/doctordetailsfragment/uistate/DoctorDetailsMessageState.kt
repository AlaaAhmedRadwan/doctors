package com.codesroots.doctors.ui.doctordetailsfragment.uistate

import com.codesroots.core.error.ErrorEntity

//import com.codesroots.core.error.ErrorEntity


data class DoctorDetailsMessageState(
    val errorEntity: ErrorEntity? = null,
    val message : String? = null
)
