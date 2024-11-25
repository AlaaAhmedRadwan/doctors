package com.codesroots.data.models.response.medications

data class Medication(
    val alarm: String?,
    val name: String?,
    val notes: String?,
    val duration: Int?,
    val id: String?,
    val photo: String?,
    val lastalarmdate: String?,
    val took: String?
)