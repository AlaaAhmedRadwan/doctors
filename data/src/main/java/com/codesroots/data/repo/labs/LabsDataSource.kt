package com.codesroots.data.repo.labs

import com.codesroots.core.error.ErrorEntity
import com.codesroots.core.network.DataState
import com.codesroots.data.GraphqlQueryRequest
import com.codesroots.data.GraphqlRequest

import com.codesroots.data.models.request.images.delete.DeleteXrayRequest

import com.codesroots.data.models.response.images.category.Raycat
import com.codesroots.data.models.response.images.delete.DeleteXrayResponse
import com.codesroots.data.models.response.labs.getlabs.Data
import com.codesroots.data.models.response.labs.Labcat
import com.codesroots.data.models.response.labs.getlabs.LabsResponse
import com.codesroots.data.models.response.labs.upload.UploadFilesResponse
import com.codesroots.data.models.ui.MedicineModel

import com.codesroots.data.models.ui.images.Xray
import java.io.File
import javax.inject.Inject

interface LabsDataSource {
    suspend fun getLabs(patientID:String): DataState<List<Data>>
    suspend fun deleteLabs(requestBody: DeleteXrayRequest): DataState<DeleteXrayResponse>

    suspend fun getLabsCategories(requestBody: GraphqlQueryRequest): DataState<List<Labcat?>>

    suspend fun uploadFiles(
        patientId: String,
        name: String,
        labcat: String,
        patient:String,

        photoFiles: List<File>
    ): DataState<UploadFilesResponse>
}