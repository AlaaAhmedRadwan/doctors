package com.codesroots.data.mapper.home.reports

import com.codesroots.core.mapping.Mapper

import com.codesroots.data.models.response.auth.login.LoginResponse
import com.codesroots.data.models.response.homereport.HomeReportResponse


class HomeReportsMapper: Mapper<HomeReportResponse, HomeReportResponse> {
    override fun map(input: HomeReportResponse): HomeReportResponse = with(input){
        HomeReportResponse(
         latestBeats=latestBeats?:10,
         latestFluids?:10,
         latestOxygen?:10,
         latestPressure?:10,
         latestRBS?:10,
         mean?:10.0,
         latestWeight?:10

        )
    }
}