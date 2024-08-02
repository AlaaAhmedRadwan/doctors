package com.codesroots.data.repo.home


import android.content.Context
import com.codesroots.core.error.ErrorHandlerImpl
import com.codesroots.core.network.BaseDataSource
import com.codesroots.core.network.DataState
import com.codesroots.data.GraphqlRequest
import com.codesroots.data.mapper.home.reports.HomeReportsMapper
import com.codesroots.data.mapper.home.userinfo.UserInfoMapper
import com.codesroots.data.mapper.medicine.DeleteMedicineReminderMapper
import com.codesroots.data.models.request.home.userinfo.GetUserInfoRequest
import com.codesroots.data.models.request.medicine.DeleteMedicineReminder
import com.codesroots.data.models.response.homereport.HomeReportResponse
import com.codesroots.data.models.response.homereport.UserInfoModel
import com.codesroots.data.models.response.homereport.UserInfoResponse

import com.codesroots.data.remote.ApiService
import dagger.hilt.android.qualifiers.ApplicationContext
import javax.inject.Inject

class HomeDataSourceImpl @Inject constructor(
    private val apiService: ApiService,
    @ApplicationContext context: Context,
    errorHandler: ErrorHandlerImpl
) : BaseDataSource(context, errorHandler), HomeDataSource {


    override suspend fun getHomeReports(patientID: String): DataState<HomeReportResponse> =
        getResultRemote(HomeReportsMapper()) { apiService.homeReports(patientId = patientID) }
    override suspend fun getHomeUserInfo(body: GraphqlRequest<GetUserInfoRequest>): DataState<List<UserInfoModel>> =
        getResultRemote(UserInfoMapper()) { apiService.getHomeUserInfo(body = body) }



}