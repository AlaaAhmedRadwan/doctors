package com.codesroots.data.repo.doctordetails


import android.util.Log
import com.codesroots.core.error.ErrorEntity
import com.codesroots.core.local.SharedPrefEncryptionUtil
import com.codesroots.core.network.DataState
import com.codesroots.core.network.executeRemoteAPI
import com.codesroots.data.models.response.auth.login.LoginResponse
import com.codesroots.data.models.request.auth.login.LoginRequest
import com.codesroots.data.models.request.auth.signup.SignupRequest
import com.codesroots.data.models.request.doctordetails.DoctorDetailsRequest
import com.codesroots.data.models.response.auth.signup.SignupResponse
import com.codesroots.data.models.response.doctordetails.DoctorDetailsData

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.withContext
import javax.inject.Inject

class DoctorDetailsRepositoryImpl @Inject constructor(
    private val remoteDataSource: DoctorDetailsDataSourceImpl
) : IDoctorDetailsRepository {

    override suspend fun doctorDetails(id: DoctorDetailsRequest): Flow<DataState<DoctorDetailsData>> =
        withContext(Dispatchers.IO) {
            executeRemoteAPI {
                try {
                    remoteDataSource.doctorDetails(id)
                } catch (e: Exception) {
                    Log.e("DoctorDetailsRepositoryImpl", "Error during doctorDetails", e)
                    DataState.error(ErrorEntity.ApiError.Network(e.toString())) // Adjust the ErrorEntity type as needed
                }
            }
        }
}

