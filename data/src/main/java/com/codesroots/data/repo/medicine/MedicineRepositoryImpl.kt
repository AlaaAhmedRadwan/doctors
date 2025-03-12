package com.codesroots.data.repo.medicine


import GetVitalRequest
import com.codesroots.core.local.SharedPrefEncryptionUtil
import com.codesroots.core.network.DataState
import com.codesroots.core.network.executeGraphQl
import com.codesroots.core.network.executeRemoteAPI
import com.codesroots.data.GraphqlQueryRequest
import com.codesroots.data.GraphqlRequest
import com.codesroots.data.mapper.medicine.DeleteMedicineReminderMapper
import com.codesroots.data.mapper.medicine_list.MedicineListMapper
import com.codesroots.data.models.request.medicine.AddMedicineRequest
import com.codesroots.data.models.request.medicine.CheckMedicine
import com.codesroots.data.models.request.medicine.DelayMedicineRequest
import com.codesroots.data.models.request.medicine.DeleteMedicineReminder
import com.codesroots.data.models.request.medicine.GetMedicineDetailsRequest
import com.codesroots.data.models.request.medicine.GetMedicineListRequest
import com.codesroots.data.models.request.medicine.GetMedicineRequest
import com.codesroots.data.models.request.medicine.takemedicine.TakeMedicineRequest
import com.codesroots.data.models.response.delay_reminder.DelayReminderResponse
import com.codesroots.data.models.response.medications.addmedicine.AddMedicineResponse
import com.codesroots.data.models.response.medications.check_medicine.CheckMedicineResponse
import com.codesroots.data.models.response.medications_time.Medicationtime
import com.codesroots.data.models.response.medicine_details.MedicineDetailsModel
import com.codesroots.data.models.response.medicine_list.MedicineListModel

import com.codesroots.data.models.response.reports.VitalSignsData
import com.codesroots.data.models.response.takemedicine.TakeMedicineResponse
import com.codesroots.data.models.ui.MedicineModel

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.withContext
import javax.inject.Inject

class MedicineRepositoryImpl @Inject constructor(
    private val remoteDataSource: MedicineDataSourceImpl,
) : MedicineRepository {
    override suspend fun getMedicine(requestBody: GraphqlQueryRequest): Flow<DataState<List<MedicineModel>>> =
        withContext(Dispatchers.IO) {
            executeRemoteAPI {
                remoteDataSource.getMedicine(requestBody)
            }
        }
    override suspend fun getMedicineList(requestBody: GetMedicineListRequest,patientID: String): Flow<DataState<MedicineListModel>> =
        withContext(Dispatchers.IO) {
            executeRemoteAPI {
                remoteDataSource.getMedicineList(requestBody,patientID)
            }
        }
 override suspend fun getMedicineDetailsList(requestBody: GetMedicineDetailsRequest, patientID: String): Flow<DataState<MedicineDetailsModel>> =
        withContext(Dispatchers.IO) {
            executeRemoteAPI {
                remoteDataSource.getMedicineDetailsList(requestBody,patientID)
            }
        }

    override suspend fun delayMedicineReminder(requestBody: DelayMedicineRequest): Flow<DataState<DelayReminderResponse>> =
        withContext(Dispatchers.IO) {
            executeRemoteAPI {
                remoteDataSource.delayMedicineReminder(requestBody)
            }
        }

    override suspend fun takeMedicine(requestBody: TakeMedicineRequest,patientID: String): Flow<DataState<TakeMedicineResponse>> =
        withContext(Dispatchers.IO) {
            executeRemoteAPI {
                remoteDataSource.takeMedicine(requestBody,patientID)
            }
        }

    override suspend fun getMedicineTimes(requestBody: GraphqlQueryRequest): Flow<DataState<List<Medicationtime>>> =
        withContext(Dispatchers.IO) {
            executeRemoteAPI {
                remoteDataSource.getMedicineTimes(requestBody)
            }
        }

    override suspend fun checkMedicine(requestBody: GraphqlRequest<CheckMedicine>): Flow<DataState<CheckMedicineResponse>> =
        withContext(Dispatchers.IO) {
            executeRemoteAPI {
                remoteDataSource.checkMedicine(requestBody)
            }
        }

    override suspend fun addMedicine(requestBody: AddMedicineRequest,patientID: String): Flow<DataState<AddMedicineResponse>> =
        withContext(Dispatchers.IO) {
            executeRemoteAPI {
                remoteDataSource.addMedicine(requestBody,patientID)
            }
        }

    override suspend fun deleteMedicineReminder(requestBody: GraphqlRequest<DeleteMedicineReminder>): Flow<DataState<Boolean?>> =
        withContext(Dispatchers.IO) {
            executeGraphQl {
                remoteDataSource.deleteMedicineReminder(requestBody)
            }
        }
}