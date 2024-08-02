package com.codesroots.data.models.response.vitalsign

data class Beat(
    val __v: Int,
    val _id: String,
    val avg: Int,
    val createdAt: String,
    val patientId: String,
    val updatedAt: String,
    val value: Int
)