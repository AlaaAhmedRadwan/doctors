package com.codesroots.data.models.response.homereport

data class HomeReportResponse(
    val latestBeats: Int?=10,
    val latestFluids: Int?=10,
    val latestOxygen: Int?=10,
    val latestPressure: Int?=10,
    val latestRBS: Int?=10,
    val mean: Double?=10.0,
    val latestWeight: Int?=10
)