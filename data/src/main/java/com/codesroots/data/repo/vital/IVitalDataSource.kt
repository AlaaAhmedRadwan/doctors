package com.codesroots.data.repo.vital

import GetVitalRequest
import com.codesroots.core.network.DataState
import com.codesroots.data.GraphqlRequest

import com.codesroots.data.models.response.reports.VitalSignsData

interface IVitalDataSource {

    suspend fun getVital(requestBody: GraphqlRequest<GetVitalRequest>): DataState<VitalSignsData>


}