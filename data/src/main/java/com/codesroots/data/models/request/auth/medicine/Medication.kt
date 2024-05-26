package com.codesroots.data.models.request.auth.medicine

data class Medication(
    val alarm: String,
    val duration: Int,
    val id: String,
    val lastalarmdate: Any,
    val took: Any
)