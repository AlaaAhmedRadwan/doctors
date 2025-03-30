package com.codesroots.data.repo.labs


import android.content.ContentValues
import android.content.Context
import android.util.Log
import com.codesroots.core.error.ErrorEntity
import com.codesroots.core.error.ErrorHandlerImpl
import com.codesroots.core.network.BaseDataSource
import com.codesroots.core.network.DataState
import com.codesroots.data.GraphqlQueryRequest
import com.codesroots.data.GraphqlRequest
import com.codesroots.data.mapper.categories.DoctorsCategoriesMapper
import com.codesroots.data.mapper.images.UploadImageMapper
import com.codesroots.data.mapper.images.categories.DeleteXrayMapper
import com.codesroots.data.mapper.images.categories.XrayCategoryMapper
import com.codesroots.data.mapper.images.categories.XrayCatsMapper
import com.codesroots.data.mapper.labs.LabsMapper
import com.codesroots.data.mapper.labs.UploadFilesMapper
import com.codesroots.data.mapper.labs.categories.LabsCatsMapper
import com.codesroots.data.mapper.medicine_details.TakeMedicineMapper
import com.codesroots.data.models.request.images.delete.DeleteXrayRequest

import com.codesroots.data.models.response.images.category.Raycat
import com.codesroots.data.models.response.images.delete.DeleteXrayResponse
import com.codesroots.data.models.response.labs.getlabs.Data
import com.codesroots.data.models.response.labs.Labcat
import com.codesroots.data.models.response.labs.upload.UploadFilesResponse
import com.codesroots.data.models.response.takemedicine.TakeMedicineResponse
import com.codesroots.data.models.ui.categories.CategoryItemUI

import com.codesroots.data.models.ui.images.Xray
import com.codesroots.data.remote.ApiService
import com.google.gson.Gson
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.serialization.encodeToString
import kotlinx.serialization.json.Json
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.MediaType.Companion.toMediaTypeOrNull
import okhttp3.MultipartBody
import okhttp3.RequestBody
import okhttp3.RequestBody.Companion.asRequestBody
import okhttp3.RequestBody.Companion.toRequestBody
import java.io.File
import javax.inject.Inject

class LabsDataSourceImpl @Inject constructor(
    private val apiService: ApiService,
    @ApplicationContext context: Context,
    errorHandler: ErrorHandlerImpl
) : BaseDataSource(context, errorHandler), LabsDataSource {
    override suspend fun getLabs(patientID:String): DataState<List<Data>> =
        getResultRemote(LabsMapper()) { apiService.getLabs(patientId = patientID) }

    override suspend fun uploadFiles(
        patientId: String,
        name: String,
        labcat: String,
        patient: String,
        fileList: List<File> // Change parameter name to reflect that it's general files
    ): DataState<UploadFilesResponse> {
        return try {
            // Convert JSON data to String
            val jsonData = Json.encodeToString(
                mapOf(
                    "patient" to patientId,
                    "labcat" to labcat,
                    "name" to name
                )
            )

            // Create RequestBody for JSON data
            val dataPart: RequestBody = jsonData.toRequestBody("application/json".toMediaTypeOrNull())

            // Convert image files to MultipartBody.Part list
            val photoParts = fileList.map { file ->
                MultipartBody.Part.createFormData(
                    "photo",  // Ensure this matches the API's key for images
                    file.name,
                    file.asRequestBody("image/*".toMediaTypeOrNull())
                )
            }

            Log.i("UPLOAD_FILES", "Uploading Files: $fileList")

            getResultRemote(UploadFilesMapper()) {
                apiService.uploadLabs(
                    patientId,
                    data = dataPart,  // JSON as a string in multipart form-data
                    files = photoParts  // List of files
                )
            }
        } catch (e: Exception) {
            Log.e("UPLOAD_FILES", "uploadFiles error: ", e)
            DataState.error(ErrorEntity.ApiError.Unknown(e.message ?: "Unknown error"))
        }
    }



    override suspend fun getLabsCategories(requestBody: GraphqlQueryRequest): DataState<List<Labcat?>> =
        getResultRemote(LabsCatsMapper()) { apiService.getLabsCategories(body = requestBody) }

    override suspend fun deleteLabs(
        requestBody: DeleteXrayRequest
    ): DataState<DeleteXrayResponse> =
        getResultRemote(DeleteXrayMapper()) {
            apiService.deleteLabs(requestBody)
        }



}
