package com.codesroots.data.models.response.vitalsign.alltabels

data class VitalTabelsResponse(
    val beats: List<Beat>?=null,
    val fluids: List<Fluid>?=null,
    val oxygen: List<Oxygen>?=null,
    val pressures: List<Pressure>?=null,
    val rbs: List<Rb>?=null,
    val weight: List<Weight>?=null,
)