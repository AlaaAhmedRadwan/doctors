package com.codesroots.data.repo.vital

import GetVitalRequest
import com.codesroots.core.network.DataState
import com.codesroots.data.GraphqlRequest
import com.codesroots.data.mapper.chartdata.ChartDataMapper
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

interface IVitalDataSource {

    suspend fun getVitalsTables(patientID :String): DataState<VitalTablesResponse>
    suspend fun getChartsData(patientID :String,body: ChartRequest): DataState<ChartDataResponse>
    suspend fun getVital(requestBody: GraphqlRequest<GetVitalRequest>): DataState<VitalSignsData>
    suspend fun addPressureRecord(requestBody: GraphqlRequest<AddPressureRecordRequest>): DataState<List<Pressure>>
    suspend fun addBeatsRecord(requestBody: GraphqlRequest<AddBeatsRecordRequest>): DataState<List<Beat>>
    suspend fun addOxygenRecord(requestBody: GraphqlRequest<AddOxygenRecordRequest>): DataState<List<OxygenUI>>
    suspend fun addWeightRecord(requestBody: GraphqlRequest<AddWeightRecordRequest>): DataState<List<Weight>>
    suspend fun addFluidsRecord(requestBody: GraphqlRequest<AddFluidsRecordRequest>): DataState<List<Fluid>>

    suspend fun addRandomBloodSugarRecord(requestBody: GraphqlRequest<AddRBSRecordRequest>): DataState<List<Rb>>



}