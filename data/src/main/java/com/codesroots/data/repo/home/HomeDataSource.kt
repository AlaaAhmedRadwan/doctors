package com.codesroots.data.repo.home

import com.codesroots.core.network.DataState
import com.codesroots.data.GraphqlRequest
import com.codesroots.data.models.request.home.userinfo.GetUserInfoRequest
import com.codesroots.data.models.response.homereport.HomeReportResponse
import com.codesroots.data.models.response.homereport.UserInfoModel

interface HomeDataSource {
    suspend fun getHomeReports(patientID :String): DataState<HomeReportResponse>
    suspend fun getHomeUserInfo(body:GraphqlRequest<GetUserInfoRequest>): DataState<List<UserInfoModel>>

}