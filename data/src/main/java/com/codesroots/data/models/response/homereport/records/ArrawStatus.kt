package com.codesroots.data.models.response.homereport.records

data class ArrawStatus(
    val latestBeats: Double?= null,
    val latestFluids: Double?=null,
    val latestOxygen: Double?=null,
    val latestPressure: Double?=null,
    val latestRBS: Double?=null,
    val latestWeight: Double?=null,
)