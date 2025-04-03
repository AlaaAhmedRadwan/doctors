package com.codesroots.data.repo.home


import com.codesroots.core.error.ErrorEntity
import com.codesroots.core.network.DataState
import com.codesroots.core.network.executeRemoteAPI
import com.codesroots.data.GraphqlRequest
import com.codesroots.data.models.request.home.userinfo.GetUserInfoRequest
import com.codesroots.data.models.response.homereport.HomeReportResponse
import com.codesroots.data.models.response.homereport.UserInfoModel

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
