package com.codesroots.data.repo.doctors


import android.content.ContentValues
import android.util.Log
import com.codesroots.core.error.ErrorEntity
import com.codesroots.data.models.request.images.GetImagesRequest
import com.codesroots.core.network.DataState
import com.codesroots.core.network.executeRemoteAPI
import com.codesroots.data.GraphqlQueryRequest
import com.codesroots.data.GraphqlRequest
import com.codesroots.data.models.request.categories.GetCategoriesRequest
import com.codesroots.data.models.request.categories.filter.FilterRequestData
import com.codesroots.data.models.request.doctordetails.GetDoctorsRequest
import com.codesroots.data.models.request.images.UploadImagesRequest
import com.codesroots.data.models.ui.categories.CategoryItemUI
import com.codesroots.data.models.ui.doctors.DoctorsDataResponse
import com.codesroots.data.models.ui.doctors.filter.FilterDataUI

import com.codesroots.data.models.ui.images.Xray

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.withContext
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.RequestBody.Companion.toRequestBody
import java.io.File
import javax.inject.Inject

class DoctorsRepositoryImpl @Inject constructor(
    private val remoteDataSource: DoctorsDataSourceImpl,
) : DoctorsRepository {


    override suspend fun getDoctors(requestBody:GraphqlRequest<GetDoctorsRequest>): Flow<DataState<List<FilterDataUI>>> =
        withContext(Dispatchers.IO) {

            executeRemoteAPI {
                try {
                remoteDataSource.getDoctors(requestBody)
                } catch (e: Exception) {
                    Log.e("DoctorDetailsRepositoryImpl", "Error during Doctors", e)
                    DataState.error(ErrorEntity.ApiError.Network(e.toString())) // Adjust the ErrorEntity type as needed
                }
            }
        }

    override suspend fun getDoctorsCategories(requestBody: GraphqlQueryRequest): Flow<DataState<List<CategoryItemUI?>>> =
        withContext(Dispatchers.IO) {
            executeRemoteAPI {
                remoteDataSource.getDoctorsCategories(requestBody)
            }
        }

    override suspend fun doctorFilter(requestBody: FilterRequestData): Flow<DataState<List<FilterDataUI>>>
       =    withContext(Dispatchers.IO) {
        executeRemoteAPI {
            val dataState = remoteDataSource.doctorFilter(requestBody)
            Log.d("FilterDoctorsUseCase", "Starting filter request with data: $requestBody")

            dataState

        }
    }



}