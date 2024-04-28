package com.codesroots.core.models

import android.os.Parcelable
import com.google.gson.annotations.SerializedName
import kotlinx.android.parcel.Parcelize

@Parcelize
data class ErrorResponse(
    val error: String,
    val message: String,
    val statusCode: Int,
    @SerializedName("data")
    val validationError: SignupValidationError? = null,
    @SerializedName("meta") val meta: Meta? = null
): Parcelable

@Parcelize
data class Meta(
    @SerializedName("error_message") val errorMessage: String,
    @SerializedName("error_type") val errorType: String,
    @SerializedName("code") val errorCode: Int
): Parcelable