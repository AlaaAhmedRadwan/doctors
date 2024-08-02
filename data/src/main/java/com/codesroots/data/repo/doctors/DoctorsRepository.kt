package com.codesroots.data.repo.doctors

import com.codesroots.data.models.request.images.GetImagesRequest
import com.codesroots.core.network.DataState
import com.codesroots.data.GraphqlQueryRequest
import com.codesroots.data.GraphqlRequest
import com.codesroots.data.models.request.categories.GetCategoriesRequest
import com.codesroots.data.models.request.categories.filter.FilterRequestData
import com.codesroots.data.models.request.doctordetails.GetDoctorsRequest
import com.codesroots.data.models.ui.categories.CategoryItemUI
import com.codesroots.data.models.ui.doctors.DoctorsDataResponse
import com.codesroots.data.models.ui.doctors.filter.FilterDataUI

import com.codesroots.data.models.ui.images.Xray

import kotlinx.coroutines.flow.Flow

interface DoctorsRepository {
    suspend fun getDoctors(requestBody: GraphqlRequest<GetDoctorsRequest>): Flow<DataState<List<FilterDataUI>>>
    suspend fun getDoctorsCategories(requestBody: GraphqlQueryRequest): Flow<DataState<List<CategoryItemUI?>>>
    suspend fun doctorFilter(requestBody: FilterRequestData): Flow<DataState<List<FilterDataUI>>>

}