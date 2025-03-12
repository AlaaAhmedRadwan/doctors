package com.codesroots.data.repo.vital


import GetVitalRequest
import com.codesroots.core.local.SharedPrefEncryptionUtil
import com.codesroots.core.network.DataState
import com.codesroots.core.network.executeRemoteAPI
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

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.withContext
import javax.inject.Inject

class VitalRepositoryImpl @Inject constructor(
    private val remoteDataSource: VitalDataSourceImpl,
    private val prefUtil: SharedPrefEncryptionUtil
) : IVitalRepository {


    override suspend fun getVital(requestBody:GraphqlRequest<GetVitalRequest>): Flow<DataState<VitalSignsData>> =
        withContext(Dispatchers.IO) {
            executeRemoteAPI {
                remoteDataSource.getVital(requestBody)
            }
        }

    override suspend fun getVitalsTables(patientID: String): Flow<DataState<VitalTablesResponse>>
        =
        withContext(Dispatchers.IO) {
            executeRemoteAPI {
                remoteDataSource.getVitalsTables(patientID)
            }
        }
    override suspend fun getChartsData(patientID: String,body: ChartRequest): Flow<DataState<ChartDataResponse>>
        =
        withContext(Dispatchers.IO) {
            executeRemoteAPI {
                remoteDataSource.getChartsData(patientID,body)
            }
        }

    override suspend fun addPressureRecord(requestBody:GraphqlRequest<AddPressureRecordRequest>): Flow<DataState<List<Pressure>>> =
        withContext(Dispatchers.IO) {
            executeRemoteAPI {
                remoteDataSource.addPressureRecord(requestBody)
            }
        }

    override suspend fun addBeatsRecord(requestBody: GraphqlRequest<AddBeatsRecordRequest>): Flow<DataState<List<Beat>>> =
        withContext(Dispatchers.IO) {
            executeRemoteAPI {
                remoteDataSource.addBeatsRecord(requestBody)
            }
    }

    override suspend fun addOxygenRecord(requestBody: GraphqlRequest<AddOxygenRecordRequest>): Flow<DataState<List<OxygenUI>>> =
        withContext(Dispatchers.IO) {
            executeRemoteAPI {
                remoteDataSource.addOxygenRecord(requestBody)
            }
        }

    override suspend fun addWeightRecord(requestBody: GraphqlRequest<AddWeightRecordRequest>): Flow<DataState<List<Weight>>>
    =     withContext(Dispatchers.IO) {
        executeRemoteAPI {
            remoteDataSource.addWeightRecord(requestBody)
        }
    }

    override suspend fun addFluidsRecord(requestBody: GraphqlRequest<AddFluidsRecordRequest>): Flow<DataState<List<Fluid>>> =
      withContext(Dispatchers.IO){
          executeRemoteAPI {
              remoteDataSource.addFluidsRecord(requestBody)
          }
      }

    override suspend fun addRandomBloodSugarRecord(requestBody: GraphqlRequest<AddRBSRecordRequest>): Flow<DataState<List<Rb>>> =
      withContext(Dispatchers.IO){
          executeRemoteAPI {
              remoteDataSource.addRandomBloodSugarRecord(requestBody)
          }
      }



}