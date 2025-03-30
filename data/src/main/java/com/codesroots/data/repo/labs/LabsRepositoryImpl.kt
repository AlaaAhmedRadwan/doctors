package com.codesroots.data.repo.labs


import android.content.ContentValues
import android.util.Log
import com.codesroots.core.network.DataState
import com.codesroots.core.network.executeRemoteAPI
import com.codesroots.data.GraphqlQueryRequest
import com.codesroots.data.GraphqlRequest
import com.codesroots.data.models.request.images.delete.DeleteXrayRequest
import com.codesroots.data.models.response.images.category.Raycat
import com.codesroots.data.models.response.images.delete.DeleteXrayResponse
import com.codesroots.data.models.response.labs.getlabs.Data
import com.codesroots.data.models.response.labs.Labcat
import com.codesroots.data.models.ui.categories.CategoryItemUI

import com.codesroots.data.models.ui.images.Xray

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.withContext
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.RequestBody.Companion.toRequestBody
import java.io.File
import javax.inject.Inject

class LabsRepositoryImpl @Inject constructor(
    private val remoteDataSource: LabsDataSourceImpl,
) : LabsRepository {


    override suspend fun getLabs(patientID:String): Flow<DataState<List<Data>>> =
        withContext(Dispatchers.IO) {
            executeRemoteAPI {
                remoteDataSource.getLabs(patientID)
            }
        }
    override suspend fun deleteLabs(request: DeleteXrayRequest): Flow<DataState<DeleteXrayResponse>> =
        withContext(Dispatchers.IO) {
            executeRemoteAPI {
                remoteDataSource.deleteLabs(request)
            }
        }


    override suspend fun getLabsCategories(requestBody: GraphqlQueryRequest): Flow<DataState<List<Labcat?>>> =
        withContext(Dispatchers.IO) {
            executeRemoteAPI {
                remoteDataSource.getLabsCategories(requestBody)
            }
        }
}