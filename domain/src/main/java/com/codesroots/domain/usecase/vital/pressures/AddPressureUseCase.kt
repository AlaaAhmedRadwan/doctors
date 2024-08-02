package com.codesroots.domain.usecase.vital.pressures

import com.codesroots.data.GraphqlRequest
import com.codesroots.data.models.request.vital.addbeats.AddBeatsRecordRequest
import com.codesroots.data.models.request.vital.addpressurerecord.AddPressureRecordRequest
import com.codesroots.data.repo.vital.IVitalRepository


class AddPressureUseCase(private val repository: IVitalRepository) {
    suspend operator fun invoke(requestBody: GraphqlRequest<AddPressureRecordRequest>) = repository.addPressureRecord(requestBody)
}