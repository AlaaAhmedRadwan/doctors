package com.codesroots.data.repo.images

import com.codesroots.core.error.ErrorEntity
import com.codesroots.data.models.request.images.GetImagesRequest
import com.codesroots.core.network.DataState
import com.codesroots.data.GraphqlRequest
import com.codesroots.data.models.request.images.UploadImagesRequest

import com.codesroots.data.models.ui.images.Xray
import java.io.File
import javax.inject.Inject

interface ImagesDataSource {
    suspend fun getImages(requestBody: GraphqlRequest<GetImagesRequest>): DataState<List<Xray>>
    suspend fun uploadImage(requestBody: GraphqlRequest<UploadImagesRequest>, photoFiles: List<File>): DataState<com.codesroots.data.models.response.images.upload.Xray>
}