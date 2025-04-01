package com.codesroots.data.models.response.homereport

import kotlinx.parcelize.RawValue

data class Data(
    val users: List<UserInfoModel>
)

data class UserInfoModel (
    val first_name: String? = null,
    val last_name: String? = null,
    val email: String? = null,
    val photo: String? = null,
    val biography: String? = null,
    val gender: String? = null,
    val dateOfBirth: String? = null,
    val nationalId: String? = null,
    val address: String? = null,
    val age: String? = null,
    val first_diagnosis: @RawValue FirstDiagnosis? = null,

    )
data class FirstDiagnosis(
    val name: String,
)