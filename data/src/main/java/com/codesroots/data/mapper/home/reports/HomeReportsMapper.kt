package com.codesroots.data.mapper.home.reports

import android.media.tv.TableResponse
import com.codesroots.core.mapping.Mapper

import com.codesroots.data.models.response.homereport.HomeReportResponse
import com.codesroots.data.models.response.homereport.RecordsData


class HomeReportsMapper : Mapper<HomeReportResponse, HomeReportResponse> {
    override fun map(input: HomeReportResponse): HomeReportResponse = with(input) {
        HomeReportResponse(
            data = input.data?.let {
                RecordsData(
                    ArrawStatus = it.ArrawStatus,
                    latestBeats = it.latestBeats,
                    latestFluids = it.latestFluids,
                    latestOxygen = it.latestOxygen,
                    latestPressure = it.latestPressure,
                    latestRBS = it.latestRBS,
                    latestWeight = it.latestWeight
                )
            }
        )
    }
}
