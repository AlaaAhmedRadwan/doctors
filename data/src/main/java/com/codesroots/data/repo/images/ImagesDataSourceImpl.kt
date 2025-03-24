package com.codesroots.data.repo.images


import android.content.ContentValues
import com.codesroots.data.models.request.images.GetImagesRequest
import android.content.Context
import android.util.Log
import com.codesroots.core.error.ErrorEntity
import com.codesroots.core.error.ErrorHandlerImpl
import com.codesroots.core.network.BaseDataSource
import com.codesroots.core.network.DataState
import com.codesroots.data.GraphqlQueryRequest
import com.codesroots.data.GraphqlRequest
import com.codesroots.data.mapper.categories.DoctorsCategoriesMapper
import com.codesroots.data.mapper.images.ImagesMapper
import com.codesroots.data.mapper.images.UploadImageMapper
import com.codesroots.data.mapper.images.categories.DeleteXrayMapper
import com.codesroots.data.mapper.images.categories.XrayCategoryMapper
import com.codesroots.data.mapper.images.categories.XrayCatsMapper
import com.codesroots.data.mapper.medicine_details.TakeMedicineMapper
import com.codesroots.data.models.request.images.UploadImagesRequest
import com.codesroots.data.models.request.images.delete.DeleteXrayRequest
import com.codesroots.data.models.request.medicine.takemedicine.TakeMedicineRequest
import com.codesroots.data.models.response.images.category.ImagesCategoryResponse
import com.codesroots.data.models.response.images.category.ImagesCategoryResponseX
import com.codesroots.data.models.response.images.category.Raycat
import com.codesroots.data.models.response.images.delete.DeleteXrayResponse
import com.codesroots.data.models.response.images.xray.Data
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

class ImagesDataSourceImpl @Inject constructor(
    private val apiService: ApiService,
    @ApplicationContext context: Context,
    errorHandler: ErrorHandlerImpl
) : BaseDataSource(context, errorHandler), ImagesDataSource {
    override suspend fun getImages(patientID:String): DataState<List<Data>> =
        getResultRemote(ImagesMapper()) { apiService.getImages(patientId = patientID) }


    override suspend fun uploadImage(
        patientId: String,
        name: String,
        xRaycatID: String,
        patient:String,

        photoFiles: List<File>
    ): DataState<ImagesCategoryResponseX> {
        return try {
            // Convert JSON data to String
            val jsonData = Json.encodeToString(
                mapOf(
                    "patient" to patientId,
                    "xRaycat" to xRaycatID,
                    "name" to name
                )
            )

            // Create RequestBody for JSON data
            val dataPart: RequestBody = jsonData.toRequestBody("application/json".toMediaTypeOrNull())

            // Convert image files to MultipartBody.Part list
            val photoParts = photoFiles.map { file ->
                MultipartBody.Part.createFormData(
                    "photo",  // Ensure this matches the API's key for images
                    file.name,
                    file.asRequestBody("image/*".toMediaTypeOrNull())
                )
            }

            Log.i("UPLOAD_IMAGE", "uploadImageRepo: Data=$jsonData, Photos=$photoFiles")

            getResultRemote(UploadImageMapper()) {
                apiService.uploadXrays(
                    patientId,
                    data = dataPart,  // JSON as a string in multipart form-data
                    photos = photoParts  // List of image files
                )
            }
        } catch (e: Exception) {
            Log.e("UPLOAD_IMAGE", "uploadImage error: ", e)
            DataState.error(ErrorEntity.ApiError.Unknown(e.message ?: "Unknown error"))
        }
    }

    override suspend fun getImagesCategories(requestBody: GraphqlQueryRequest): DataState<List<Raycat?>> =
        getResultRemote(XrayCatsMapper()) { apiService.getXrayCategories(body = requestBody) }

    override suspend fun deleteXray(
        requestBody: DeleteXrayRequest
    ): DataState<DeleteXrayResponse> =
        getResultRemote(DeleteXrayMapper()) {
            apiService.deleteXray(requestBody)
        }



}
