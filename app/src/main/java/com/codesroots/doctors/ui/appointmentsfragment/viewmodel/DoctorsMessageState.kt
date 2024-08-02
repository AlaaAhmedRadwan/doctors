package com.codesroots.doctors.ui.appointmentsfragment.viewmodel

import com.codesroots.core.error.ErrorEntity

//import com.codesroots.core.error.ErrorEntity


data class DoctorsMessageState(
    val errorEntity: ErrorEntity? = null,
    val message : String? = null
)
