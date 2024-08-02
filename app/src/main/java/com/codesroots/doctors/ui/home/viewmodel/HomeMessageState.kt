package com.codesroots.doctors.ui.home.viewmodel

import com.codesroots.core.error.ErrorEntity

//import com.codesroots.core.error.ErrorEntity


data class HomeMessageState(
    val errorEntity: ErrorEntity? = null,
    val message : String? = null
)
