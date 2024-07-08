package com.codesroots.data.repo.images


import android.content.ContentValues
import android.util.Log
import com.codesroots.data.models.request.images.GetImagesRequest
import com.codesroots.core.network.DataState
import com.codesroots.core.network.executeRemoteAPI
import com.codesroots.data.GraphqlRequest
import com.codesroots.data.models.request.images.UploadImagesRequest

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


    override suspend fun getImages(requestBody:GraphqlRequest<GetImagesRequest>): Flow<DataState<List<Xray>>> =
        withContext(Dispatchers.IO) {
            executeRemoteAPI {
                remoteDataSource.getImages(requestBody)
            }
        }

}