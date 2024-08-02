package com.codesroots.data.repo.home

import GetVitalRequest
import com.codesroots.core.network.DataState
import com.codesroots.data.GraphqlQueryRequest
import com.codesroots.data.GraphqlRequest
import com.codesroots.data.models.request.home.userinfo.GetUserInfoRequest
import com.codesroots.data.models.request.medicine.DeleteMedicineReminder
import com.codesroots.data.models.request.medicine.GetMedicineRequest
import com.codesroots.data.models.response.homereport.HomeReportResponse
import com.codesroots.data.models.response.homereport.UserInfoModel
import com.codesroots.data.models.response.homereport.UserInfoResponse
import com.codesroots.data.models.response.medications.MedicationsModel

import com.codesroots.data.models.response.reports.VitalSignsData
import com.codesroots.data.models.ui.MedicineModel

interface HomeDataSource {
    suspend fun getHomeReports(patientID :String): DataState<HomeReportResponse>
    suspend fun getHomeUserInfo(body:GraphqlRequest<GetUserInfoRequest>): DataState<List<UserInfoModel>>

}