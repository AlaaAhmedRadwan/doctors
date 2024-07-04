package com.codesroots.data.repo.medicine


import android.content.Context
import com.codesroots.core.error.ErrorHandlerImpl
import com.codesroots.core.network.BaseDataSource
import com.codesroots.core.network.DataState
import com.codesroots.data.GraphqlQueryRequest
import com.codesroots.data.GraphqlRequest
import com.codesroots.data.mapper.medicine.DeleteMedicineReminderMapper
import com.codesroots.data.mapper.medicine.MedicineMapper
import com.codesroots.data.models.request.medicine.DeleteMedicineReminder
import com.codesroots.data.models.request.medicine.GetMedicineRequest
import com.codesroots.data.models.response.medications.MedicationsModel
import com.codesroots.data.models.ui.MedicineModel

import com.codesroots.data.remote.ApiService
import dagger.hilt.android.qualifiers.ApplicationContext
import javax.inject.Inject

class MedicineDataSourceImpl @Inject constructor(
    private val apiService: ApiService,
    @ApplicationContext context: Context,
    errorHandler: ErrorHandlerImpl
) : BaseDataSource(context, errorHandler), MedicineDataSource {

    override suspend fun getMedicine(requestBody: GraphqlQueryRequest): DataState<List<MedicineModel>> =
        getResultRemote(MedicineMapper()) { apiService.getMedicine(body = requestBody) }

    override suspend fun deleteMedicineReminder(requestBody:GraphqlRequest<DeleteMedicineReminder>): DataState<Boolean?> =
        getResultRemote(
            DeleteMedicineReminderMapper()
        ) {
            apiService.deleteMedicineReminder(body = requestBody)
        }


}