package com.codesroots.data.repo.images

import com.codesroots.core.error.ErrorEntity
import com.codesroots.data.models.request.images.GetImagesRequest
import com.codesroots.core.network.DataState
import com.codesroots.data.GraphqlQueryRequest
import com.codesroots.data.GraphqlRequest
import com.codesroots.data.models.request.images.GetImagesCatsRequest
import com.codesroots.data.models.request.images.UploadImagesRequest
import com.codesroots.data.models.request.images.delete.DeleteXrayRequest
import com.codesroots.data.models.response.images.category.ImagesCategoryResponse
import com.codesroots.data.models.response.images.category.ImagesCategoryResponseX
import com.codesroots.data.models.response.images.category.Raycat
import com.codesroots.data.models.response.images.delete.DeleteXrayResponse
import com.codesroots.data.models.response.images.xray.Data
import com.codesroots.data.models.ui.MedicineModel

import com.codesroots.data.models.ui.images.Xray
import java.io.File
import javax.inject.Inject

interface ImagesDataSource {
    suspend fun getImages(patientID:String): DataState<List<Data>>
    suspend fun deleteXray(requestBody: DeleteXrayRequest): DataState<DeleteXrayResponse>

    suspend fun getImagesCategories(requestBody: GraphqlQueryRequest): DataState<List<Raycat?>>
    suspend fun uploadImage(
        patientId: String,
        name: String,
        xRaycatID: String,
        patient:String,

        photoFiles: List<File>
    ): DataState<ImagesCategoryResponseX>
}