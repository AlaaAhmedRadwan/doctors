package com.codesroots.data.models.response.chartdata



data class ChartDataResponse(
    val `data`: Data


)
data class Data(
    val beats: List<Beat>,
    val chartData: ChartData,
    val fluids: List<Fluid>,
    val oxygen: List<Oxygen>,
    val pressures: List<Pressure>,
    val rbs: List<Rb>,
    val weight: List<Weight>
)