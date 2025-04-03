package com.codesroots.data.repo.home


import android.content.Context
import android.util.Log
import com.codesroots.core.error.ErrorEntity
import com.codesroots.core.error.ErrorHandlerImpl
import com.codesroots.core.network.BaseDataSource
import com.codesroots.core.network.DataState
import com.codesroots.data.GraphqlRequest
import com.codesroots.data.mapper.home.change_image.ChangeProfileImageMapper
import com.codesroots.data.mapper.home.reports.HomeReportsMapper
import com.codesroots.data.mapper.home.userinfo.UserInfoMapper
import com.codesroots.data.mapper.labs.UploadFilesMapper
import com.codesroots.data.models.request.home.userinfo.GetUserInfoRequest
import com.codesroots.data.models.response.homereport.HomeReportResponse
import com.codesroots.data.models.response.homereport.UserInfoModel
import com.codesroots.data.models.response.homereport.change_profile_image.ChangeProfileImageResponse
import com.codesroots.data.models.response.labs.upload.UploadFilesResponse

import com.codesroots.data.remote.ApiService
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.serialization.encodeToString
import kotlinx.serialization.json.Json
import okhttp3.MediaType.Companion.toMediaTypeOrNull
import okhttp3.MultipartBody
import okhttp3.RequestBody
import okhttp3.RequestBody.Companion.asRequestBody
import okhttp3.RequestBody.Companion.toRequestBody
import java.io.File
import javax.inject.Inject

class HomeDataSourceImpl @Inject constructor(
    private val apiService: ApiService,
    @ApplicationContext context: Context,
    errorHandler: ErrorHandlerImpl
) : BaseDataSource(context, errorHandler), HomeDataSource {


    override suspend fun getHomeReports(patientID: String): DataState<HomeReportResponse> =
        getResultRemote(HomeReportsMapper()) { apiService.homeReports(patientId = patientID) }
    override suspend fun getHomeUserInfo(body: GraphqlRequest<GetUserInfoRequest>): DataState<List<UserInfoModel>> =
        getResultRemote(UserInfoMapper()) { apiService.getHomeUserInfo(body = body) }

    override suspend fun uploadProfileImage(
        patientId: String,
        photo: File // Accepts only one file
    ): DataState<ChangeProfileImageResponse> {
        return try {
            // Convert JSON data to String
            val jsonData = Json.encodeToString(mapOf("patient" to patientId))

            // Create RequestBody for JSON data
            val dataPart: RequestBody = jsonData.toRequestBody("application/json".toMediaTypeOrNull())

            // Convert file to MultipartBody.Part
            val imagePart = MultipartBody.Part.createFormData(
                "photo",  // Ensure this key matches API expectations
                photo.name,
                photo.asRequestBody("image/*".toMediaTypeOrNull())
            )

            Log.i("UPLOAD_FILE", "Uploading File: ${photo.name}")

            getResultRemote(ChangeProfileImageMapper()) {
                apiService.changePatientImage(
                    patientId,
                    imagePart // Send only one imagePart, NOT a list
                )
            }
        } catch (e: Exception) {
            Log.e("UPLOAD_FILE", "uploadFile error: ", e)
            DataState.error(ErrorEntity.ApiError.Unknown(e.message ?: "Unknown error"))
        }
    }


}