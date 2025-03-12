package com.codesroots.data.models.response.medicine_details

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize

data class Medicationtime(
    val __v: Int,
    val _id: String,
    val createdAt: String,
    val name: String,
    val updatedAt: String
): Parcelable