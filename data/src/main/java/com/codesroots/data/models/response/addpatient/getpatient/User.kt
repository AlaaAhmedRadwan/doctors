package com.codesroots.data.models.response.addpatient.getpatient

import android.os.Parcelable
import kotlinx.android.parcel.Parcelize
import kotlinx.parcelize.RawValue
import kotlinx.serialization.Serializable

@Parcelize
data class User(
    val address: String? = null,
    val age: String? = null,
    val biography: String? = null,
    val bmi: String? = null,
    val bsa:  String? = null,
    val dateOfBirth: String? = null,
    val email: String? = null,
    val first_diagnosis: @RawValue Any? = null,
    var first_name: String? = null,
    val gender: String? = null,
    val mobile: String? = null,
    var height: String? = null,
    val language: @RawValue Any? = null,
    val last_name: String? = "",
    val marital_state: String? = null,
    val nationalId: String? = null,
    val photo: String? = null,
    val race: String?= null,
    val secondary_diagnosis: @RawValue Any? = null,
    val third_diagnosis: @RawValue Any? = null,
    var weight: String? = null,
    var name_kin: String? = null,
    var nurse_name: String? = null,
    var team_name: String? = null,

) : Parcelable
