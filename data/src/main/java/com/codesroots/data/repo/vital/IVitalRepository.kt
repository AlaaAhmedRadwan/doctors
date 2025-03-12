package com.codesroots.data.repo.vital

import GetVitalRequest
import com.codesroots.core.network.DataState
import com.codesroots.data.GraphqlRequest
import com.codesroots.data.models.request.chart.ChartRequest
import com.codesroots.data.models.request.vital.addbeats.AddBeatsRecordRequest
import com.codesroots.data.models.request.vital.addbloodsugar.AddRBSRecordRequest
import com.codesroots.data.models.request.vital.addfluids.AddFluidsRecordRequest
import com.codesroots.data.models.request.vital.addoxygen.AddOxygenRecordRequest
import com.codesroots.data.models.request.vital.addpressurerecord.AddPressureRecordRequest
import com.codesroots.data.models.request.vital.weight.AddWeightRecordRequest
import com.codesroots.data.models.response.chartdata.ChartDataResponse

import com.codesroots.data.models.response.reports.VitalSignsData
import com.codesroots.data.models.response.vitalsign.addweight.Weight
import com.codesroots.data.models.response.vitalsign.alltabels.VitalTablesResponse
import com.codesroots.data.models.response.vitalsign.fluids.Fluid
import com.codesroots.data.models.response.vitalsign.rbs.Rb
import com.codesroots.data.models.ui.vitalsigns.addbeats.Beat
import com.codesroots.data.models.ui.vitalsigns.addoxygen.OxygenUI
import com.codesroots.data.models.ui.vitalsigns.addpressure.Pressure

import kotlinx.coroutines.flow.Flow

interface IVitalRepository {

    suspend fun getVital(requestBody: GraphqlRequest<GetVitalRequest>): Flow<DataState<VitalSignsData>>
    suspend fun getVitalsTables(patientID :String): Flow<DataState<VitalTablesResponse>>
    suspend fun getChartsData(patientID :String,body: ChartRequest):  Flow<DataState<ChartDataResponse>>

    suspend fun addPressureRecord(requestBody: GraphqlRequest<AddPressureRecordRequest>): Flow<DataState<List<Pressure>>>
 suspend fun addBeatsRecord(requestBody: GraphqlRequest<AddBeatsRecordRequest>): Flow<DataState<List<Beat>>>
 suspend fun addOxygenRecord(requestBody: GraphqlRequest<AddOxygenRecordRequest>): Flow<DataState<List<OxygenUI>>>
 suspend fun addWeightRecord(requestBody: GraphqlRequest<AddWeightRecordRequest>): Flow<DataState<List<Weight>>>
 suspend fun addFluidsRecord(requestBody: GraphqlRequest<AddFluidsRecordRequest>): Flow<DataState<List<Fluid>>>
 suspend fun addRandomBloodSugarRecord(requestBody: GraphqlRequest<AddRBSRecordRequest>): Flow<DataState<List<Rb>>>

}