package com.codesroots.data.models.response.vitalsign

data class VitalSignResponse(
    val beats: List<Beat>,
    val fluids: List<Any>,
    val oxygen: List<Any>,
    val pressures: List<Pressure>,
    val rbs: List<Any>,
    val weight: List<Any>
)