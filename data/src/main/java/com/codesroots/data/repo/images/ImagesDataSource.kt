package com.codesroots.data.repo.images

import com.codesroots.data.models.request.images.GetImagesRequest
import com.codesroots.core.network.DataState
import com.codesroots.data.GraphqlRequest

import com.codesroots.data.models.ui.images.Xray

interface ImagesDataSource {
    suspend fun getImages(requestBody: GraphqlRequest<GetImagesRequest>): DataState<List<Xray>>

}