package com.codesroots.data.repo.medicine


import android.content.Context
import com.codesroots.core.error.ErrorHandlerImpl
import com.codesroots.core.network.BaseDataSource
import com.codesroots.core.network.DataState
import com.codesroots.data.GraphqlQueryRequest
import com.codesroots.data.GraphqlRequest
import com.codesroots.data.mapper.medicine.DeleteMedicineReminderMapper
import com.codesroots.data.mapper.medicine.MedicineMapper
import com.codesroots.data.mapper.medicine.add.AddMedicineMapper
import com.codesroots.data.mapper.medicine.medicine_time.MedicineTimesMapper
import com.codesroots.data.mapper.medicine_details.CheckMedicineMapper
import com.codesroots.data.mapper.medicine_details.DelayMedicineReminderMapper
import com.codesroots.data.mapper.medicine_details.MedicineDetailsMapper
import com.codesroots.data.mapper.medicine_details.TakeMedicineMapper
import com.codesroots.data.mapper.medicine_list.MedicineListMapper
import com.codesroots.data.models.request.medicine.AddMedicineRequest
import com.codesroots.data.models.request.medicine.CheckMedicine
import com.codesroots.data.models.request.medicine.DelayMedicineRequest
import com.codesroots.data.models.request.medicine.DeleteMedicineReminder
import com.codesroots.data.models.request.medicine.GetMedicineDetailsRequest
import com.codesroots.data.models.request.medicine.GetMedicineListRequest
import com.codesroots.data.models.request.medicine.takemedicine.TakeMedicineRequest
import com.codesroots.data.models.response.delay_reminder.DelayReminderResponse
import com.codesroots.data.models.response.medications.addmedicine.AddMedicineResponse
import com.codesroots.data.models.response.medications.check_medicine.CheckMedicineResponse
import com.codesroots.data.models.response.medications_time.Medicationtime
import com.codesroots.data.models.response.medicine_details.MedicineDetailsModel
import com.codesroots.data.models.response.medicine_list.MedicineListModel
import com.codesroots.data.models.response.takemedicine.TakeMedicineResponse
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

    override suspend fun getMedicineList(
        requestBody: GetMedicineListRequest,
        patientID: String
    ): DataState<MedicineListModel> =
        getResultRemote(MedicineListMapper()) {
            apiService.getMedicineList(
                body = requestBody,
                patientID
            )
        }

    override suspend fun getMedicineDetailsList(
        requestBody: GetMedicineDetailsRequest,
        patientID: String
    ): DataState<MedicineDetailsModel> =
        getResultRemote(MedicineDetailsMapper()) {
            apiService.getMedicineDetails(
                body = requestBody,
                patientID
            )
        }

    override suspend fun delayMedicineReminder(
        requestBody: DelayMedicineRequest,

    ): DataState<DelayReminderResponse> =
        getResultRemote(DelayMedicineReminderMapper()) {
            apiService.delayMedicineReminder(
                body = requestBody,

            )
        }

    override suspend fun takeMedicine(
        requestBody: TakeMedicineRequest,
        patientID: String
    ): DataState<TakeMedicineResponse> =
        getResultRemote(TakeMedicineMapper()) {
            apiService.takeMedicine(
                patientID,
                body = requestBody,

            )
        }

    override suspend fun getMedicineTimes(requestBody: GraphqlQueryRequest): DataState<List<Medicationtime>> =
        getResultRemote(MedicineTimesMapper()) { apiService.getMedicineTimes(body = requestBody) }


    override suspend fun checkMedicine(requestBody: GraphqlRequest<CheckMedicine>): DataState<CheckMedicineResponse> =
        getResultRemote(CheckMedicineMapper()) {
            apiService.checkMedicine(body = requestBody)
        }

    override suspend fun addMedicine(request: AddMedicineRequest,patientID: String): DataState<AddMedicineResponse> {
        val requestBodyMap = createAddMedicineRequestBody(request)
        val photoPart = createPhotoPart(request.photo)

        return getResultRemote(AddMedicineMapper()) {
            apiService.addMedicine(
                patientID,
                name = requestBodyMap["name"],
                id = requestBodyMap["id"],
                amount = requestBodyMap["amount"],
                duration = requestBodyMap["duration"],
                alarm = requestBodyMap["alarm"],
                repeat = requestBodyMap["repeat"],
                weeklyrepeat = requestBodyMap["weeklyrepeat"],
                dailyrepeat = requestBodyMap["dailyrepeat"],
                notes = requestBodyMap["notes"],
                form = requestBodyMap["form"],
                dosesTimes = requestBodyMap["dosesTimes"],
                medicationTimes = requestBodyMap["medicationTimes"],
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

        // Convert String properties safely
        request.name?.let {
            requestBodyMap["name"] = it.toRequestBody("text/plain".toMediaTypeOrNull())
        }
        request.id?.let {
            requestBodyMap["id"] = it.toRequestBody("text/plain".toMediaTypeOrNull())
        }
        request.notes?.let {
            requestBodyMap["notes"] = it.toRequestBody("text/plain".toMediaTypeOrNull())
        }
        request.form?.let {
            requestBodyMap["form"] = it.toRequestBody("text/plain".toMediaTypeOrNull())
        }
        request.medicationTimes?.let {
            requestBodyMap["medicationTimes"] = it.toRequestBody("text/plain".toMediaTypeOrNull())
        }
        request.route?.let {
            requestBodyMap["route"] = it.toRequestBody("text/plain".toMediaTypeOrNull())
        }

        // Convert List<String> to JSON array safely
        request.dosesTimes?.takeIf { it.isNotEmpty() }?.let { dosesTimesList ->
            val dosesTimesJson = dosesTimesList.joinToString(prefix = "[", postfix = "]") { "\"$it\"" }
            requestBodyMap["dosesTimes"] = dosesTimesJson.toRequestBody("application/json".toMediaTypeOrNull())
        }

        // Convert List<String> medicationList to JSON array safely
        request.medicationList?.let {

            requestBodyMap["medicationList"] = it.toRequestBody("text/plain".toMediaTypeOrNull())
        }

        // Convert List<String> medicationList to JSON array safely
        request.nextDoseTime?.let {

            requestBodyMap["nextDoseTime"] = it.toRequestBody("text/plain".toMediaTypeOrNull())
        }

        // Convert Int properties safely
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
        return photo?.takeIf { it.exists() }?.let {
            val requestFile = it.asRequestBody("image/*".toMediaTypeOrNull())
            MultipartBody.Part.createFormData("photo", it.name, requestFile)
        }
    }



}