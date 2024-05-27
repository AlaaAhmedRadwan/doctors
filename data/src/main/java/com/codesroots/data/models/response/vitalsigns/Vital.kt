package com.codesroots.data.models.response.vitalsigns

data class VitalSign(
    val beats: Int?=null,
    val date: String?=null,
    val fluids: Int?=null,
    val id: String?=null,
    val oxygen: Int?=null,
    val pressure: String?=null
)