package com.codesroots.data.repo.medicine


import GetVitalRequest
import com.codesroots.core.local.SharedPrefEncryptionUtil
import com.codesroots.core.network.DataState
import com.codesroots.core.network.executeGraphQl
import com.codesroots.core.network.executeRemoteAPI
import com.codesroots.data.GraphqlQueryRequest
import com.codesroots.data.GraphqlRequest
import com.codesroots.data.mapper.medicine.DeleteMedicineReminderMapper
import com.codesroots.data.models.request.medicine.AddMedicineRequest
import com.codesroots.data.models.request.medicine.DeleteMedicineReminder
import com.codesroots.data.models.request.medicine.GetMedicineRequest
import com.codesroots.data.models.response.medications.addmedicine.AddMedicineResponse

import com.codesroots.data.models.response.reports.VitalSignsData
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

    override suspend fun addMedicine(requestBody: AddMedicineRequest): Flow<DataState<AddMedicineResponse>> =
        withContext(Dispatchers.IO) {
            executeRemoteAPI {
                remoteDataSource.addMedicine(requestBody)
            }
        }

    override suspend fun deleteMedicineReminder(requestBody: GraphqlRequest<DeleteMedicineReminder>): Flow<DataState<Boolean?>> =
        withContext(Dispatchers.IO) {
            executeGraphQl {
                remoteDataSource.deleteMedicineReminder(requestBody)
            }
        }
}