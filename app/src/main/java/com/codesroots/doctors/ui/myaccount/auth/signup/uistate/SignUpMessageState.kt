package com.codesroots.imakeappmall.ui.main.my_account.auth.signup.uistate

import com.codesroots.imakeapp.core.network.error.ErrorEntity


data class SignUpMessageState(
    val errorEntity: ErrorEntity? = null,
    val message : String? = null
)
