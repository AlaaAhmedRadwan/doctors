package com.codesroots.data.repo.doctordetails


import android.content.Context
import com.codesroots.core.error.ErrorHandlerImpl
import com.codesroots.core.network.BaseDataSource
import com.codesroots.core.network.DataState
import com.codesroots.data.mapper.doctordetails.DoctorDetailsMapper
import com.codesroots.data.models.request.doctordetails.DoctorDetailsRequest
import com.codesroots.data.models.response.doctordetails.DoctorDetailsData
import com.codesroots.data.remote.ApiService
import dagger.hilt.android.qualifiers.ApplicationContext
import javax.inject.Inject

class DoctorDetailsDataSourceImpl @Inject constructor(
    private val apiService: ApiService,
    @ApplicationContext context: Context,
    errorHandler: ErrorHandlerImpl
) : BaseDataSource(context, errorHandler), IDoctorDetailsDataSource {
    override suspend fun doctorDetails(id:  DoctorDetailsRequest): DataState<DoctorDetailsData> =
        getResultRemote(DoctorDetailsMapper()) { apiService.getDoctorDetails(id) }


}