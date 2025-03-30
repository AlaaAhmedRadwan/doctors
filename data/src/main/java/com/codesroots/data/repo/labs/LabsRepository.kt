package com.codesroots.data.repo.labs

import com.codesroots.data.models.request.images.GetImagesRequest
import com.codesroots.core.network.DataState
import com.codesroots.data.GraphqlQueryRequest
import com.codesroots.data.GraphqlRequest
import com.codesroots.data.models.request.images.UploadImagesRequest
import com.codesroots.data.models.request.images.delete.DeleteXrayRequest
import com.codesroots.data.models.response.images.category.Raycat
import com.codesroots.data.models.response.images.delete.DeleteXrayResponse
import com.codesroots.data.models.response.labs.getlabs.Data
import com.codesroots.data.models.response.labs.Labcat
import com.codesroots.data.models.ui.categories.CategoryItemUI

import com.codesroots.data.models.ui.images.Xray

import kotlinx.coroutines.flow.Flow
import java.io.File

interface LabsRepository {
    suspend fun getLabs(patientID:String): Flow<DataState<List<Data>>>
    suspend fun deleteLabs(requestBody: DeleteXrayRequest): Flow<DataState<DeleteXrayResponse>>

    suspend fun getLabsCategories(requestBody: GraphqlQueryRequest): Flow<DataState<List<Labcat?>>>

}