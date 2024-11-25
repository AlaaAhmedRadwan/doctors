package com.codesroots.data.repo.medicine

import GetVitalRequest
import com.codesroots.core.network.DataState
import com.codesroots.data.GraphqlQueryRequest
import com.codesroots.data.GraphqlRequest
import com.codesroots.data.models.request.medicine.AddMedicineRequest
import com.codesroots.data.models.request.medicine.DeleteMedicineReminder
import com.codesroots.data.models.request.medicine.GetMedicineRequest
import com.codesroots.data.models.response.medications.MedicationsModel
import com.codesroots.data.models.response.medications.addmedicine.AddMedicineResponse

import com.codesroots.data.models.response.reports.VitalSignsData
import com.codesroots.data.models.ui.MedicineModel

interface MedicineDataSource {
    suspend fun getMedicine(requestBody: GraphqlQueryRequest): DataState<List<MedicineModel>>
    suspend fun addMedicine(requestBody: AddMedicineRequest): DataState<AddMedicineResponse>
  suspend fun deleteMedicineReminder(requestBody:  GraphqlRequest<DeleteMedicineReminder>): DataState<Boolean?>

}