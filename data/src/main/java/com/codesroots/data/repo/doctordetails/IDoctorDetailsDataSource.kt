package com.codesroots.data.repo.doctordetails

import com.codesroots.core.network.DataState
import com.codesroots.data.models.request.doctordetails.DoctorDetailsRequest

import com.codesroots.data.models.response.doctordetails.DoctorDetailsData
import kotlinx.coroutines.flow.Flow

interface IDoctorDetailsDataSource {
    suspend fun doctorDetails(id: DoctorDetailsRequest): DataState<DoctorDetailsData>



}