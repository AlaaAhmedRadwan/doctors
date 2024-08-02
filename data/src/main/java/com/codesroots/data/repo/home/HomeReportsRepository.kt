package com.codesroots.data.repo.home

import com.codesroots.core.network.DataState
import com.codesroots.data.GraphqlRequest
import com.codesroots.data.models.request.home.userinfo.GetUserInfoRequest
import com.codesroots.data.models.response.homereport.HomeReportResponse
import com.codesroots.data.models.response.homereport.UserInfoModel
import com.codesroots.data.models.ui.doctors.filter.FilterDataUI

import kotlinx.coroutines.flow.Flow

interface HomeReportsRepository {
    suspend fun getHomeReports(patientID :String): Flow<DataState<HomeReportResponse>>
    suspend fun getHomeUserInfo(body: GraphqlRequest<GetUserInfoRequest>): Flow<DataState<List<UserInfoModel>>>

}