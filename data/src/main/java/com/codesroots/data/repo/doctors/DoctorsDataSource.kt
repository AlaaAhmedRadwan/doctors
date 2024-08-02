package com.codesroots.data.repo.doctors

import com.codesroots.core.error.ErrorEntity
import com.codesroots.data.models.request.images.GetImagesRequest
import com.codesroots.core.network.DataState
import com.codesroots.data.GraphqlQueryRequest
import com.codesroots.data.GraphqlRequest
import com.codesroots.data.models.request.categories.GetCategoriesRequest
import com.codesroots.data.models.request.categories.filter.FilterRequestData
import com.codesroots.data.models.request.doctordetails.GetDoctorsRequest
import com.codesroots.data.models.request.images.UploadImagesRequest
import com.codesroots.data.models.response.appointments.Doctorz
import com.codesroots.data.models.ui.categories.CategoryItemUI
import com.codesroots.data.models.ui.doctors.DoctorsDataResponse
import com.codesroots.data.models.ui.doctors.filter.FilterDataUI

import com.codesroots.data.models.ui.images.Xray
import java.io.File
import javax.inject.Inject

interface DoctorsDataSource {
    suspend fun getDoctors(requestBody: GraphqlRequest<GetDoctorsRequest>): DataState<List<FilterDataUI>>
    suspend fun doctorFilter(requestBody: FilterRequestData): DataState<List<FilterDataUI>>
    suspend fun getDoctorsCategories(requestBody: GraphqlQueryRequest): DataState<List<CategoryItemUI?>>


}