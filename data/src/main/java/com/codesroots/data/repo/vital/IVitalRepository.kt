package com.codesroots.data.repo.vital

import GetVitalRequest
import com.codesroots.core.network.DataState
import com.codesroots.data.GraphqlRequest

import com.codesroots.data.models.response.reports.VitalSignsData

import kotlinx.coroutines.flow.Flow

interface IVitalRepository {

    suspend fun getVital(requestBody: GraphqlRequest<GetVitalRequest>): Flow<DataState<VitalSignsData>>

}