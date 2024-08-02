package com.codesroots.data.repo.home


import GetVitalRequest
import com.codesroots.core.error.ErrorEntity
import com.codesroots.core.local.SharedPrefEncryptionUtil
import com.codesroots.core.network.DataState
import com.codesroots.core.network.executeGraphQl
import com.codesroots.core.network.executeRemoteAPI
import com.codesroots.data.GraphqlQueryRequest
import com.codesroots.data.GraphqlRequest
import com.codesroots.data.mapper.medicine.DeleteMedicineReminderMapper
import com.codesroots.data.models.request.home.userinfo.GetUserInfoRequest
import com.codesroots.data.models.request.medicine.DeleteMedicineReminder
import com.codesroots.data.models.request.medicine.GetMedicineRequest
import com.codesroots.data.models.response.homereport.HomeReportResponse
import com.codesroots.data.models.response.homereport.UserInfoModel

import com.codesroots.data.models.response.reports.VitalSignsData
import com.codesroots.data.models.ui.MedicineModel

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.withContext
import javax.inject.Inject

class HomeRepositoryImpl @Inject constructor(
    private val remoteDataSource: HomeDataSourceImpl
) : HomeReportsRepository {

    override suspend fun getHomeReports(patientID: String): Flow<DataState<HomeReportResponse>> =
        withContext(Dispatchers.IO) {
            executeRemoteAPI {
                try {
                    remoteDataSource.getHomeReports(patientID)
                } catch (e: Exception) {
                    DataState.error(ErrorEntity.ApiError.Network(e.toString())) // Adjust the ErrorEntity type as needed
                }
            }
        }

    override suspend fun getHomeUserInfo(body: GraphqlRequest<GetUserInfoRequest>): Flow<DataState<List<UserInfoModel>>> =
        withContext(Dispatchers.IO) {
            executeRemoteAPI {
                try {
                    remoteDataSource.getHomeUserInfo(body)
                } catch (e: Exception) {
                    DataState.error(ErrorEntity.ApiError.Network(e.toString())) // Adjust the ErrorEntity type as needed
                }
            }
        }
}
