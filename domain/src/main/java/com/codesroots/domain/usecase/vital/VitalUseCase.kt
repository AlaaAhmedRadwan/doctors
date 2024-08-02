package com.codesroots.domain.usecase.vital

import GetVitalRequest
import com.codesroots.data.GraphqlRequest

import com.codesroots.data.repo.vital.IVitalRepository


class VitalUseCase(private val repository: IVitalRepository) {
    suspend operator fun invoke(requestBody: GraphqlRequest<GetVitalRequest>) = repository.getVital(requestBody)
}

class VitalsTablesUseCase(private val repository: IVitalRepository) {
    suspend operator fun invoke(patientID: String) = repository.getVitalsTables(patientID)
}