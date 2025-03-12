package com.codesroots.doctors.ui.reportsfragment.uistate

import com.codesroots.data.models.response.chartdata.ChartDataResponse
import com.codesroots.data.models.response.reports.VitalSignsData
import com.codesroots.data.models.response.vitalsign.addweight.Weight
import com.codesroots.data.models.response.vitalsign.alltabels.VitalTablesResponse
import com.codesroots.data.models.response.vitalsign.fluids.Fluid
import com.codesroots.data.models.response.vitalsign.rbs.Rb
import com.codesroots.data.models.ui.vitalsigns.addbeats.Beat
import com.codesroots.data.models.ui.vitalsigns.addoxygen.OxygenUI
import com.codesroots.data.models.ui.vitalsigns.addpressure.Pressure


data class ReportsUiState(
    val isLoading: Boolean = false,
    val status: Int = 0,
    val message: String ?=null,
    val isLoadingFullScreen: Boolean = false,
    val userMessage: ReportsMessageState? = null,
    val data: VitalSignsData? = null,
    val vitalTablesData: VitalTablesResponse? = null,
    val chartData: ChartDataResponse? = null,
    val addPressureData: List<Pressure>? = null,
    val addOxygenData: List<OxygenUI>? = null,
    val addWeightData: List<Weight>? = null,
    val addRBSData: List<Rb>? = null,
    val addFluidsData: List<Fluid>? = null,
    val addBeatsData: List<Beat>? = null
)