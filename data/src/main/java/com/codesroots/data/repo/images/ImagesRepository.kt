package com.codesroots.data.repo.images

import com.codesroots.data.models.request.images.GetImagesRequest
import com.codesroots.core.network.DataState
import com.codesroots.data.GraphqlRequest
import com.codesroots.data.models.request.images.UploadImagesRequest

import com.codesroots.data.models.ui.images.Xray

import kotlinx.coroutines.flow.Flow
import java.io.File

interface ImagesRepository {
    suspend fun getImages(requestBody: GraphqlRequest<GetImagesRequest>): Flow<DataState<List<Xray>>>

}