package com.codesroots.doctors.ui.reportsfragment

import GetVitalRequest
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.codesroots.data.models.request.chart.ChartRequest
import com.codesroots.data.models.request.vital.addbeats.AddBeatsRecordRequest
import com.codesroots.data.models.request.vital.addbloodsugar.AddRBSRecordRequest
import com.codesroots.data.models.request.vital.addfluids.AddFluidsRecordRequest
import com.codesroots.data.models.request.vital.addoxygen.AddOxygenRecordRequest
import com.codesroots.data.models.request.vital.addpressurerecord.AddPressureRecordRequest
import com.codesroots.data.models.request.vital.weight.AddWeightRecordRequest

import com.codesroots.doctors.ui.reportsfragment.uistate.ReportsMessageState
import com.codesroots.doctors.ui.reportsfragment.uistate.ReportsUiState
import com.codesroots.domain.usecase.vital.ChartDataUseCase
import com.codesroots.domain.usecase.vital.VitalUseCase
import com.codesroots.domain.usecase.vital.VitalsTablesUseCase
import com.codesroots.domain.usecase.vital.beats.AddBeatsUseCase
import com.codesroots.domain.usecase.vital.fluid.AddFluidsRecordUseCase
import com.codesroots.domain.usecase.vital.oxyen.AddOxygenUseCase
import com.codesroots.domain.usecase.vital.pressures.AddPressureUseCase
import com.codesroots.domain.usecase.vital.rbs.AddRandomBloodSugarUseCase
import com.codesroots.domain.usecase.vital.weight.AddWeightUseCase
import com.google.gson.annotations.SerializedName

