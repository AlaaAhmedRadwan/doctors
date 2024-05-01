package com.codesroots.doctors.ui.myaccount.auth.login.uistate

import com.codesroots.core.error.ErrorEntity

//import com.codesroots.core.error.ErrorEntity


data class LoginMessageState(
    val errorEntity: ErrorEntity? = null,
    val message : String? = null
)
