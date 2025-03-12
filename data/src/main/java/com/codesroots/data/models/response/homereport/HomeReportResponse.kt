package com.codesroots.data.models.response.homereport

import com.codesroots.data.models.response.homereport.records.ArrawStatus
import com.codesroots.data.models.response.homereport.records.LatestBeats
import com.codesroots.data.models.response.homereport.records.LatestFluids
import com.codesroots.data.models.response.homereport.records.LatestOxygen
import com.codesroots.data.models.response.homereport.records.LatestPressure
import com.codesroots.data.models.response.homereport.records.LatestRBS
import com.codesroots.data.models.response.homereport.records.LatestWeight


data class HomeReportResponse(
    val `data`:RecordsData?=null
)

data class RecordsData(
    val ArrawStatus: ArrawStatus ?=null,
    val latestBeats: Double ?=null,
    val latestFluids: Double ?=null,
    val latestOxygen: Double ?=null,
    val latestPressure: Double ?=null,
    val latestRBS: Double ?=null,
    val latestWeight: Double?=null,
)