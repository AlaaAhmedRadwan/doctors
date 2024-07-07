package com.codesroots.data.repo.images


import com.codesroots.data.models.request.images.GetImagesRequest
import com.codesroots.core.network.DataState
import com.codesroots.core.network.executeRemoteAPI
import com.codesroots.data.GraphqlRequest

import com.codesroots.data.models.ui.images.Xray

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.withContext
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