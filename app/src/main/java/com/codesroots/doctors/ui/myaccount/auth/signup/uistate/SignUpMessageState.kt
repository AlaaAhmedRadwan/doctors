package com.codesroots.doctors.ui.myaccount.auth.signup.uistate

import com.codesroots.core.error.ErrorEntity



data class SignUpMessageState(
    val errorEntity: ErrorEntity? = null,
    val message : String? = null
)
