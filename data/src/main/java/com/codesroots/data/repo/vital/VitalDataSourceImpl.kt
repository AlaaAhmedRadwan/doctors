package com.codesroots.data.repo.vital


import GetVitalRequest
import android.content.Context
import com.codesroots.core.error.ErrorHandlerImpl
import com.codesroots.core.network.BaseDataSource
import com.codesroots.core.network.DataState
import com.codesroots.data.GraphqlQueryRequest
import com.codesroots.data.GraphqlRequest
import com.codesroots.data.mapper.LoginMapper
import com.codesroots.data.mapper.SignupMapper
import com.codesroots.data.mapper.VitalSignMapper
import com.codesroots.data.models.response.auth.login.LoginResponse
import com.codesroots.data.models.request.auth.login.LoginRequest
import com.codesroots.data.models.request.auth.signup.SignupRequest

import com.codesroots.data.models.response.auth.signup.SignupResponse
import com.codesroots.data.models.response.vitalsigns.VitalSignsData
import com.codesroots.data.remote.ApiService
import com.codesroots.data.repo.vital.IVitalDataSource
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class VitalDataSourceImpl @Inject constructor(
    private val apiService: ApiService,
    @ApplicationContext context: Context,
    errorHandler: ErrorHandlerImpl
) : BaseDataSource(context, errorHandler), IVitalDataSource {


    override suspend fun getVital(requestBody: GraphqlRequest<GetVitalRequest>): DataState<VitalSignsData> =
        getResultRemote(VitalSignMapper()) { apiService.getVitals(body = requestBody) }

}