package com.codesroots.doctors.ui.imagesfragment.viewmodel

import com.codesroots.core.error.ErrorEntity

//import com.codesroots.core.error.ErrorEntity


data class ImagesMessageState(
    val errorEntity: ErrorEntity? = null,
    val message : String? = null
)
