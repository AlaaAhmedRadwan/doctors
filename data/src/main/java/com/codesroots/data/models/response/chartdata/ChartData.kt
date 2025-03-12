package com.codesroots.data.models.response.chartdata

data class ChartData(
    val latestBeats: List<LatestBeat> = emptyList(),
    val latestFluids: List<LatestFluid> = emptyList(),
    val latestOxygen: List<LatestOxygen> = emptyList(),
    val latestPressure: List<LatestPressure> = emptyList(),
    val latestRBS: List<LatestRBS> = emptyList(),
    val latestWeight: List<LatestWeight> = emptyList()
)
