package com.codesroots.domain.usecase.vital

import GetVitalRequest
import com.codesroots.data.GraphqlRequest
import com.codesroots.data.models.request.chart.ChartRequest

import com.codesroots.data.repo.vital.IVitalRepository


class VitalUseCase(private val repository: IVitalRepository) {
    suspend operator fun invoke(requestBody: GraphqlRequest<GetVitalRequest>) = repository.getVital(requestBody)
}

class VitalsTablesUseCase(private val repository: IVitalRepository) {
    suspend operator fun invoke(patientID: String) = repository.getVitalsTables(patientID)
}

class ChartDataUseCase(private val repository: IVitalRepository) {
    suspend operator fun invoke(patientID: String,body: ChartRequest) = repository.getChartsData(patientID, body)
}