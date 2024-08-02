package com.codesroots.data.models.response.vitalsign.addbeats

data class Beat(
    val average: Int,
    val patientId: String,
    val value: Int
)