package com.codesroots.data.repo.vital


import GetVitalRequest
import android.content.Context
import com.codesroots.core.error.ErrorHandlerImpl
import com.codesroots.core.network.BaseDataSource
import com.codesroots.core.network.DataState
import com.codesroots.data.GraphqlRequest
import com.codesroots.data.mapper.vital.VitalSignMapper

import com.codesroots.data.models.response.reports.VitalSignsData
import com.codesroots.data.remote.ApiService
import dagger.hilt.android.qualifiers.ApplicationContext
import javax.inject.Inject

class VitalDataSourceImpl @Inject constructor(
    private val apiService: ApiService,
    @ApplicationContext context: Context,
    errorHandler: ErrorHandlerImpl
) : BaseDataSource(context, errorHandler), IVitalDataSource {


    override suspend fun getVital(requestBody: GraphqlRequest<GetVitalRequest>): DataState<VitalSignsData> =
        getResultRemote(VitalSignMapper()) { apiService.getVitals(body = requestBody) }

}