package com.codesroots.doctors.ui.reportsfragment.uistate

import com.codesroots.core.error.ErrorEntity

//import com.codesroots.core.error.ErrorEntity


data class ReportsMessageState(
    val errorEntity: ErrorEntity? = null,
    val message : String? = null
)
