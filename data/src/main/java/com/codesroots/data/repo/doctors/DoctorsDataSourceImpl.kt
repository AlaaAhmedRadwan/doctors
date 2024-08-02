package com.codesroots.data.repo.doctors


import android.content.ContentValues
import com.codesroots.data.models.request.images.GetImagesRequest
import android.content.Context
import android.util.Log
import com.codesroots.core.error.ErrorEntity
import com.codesroots.core.error.ErrorHandlerImpl
import com.codesroots.core.network.BaseDataSource
import com.codesroots.core.network.DataState
import com.codesroots.data.GraphqlQueryRequest
import com.codesroots.data.GraphqlRequest
import com.codesroots.data.mapper.categories.DoctorsCategoriesMapper
import com.codesroots.data.mapper.doctors.DoctorMapper
import com.codesroots.data.mapper.doctors.DoctorsMapper
import com.codesroots.data.mapper.doctors.filter.FilterDoctorsMapper
import com.codesroots.data.mapper.images.ImagesMapper
import com.codesroots.data.mapper.images.UploadImageMapper
import com.codesroots.data.models.request.categories.GetCategoriesRequest
import com.codesroots.data.models.request.categories.filter.FilterRequestData
import com.codesroots.data.models.request.doctordetails.GetDoctorsRequest
import com.codesroots.data.models.request.images.UploadImagesRequest
import com.codesroots.data.models.response.appointments.Doctorz
import com.codesroots.data.models.ui.categories.CategoryItemUI
import com.codesroots.data.models.ui.doctors.DoctorsDataResponse
import com.codesroots.data.models.ui.doctors.filter.FilterDataUI

import com.codesroots.data.models.ui.images.Xray
import com.codesroots.data.remote.ApiService
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.serialization.encodeToString
import kotlinx.serialization.json.Json
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.MultipartBody
import okhttp3.RequestBody.Companion.asRequestBody
import okhttp3.RequestBody.Companion.toRequestBody
import java.io.File
import javax.inject.Inject

class DoctorsDataSourceImpl @Inject constructor(
    private val apiService: ApiService,
    @ApplicationContext context: Context,
    errorHandler: ErrorHandlerImpl
) : BaseDataSource(context, errorHandler), DoctorsDataSource {

    override suspend fun getDoctors(requestBody: GraphqlRequest<GetDoctorsRequest>): DataState<List<FilterDataUI>> =
        getResultRemote(DoctorsMapper()) { apiService.getDoctors(body = requestBody) }

    override suspend fun doctorFilter(requestBody: FilterRequestData): DataState<List<FilterDataUI>> =
        getResultRemote(FilterDoctorsMapper()) {apiService.doctorFilter(body = requestBody) }

    override suspend fun getDoctorsCategories(requestBody: GraphqlQueryRequest): DataState<List<CategoryItemUI?>> =
        getResultRemote(DoctorsCategoriesMapper()) { apiService.getDoctorsCategories(body = requestBody) }



}
