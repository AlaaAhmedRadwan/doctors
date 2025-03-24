package com.codesroots.data.repo.images


import android.content.ContentValues
import android.util.Log
import com.codesroots.data.models.request.images.GetImagesRequest
import com.codesroots.core.network.DataState
import com.codesroots.core.network.executeRemoteAPI
import com.codesroots.data.GraphqlQueryRequest
import com.codesroots.data.GraphqlRequest
import com.codesroots.data.models.request.images.UploadImagesRequest
import com.codesroots.data.models.request.images.delete.DeleteXrayRequest
import com.codesroots.data.models.response.images.category.Raycat
import com.codesroots.data.models.response.images.delete.DeleteXrayResponse
import com.codesroots.data.models.response.images.xray.Data
import com.codesroots.data.models.ui.categories.CategoryItemUI

import com.codesroots.data.models.ui.images.Xray

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.withContext
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.RequestBody.Companion.toRequestBody
import java.io.File
import javax.inject.Inject

class ImagesRepositoryImpl @Inject constructor(
    private val remoteDataSource: ImagesDataSourceImpl,
) : ImagesRepository {


    override suspend fun getImages(patientID:String): Flow<DataState<List<Data>>> =
        withContext(Dispatchers.IO) {
            executeRemoteAPI {
                remoteDataSource.getImages(patientID)
            }
        }
    override suspend fun deleteXray(request: DeleteXrayRequest): Flow<DataState<DeleteXrayResponse>> =
        withContext(Dispatchers.IO) {
            executeRemoteAPI {
                remoteDataSource.deleteXray(request)
            }
        }


    override suspend fun getXrayCategories(requestBody: GraphqlQueryRequest): Flow<DataState<List<Raycat?>>> =
        withContext(Dispatchers.IO) {
            executeRemoteAPI {
                remoteDataSource.getImagesCategories(requestBody)
            }
        }
}