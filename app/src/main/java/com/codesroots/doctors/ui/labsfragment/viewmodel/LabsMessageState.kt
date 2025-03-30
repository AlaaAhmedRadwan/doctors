package com.codesroots.doctors.ui.labsfragment.viewmodel

import com.codesroots.core.error.ErrorEntity

//import com.codesroots.core.error.ErrorEntity


data class LabsMessageState(
    val errorEntity: ErrorEntity? = null,
    val message : String? = null
)