import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Job
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ReportsViewModel @Inject constructor(
    val vitalUseCase: VitalUseCase,
    val vitalTablesUseCase: VitalsTablesUseCase,
    val chartDataUseCase: ChartDataUseCase,
    val addPressureUseCase: AddPressureUseCase,
    val addBeatsUseCase: AddBeatsUseCase,
    val addOxygenUseCase: AddOxygenUseCase,
    val addWeightUseCase: AddWeightUseCase,
    val addFluidsRecordUseCase: AddFluidsRecordUseCase,
    val addRandomBloodSugarUseCase: AddRandomBloodSugarUseCase
) : ViewModel() {

    private var viewModelJob: Job? = null

    val intentChannel = Channel<ReportsIntent>(Channel.UNLIMITED)

    private val _uiState = MutableStateFlow(ReportsUiState())
    val uiState: SharedFlow<ReportsUiState> = _uiState.asSharedFlow()

    init {
        processIntent()
    }

    private fun processIntent() {
        viewModelScope.launch {
            intentChannel.consumeAsFlow().collect {
                when (it) {
                    is ReportsIntent.UserMessageShown -> userMessageShown()
                    is ReportsIntent.Vital -> vital(it.dateFrom, it.dateTo)
                    is ReportsIntent.AddPressure -> addPressureRecord(it.sys,it.mean,it.dys,it.patientId)
                    is ReportsIntent.AddBeats -> addBeatsRecord(it.average,it.value,it.patientId)
                    is ReportsIntent.AddFluids -> addFluidsRecord(it.inValue,it.outValue,it.balance,it.patientId)
                    is ReportsIntent.AddOxygen -> addOxygenRecord(it.value,it.patientId)
                    is ReportsIntent.AddRbs -> addRandomBloodSugar(it.average,it.value,it.patientId)
                    is ReportsIntent.AddWeight -> addWeightRecord(it.value,it.patientId)
                    is ReportsIntent.VitalTables -> vitalTables(it.patientId)
                    is ReportsIntent.GetChartData -> chartData(it.patientId,it.startDate,it.endDate)
                }
            }
        }
    }




    fun vital(dateFrom: String, dateTo: String) {
        viewModelJob?.cancel() // Cancel any previous job before starting a new one
        viewModelJob = viewModelScope.launch {
            try {
                val requestBody = GetVitalRequest(dateFrom, dateTo).buildRequestBody()
                vitalUseCase(requestBody).collect { response ->
                    _uiState.update { currentUiState ->
                        currentUiState.copy(
                            isLoadingFullScreen = response.loading,
                            userMessage = ReportsMessageState(response.errorEntity),
                            data = response.data,
                            message = response.message
                        )
                    }
                }
            } catch (e: Exception) {
                // Handle exceptions and update UI state accordingly
                _uiState.update { currentUiState ->
                    currentUiState.copy(

                    )
                }
            }
        }
    }
    fun vitalTables(patientId: String) {
        viewModelJob?.cancel() // Cancel any previous job before starting a new one
        viewModelJob = viewModelScope.launch {
            try {
                vitalTablesUseCase(patientId).collect { response ->
                    _uiState.update { currentUiState ->
                        currentUiState.copy(
                            isLoadingFullScreen = response.loading,
                            userMessage = ReportsMessageState(response.errorEntity),
                            vitalTablesData = response.data,
                            message = response.message
                        )
                    }
                }
            } catch (e: Exception) {
                // Handle exceptions and update UI state accordingly
                _uiState.update { currentUiState ->
                    currentUiState.copy(

                    )
                }
            }
        }
    }
    private fun chartData(patientId: String, startDate:String, endDate:String) {
        viewModelJob?.cancel() // Cancel any previous job before starting a new one
        viewModelJob = viewModelScope.launch {
            try {
                chartDataUseCase(patientId, ChartRequest(startDate,endDate)).collect { response ->
                    _uiState.update { currentUiState ->
                        currentUiState.copy(
                            isLoadingFullScreen = response.loading,
                            userMessage = ReportsMessageState(response.errorEntity),
                            chartData = response.data,
                            message = response.message
                        )
                    }
                }
            } catch (e: Exception) {
                // Handle exceptions and update UI state accordingly
                _uiState.update { currentUiState ->
                    currentUiState.copy(

                    )
                }
            }
        }
    }


  private  fun addPressureRecord(sys:String,mean:String,dys:String,patientId:String) {
        viewModelJob?.cancel() // Cancel any previous job before starting a new one
        viewModelJob = viewModelScope.launch {
            try {
                val requestBody = AddPressureRecordRequest(sys, mean,dys,patientId).buildRequestBody()
                addPressureUseCase(requestBody).collect { response ->
                    _uiState.update { currentUiState ->
                        currentUiState.copy(
                            isLoadingFullScreen = response.loading,
                            userMessage = ReportsMessageState(response.errorEntity),
                            addPressureData = response.data,
                            message = response.message
                        )
                    }
                }
            } catch (e: Exception) {
                // Handle exceptions and update UI state accordingly
                _uiState.update { currentUiState ->
                    currentUiState.copy(

                    )
                }
            }
        }
    }

    //  average
    //        value
    //        patientId
  private  fun addBeatsRecord(average:String,value:String,patientId:String) {
        viewModelJob?.cancel() // Cancel any previous job before starting a new one
        viewModelJob = viewModelScope.launch {
            try {
                val requestBody = AddBeatsRecordRequest(average, value,patientId).buildRequestBody()
                addBeatsUseCase(requestBody).collect { response ->
                    _uiState.update { currentUiState ->
                        currentUiState.copy(
                            isLoadingFullScreen = response.loading,
                            userMessage = ReportsMessageState(response.errorEntity),
                            addBeatsData = response.data,
                            message = response.message
                        )
                    }
                }
            } catch (e: Exception) {
                // Handle exceptions and update UI state accordingly
                _uiState.update { currentUiState ->
                    currentUiState.copy(

                    )
                }
            }
        }
    }
  private  fun addOxygenRecord(value:String,patientId:String) {
        viewModelJob?.cancel() // Cancel any previous job before starting a new one
        viewModelJob = viewModelScope.launch {
            try {
                val requestBody = AddOxygenRecordRequest(value,patientId).buildRequestBody()
                addOxygenUseCase(requestBody).collect { response ->
                    _uiState.update { currentUiState ->
                        currentUiState.copy(
                            isLoadingFullScreen = response.loading,
                            userMessage = ReportsMessageState(response.errorEntity),
                            addOxygenData = response.data,
                            message = response.message
                        )
                    }
                }
            } catch (e: Exception) {
                // Handle exceptions and update UI state accordingly
                _uiState.update { currentUiState ->
                    currentUiState.copy(

                    )
                }
            }
        }
    }
  private  fun addWeightRecord(value:String,patientId:String) {
        viewModelJob?.cancel() // Cancel any previous job before starting a new one
        viewModelJob = viewModelScope.launch {
            try {
                val requestBody = AddWeightRecordRequest(value,patientId).buildRequestBody()
                addWeightUseCase(requestBody).collect { response ->
                    _uiState.update { currentUiState ->
                        currentUiState.copy(
                            isLoadingFullScreen = response.loading,
                            userMessage = ReportsMessageState(response.errorEntity),
                            addWeightData = response.data,
                            message = response.message
                        )
                    }
                }
            } catch (e: Exception) {
                // Handle exceptions and update UI state accordingly
                _uiState.update { currentUiState ->
                    currentUiState.copy(

                    )
                }
            }
        }
    }
    private  fun addRandomBloodSugar(average:String,value:String,patientId:String) {
        viewModelJob?.cancel() // Cancel any previous job before starting a new one
        viewModelJob = viewModelScope.launch {
            try {
                val requestBody = AddRBSRecordRequest( value,average,patientId).buildRequestBody()
                addRandomBloodSugarUseCase(requestBody).collect { response ->
                    _uiState.update { currentUiState ->
                        currentUiState.copy(
                            isLoadingFullScreen = response.loading,
                            userMessage = ReportsMessageState(response.errorEntity),
                            addRBSData = response.data,
                            message = response.message
                        )
                    }
                }
            } catch (e: Exception) {
                // Handle exceptions and update UI state accordingly
                _uiState.update { currentUiState ->
                    currentUiState.copy(

                    )
                }
            }
        }
    }

  private  fun addFluidsRecord(inValue:String,out:String,balance:String,patientId:String) {
        viewModelJob?.cancel() // Cancel any previous job before starting a new one
        viewModelJob = viewModelScope.launch {
            try {
                val requestBody = AddFluidsRecordRequest(inValue,out,balance,patientId).buildRequestBody()
                addFluidsRecordUseCase(requestBody).collect { response ->
                    _uiState.update { currentUiState ->
                        currentUiState.copy(
                            isLoadingFullScreen = response.loading,
                            userMessage = ReportsMessageState(response.errorEntity),
                            addFluidsData = response.data,
                            message = response.message
                        )
                    }
                }
            } catch (e: Exception) {
                // Handle exceptions and update UI state accordingly
                _uiState.update { currentUiState ->
                    currentUiState.copy(

                    )
                }
            }
        }
    }



    private fun userMessageShown() {
        _uiState.update { currentUiState ->
            currentUiState.copy(userMessage = null)
        }
    }

    override fun onCleared() {
        super.onCleared()
        viewModelJob?.cancel()
    }
}
