package com.codesroots.data.repo.vital


import com.codesroots.core.local.SharedPrefEncryptionUtil
import com.codesroots.core.network.DataState
import com.codesroots.core.network.executeRemoteAPI
import com.codesroots.data.GraphqlQueryRequest

import com.codesroots.data.models.response.vitalsigns.VitalSignsData

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.withContext
import javax.inject.Inject

class VitalRepositoryImpl @Inject constructor(
    private val remoteDataSource: VitalDataSourceImpl,
    private val prefUtil: SharedPrefEncryptionUtil
) : IVitalRepository {


    override suspend fun getVital(requestBody: GraphqlQueryRequest): Flow<DataState<VitalSignsData>> =
        withContext(Dispatchers.IO) {
            executeRemoteAPI {
                remoteDataSource.getVital(requestBody)
            }
        }

}