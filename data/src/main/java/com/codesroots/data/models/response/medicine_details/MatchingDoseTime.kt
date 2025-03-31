package com.codesroots.data.models.response.medicine_details

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize

data class MatchingDoseTime(
    val _id: String,
    val time: String,
    val took: Int
) : Parcelable