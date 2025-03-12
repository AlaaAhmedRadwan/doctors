package com.codesroots.data.models.response.vitalsign.alltabels



data class Data(
    val beats: List<Beat>,
    val fluids: List<Fluid>,
    val oxygen: List<Oxygen>,
    val pressures: List<Pressure>,
    val rbs: List<Rb>,
    val weight: List<Weight>
)