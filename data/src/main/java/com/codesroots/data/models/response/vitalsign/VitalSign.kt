package com.codesroots.data.models.response.vitalsign

data class VitalSign(
    val name: String,
    val value: Int,
    val id: Int,
    val unit: String,
    val days: List<String>,
    val readings: List<Double>,
    val backgroundColor: Int
)