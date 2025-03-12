package com.codesroots.data.repo.vital


import GetVitalRequest
import android.content.Context
import com.codesroots.core.error.ErrorHandlerImpl
import com.codesroots.core.network.BaseDataSource
import com.codesroots.core.network.DataState
import com.codesroots.data.GraphqlRequest
import com.codesroots.data.mapper.chartdata.ChartDataMapper
import com.codesroots.data.mapper.vital.VitalSignMapper
import com.codesroots.data.mapper.vital.addbeatsrecord.BeatsMapper
import com.codesroots.data.mapper.vital.addoxygen.OxygenMapper
import com.codesroots.data.mapper.vital.addpressurerecord.PressureMapper
import com.codesroots.data.mapper.vital.fluids.FluidMapper
import com.codesroots.data.mapper.vital.rbs.BloodSugarMapper
import com.codesroots.data.mapper.vital.vitaltables.VitalTablesMapper

import com.codesroots.data.mapper.vital.weight.WeightMapper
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
import com.codesroots.data.remote.ApiService
import dagger.hilt.android.qualifiers.ApplicationContext
import javax.inject.Inject

class VitalDataSourceImpl @Inject constructor(
    private val apiService: ApiService,
    @ApplicationContext context: Context,
    errorHandler: ErrorHandlerImpl
) : BaseDataSource(context, errorHandler), IVitalDataSource {


    override suspend fun getVitalsTables(patientID: String): DataState<VitalTablesResponse> =
    getResultRemote(VitalTablesMapper()) { apiService.getVitalTables(patientId = patientID) }

    override suspend fun getChartsData(patientID: String,body: ChartRequest): DataState<ChartDataResponse> =
    getResultRemote(ChartDataMapper()) { apiService.getChartsData(patientId = patientID,body) }

    override suspend fun getVital(requestBody: GraphqlRequest<GetVitalRequest>): DataState<VitalSignsData> =
        getResultRemote(VitalSignMapper()) { apiService.getVitals(body = requestBody) }

    override suspend fun addPressureRecord(requestBody: GraphqlRequest<AddPressureRecordRequest>): DataState<List<Pressure>> =
            getResultRemote(PressureMapper()){apiService.addPressureRecord(body = requestBody)}

    override suspend fun addBeatsRecord(requestBody: GraphqlRequest<AddBeatsRecordRequest>): DataState<List<Beat>> =
        getResultRemote(BeatsMapper()){apiService.addBeatsRecord(body = requestBody)}

    override suspend fun addOxygenRecord(requestBody: GraphqlRequest<AddOxygenRecordRequest>): DataState<List<OxygenUI>> =
        getResultRemote(OxygenMapper()){apiService.addOxygenRecord(body = requestBody)}

    override suspend fun addWeightRecord(requestBody: GraphqlRequest<AddWeightRecordRequest>): DataState<List<Weight>> =
        getResultRemote(WeightMapper()){apiService.addWeightRecord(body = requestBody)}

    override suspend fun addFluidsRecord(requestBody: GraphqlRequest<AddFluidsRecordRequest>): DataState<List<Fluid>> =
        getResultRemote(FluidMapper()){apiService.addFluidsRecord(body = requestBody)}

    override suspend fun addRandomBloodSugarRecord(requestBody: GraphqlRequest<AddRBSRecordRequest>): DataState<List<Rb>> =

        getResultRemote(BloodSugarMapper()){apiService.addRBSRecord(body = requestBody)}


}