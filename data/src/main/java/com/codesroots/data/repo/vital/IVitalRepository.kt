package com.codesroots.data.repo.vital

import com.codesroots.core.network.DataState
import com.codesroots.data.GraphqlQueryRequest
import com.codesroots.data.models.response.auth.login.LoginResponse
import com.codesroots.data.models.request.auth.login.LoginRequest

import com.codesroots.data.models.response.auth.signup.SignupResponse
import com.codesroots.data.models.response.vitalsigns.VitalSignsData

import kotlinx.coroutines.flow.Flow

interface IVitalRepository {

    suspend fun getVital(requestBody: GraphqlQueryRequest): Flow<DataState<VitalSignsData>>

}