package com.codesroots.data.repo.medicine

import GetVitalRequest
import com.codesroots.core.network.DataState
import com.codesroots.data.GraphqlQueryRequest
import com.codesroots.data.GraphqlRequest
import com.codesroots.data.mapper.medicine_details.CheckMedicineMapper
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
import com.codesroots.data.models.response.medications.MedicationsModel
import com.codesroots.data.models.response.medications.addmedicine.AddMedicineResponse
import com.codesroots.data.models.response.medications.check_medicine.CheckMedicineResponse
import com.codesroots.data.models.response.medications_time.MedicationsTimeModel
import com.codesroots.data.models.response.medications_time.Medicationtime
import com.codesroots.data.models.response.medicine_details.MedicineDetailsModel
import com.codesroots.data.models.response.medicine_list.MedicineListModel

import com.codesroots.data.models.response.reports.VitalSignsData
import com.codesroots.data.models.response.takemedicine.TakeMedicineResponse
import com.codesroots.data.models.ui.MedicineModel

interface MedicineDataSource {
    suspend fun getMedicine(requestBody: GraphqlQueryRequest): DataState<List<MedicineModel>>
    suspend fun checkMedicine(requestBody: GraphqlRequest<CheckMedicine>): DataState<CheckMedicineResponse>
    suspend fun takeMedicine(requestBody: TakeMedicineRequest  ,patientID: String): DataState<TakeMedicineResponse>


    suspend fun getMedicineList(requestBody: GetMedicineListRequest,patientID :String): DataState<MedicineListModel>
    suspend fun getMedicineDetailsList(requestBody: GetMedicineDetailsRequest, patientID :String): DataState<MedicineDetailsModel>
    suspend fun delayMedicineReminder(requestBody: DelayMedicineRequest): DataState<DelayReminderResponse>


    suspend fun getMedicineTimes(requestBody: GraphqlQueryRequest): DataState<List<Medicationtime>>
    suspend fun addMedicine(requestBody: AddMedicineRequest,patientID: String): DataState<AddMedicineResponse>
  suspend fun deleteMedicineReminder(requestBody:  GraphqlRequest<DeleteMedicineReminder>): DataState<Boolean?>

}