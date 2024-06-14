package com.codesroots.data.repo.doctordetails

import com.codesroots.core.network.DataState
import com.codesroots.data.models.response.auth.login.LoginResponse
import com.codesroots.data.models.request.auth.login.LoginRequest
import com.codesroots.data.models.request.auth.signup.SignupRequest
import com.codesroots.data.models.request.doctordetails.DoctorDetailsRequest

import com.codesroots.data.models.response.auth.signup.SignupResponse
import com.codesroots.data.models.response.doctordetails.DoctorDetailsData


import kotlinx.coroutines.flow.Flow

interface IDoctorDetailsRepository {
    suspend fun doctorDetails(id: DoctorDetailsRequest): Flow<DataState<DoctorDetailsData>>

}