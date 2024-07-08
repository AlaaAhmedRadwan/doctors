package com.codesroots.data.repo.images


import android.content.ContentValues
import com.codesroots.data.models.request.images.GetImagesRequest
import android.content.Context
import android.util.Log
import com.codesroots.core.error.ErrorEntity
import com.codesroots.core.error.ErrorHandlerImpl
import com.codesroots.core.network.BaseDataSource
import com.codesroots.core.network.DataState
import com.codesroots.data.GraphqlRequest
import com.codesroots.data.mapper.images.ImagesMapper
import com.codesroots.data.mapper.images.UploadImageMapper
import com.codesroots.data.models.request.images.UploadImagesRequest

import com.codesroots.data.models.ui.images.Xray
import com.codesroots.data.remote.ApiService
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.serialization.encodeToString
import kotlinx.serialization.json.Json
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.MultipartBody
import okhttp3.RequestBody.Companion.asRequestBody
import okhttp3.RequestBody.Companion.toRequestBody
import java.io.File
import javax.inject.Inject

class ImagesDataSourceImpl @Inject constructor(
    private val apiService: ApiService,
    @ApplicationContext context: Context,
    errorHandler: ErrorHandlerImpl
) : BaseDataSource(context, errorHandler), ImagesDataSource {
    override suspend fun getImages(requestBody: GraphqlRequest<GetImagesRequest>): DataState<List<Xray>> =
        getResultRemote(ImagesMapper()) { apiService.getImages(body = requestBody) }


    private val json = Json { encodeDefaults = true }


    override suspend fun uploadImage(requestBody: GraphqlRequest<UploadImagesRequest>, photoFiles: List<File>): DataState<com.codesroots.data.models.response.images.upload.Xray> {
        return try {
            val queryBody = requestBody.query.toRequestBody("application/json".toMediaType())
            val variablesBody = Json.encodeToString(requestBody.variables).toRequestBody("application/json".toMediaType())

            // Create a list of MultipartBody.Part for the photos
            val photoParts = photoFiles.map { file ->
                MultipartBody.Part.createFormData(
                    "photo",
                    file.name,
                    file.asRequestBody("image/*".toMediaType())
                )
            }

            Log.i(ContentValues.TAG, "uploadImageRepo: $photoFiles $queryBody $variablesBody ")

            getResultRemote(UploadImageMapper()) {
                apiService.uploadImage(
                    query = queryBody,
                    variables = variablesBody,
                    photo = photoParts
                )
            }
        } catch (e: Exception) {
            Log.e(ContentValues.TAG, "uploadImage error: ", e)
            DataState.error(ErrorEntity.ApiError.Unknown(e.message ?: "Unknown error"))
        }
    }



}
