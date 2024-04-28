package com.codesroots.core.models

import android.os.Parcelable
import kotlinx.android.parcel.Parcelize

@Parcelize
data class SignupValidationError(
    val email: List<EmailError>? = null,
    val username: List<UsernameError>? = null
): Parcelable

@Parcelize
data class EmailError(
    val keyword: String,
    val message: String
): Parcelable


@Parcelize
data class UsernameError(
    val keyword: String,
    val message: String
): Parcelable