package com.codesroots.data.models.response.chartdata

data class Fluid(
    val __v: Int,
    val _id: String,
    val balance: Int,
    val createdAt: String,
    val `in`: Int,
    val `out`: Int,
    val patientId: String,
    val updatedAt: String
)