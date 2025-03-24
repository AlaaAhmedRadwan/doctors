package com.codesroots.data.repo.images

import com.codesroots.data.models.request.images.GetImagesRequest
import com.codesroots.core.network.DataState
import com.codesroots.data.GraphqlQueryRequest
import com.codesroots.data.GraphqlRequest
import com.codesroots.data.models.request.images.UploadImagesRequest
import com.codesroots.data.models.request.images.delete.DeleteXrayRequest
import com.codesroots.data.models.response.images.category.Raycat
import com.codesroots.data.models.response.images.delete.DeleteXrayResponse
import com.codesroots.data.models.response.images.xray.Data
import com.codesroots.data.models.ui.categories.CategoryItemUI

import com.codesroots.data.models.ui.images.Xray

import kotlinx.coroutines.flow.Flow
import java.io.File

interface ImagesRepository {
    suspend fun getImages(patientID:String): Flow<DataState<List<Data>>>
    suspend fun deleteXray(requestBody: DeleteXrayRequest): Flow<DataState<DeleteXrayResponse>>

    suspend fun getXrayCategories(requestBody: GraphqlQueryRequest): Flow<DataState<List<Raycat?>>>

}