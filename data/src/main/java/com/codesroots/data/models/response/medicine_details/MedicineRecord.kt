package com.codesroots.data.models.response.medicine_details

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class MedicineRecord(
    val __v: Int,
    val _id: String,
    val createdAt: String,
    val medicationId: String,
    val status: Int,
    val updatedAt: String
): Parcelable