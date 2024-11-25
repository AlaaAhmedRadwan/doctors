package com.codesroots.data.repo.medicine


import android.content.Context
import com.codesroots.core.error.ErrorHandlerImpl
import com.codesroots.core.network.BaseDataSource
import com.codesroots.core.network.DataState
import com.codesroots.core.utils.toRequestBody
import com.codesroots.data.GraphqlQueryRequest
import com.codesroots.data.GraphqlRequest
import com.codesroots.data.mapper.medicine.DeleteMedicineReminderMapper
import com.codesroots.data.mapper.medicine.MedicineMapper
import com.codesroots.data.mapper.medicine.add.AddMedicineMapper
import com.codesroots.data.models.request.medicine.AddMedicineRequest
import com.codesroots.data.models.request.medicine.DeleteMedicineReminder
import com.codesroots.data.models.response.medications.addmedicine.AddMedicineResponse
import com.codesroots.data.models.ui.MedicineModel
import com.codesroots.data.remote.ApiService
import dagger.hilt.android.qualifiers.ApplicationContext
import okhttp3.MediaType.Companion.toMediaTypeOrNull
import okhttp3.MultipartBody
import okhttp3.RequestBody
import okhttp3.RequestBody.Companion.asRequestBody
import okhttp3.RequestBody.Companion.toRequestBody
import java.io.File
import javax.inject.Inject

class MedicineDataSourceImpl @Inject constructor(
    private val apiService: ApiService,
    @ApplicationContext context: Context,
    errorHandler: ErrorHandlerImpl
) : BaseDataSource(context, errorHandler), MedicineDataSource {

    override suspend fun getMedicine(requestBody: GraphqlQueryRequest): DataState<List<MedicineModel>> =
        getResultRemote(MedicineMapper()) { apiService.getMedicine(body = requestBody) }

    override suspend fun addMedicine(request: AddMedicineRequest): DataState<AddMedicineResponse> {
        val requestBodyMap = createAddMedicineRequestBody(request)
        val photoPart = createPhotoPart(request.photo)

        return getResultRemote(AddMedicineMapper()) {
            apiService.addMedicine(
                name = requestBodyMap["name"],
                amount = requestBodyMap["amount"],
                duration = requestBodyMap["duration"],
                alarm = requestBodyMap["alarm"],
                repeat = requestBodyMap["repeat"],
                weeklyrepeat = requestBodyMap["weeklyrepeat"],
                dailyrepeat = requestBodyMap["dailyrepeat"],
                notes = requestBodyMap["notes"],
                photo = photoPart
            )
        }
    }

    override suspend fun deleteMedicineReminder(requestBody: GraphqlRequest<DeleteMedicineReminder>): DataState<Boolean?> =
        getResultRemote(DeleteMedicineReminderMapper()) {
            apiService.deleteMedicineReminder(body = requestBody)
        }
    private fun createAddMedicineRequestBody(request: AddMedicineRequest): Map<String, RequestBody> {
        val requestBodyMap = mutableMapOf<String, RequestBody>()

        // Convert String properties
        request.name?.let {
            requestBodyMap["name"] = it.toRequestBody("text/plain".toMediaTypeOrNull())
        }

        request.notes?.let {
            requestBodyMap["notes"] = it.toRequestBody("text/plain".toMediaTypeOrNull())
        }

        // Convert Int properties
        request.amount?.let {
            requestBodyMap["amount"] = it.toString().toRequestBody("text/plain".toMediaTypeOrNull())
        }

        request.duration?.let {
            requestBodyMap["duration"] = it.toString().toRequestBody("text/plain".toMediaTypeOrNull())
        }

        request.alarm?.let {
            requestBodyMap["alarm"] = it.toString().toRequestBody("text/plain".toMediaTypeOrNull())
        }

        request.repeat?.let {
            requestBodyMap["repeat"] = it.toString().toRequestBody("text/plain".toMediaTypeOrNull())
        }

        request.weeklyrepeat?.let {
            requestBodyMap["weeklyrepeat"] = it.toString().toRequestBody("text/plain".toMediaTypeOrNull())
        }

        request.dailyrepeat?.let {
            requestBodyMap["dailyrepeat"] = it.toString().toRequestBody("text/plain".toMediaTypeOrNull())
        }

        return requestBodyMap
    }

    fun createPhotoPart(photo: File?): MultipartBody.Part? {
        return photo?.let {
            val requestFile = it.asRequestBody("image/*".toMediaTypeOrNull())
            MultipartBody.Part.createFormData("photo", it.name, requestFile)
        }
    }

}