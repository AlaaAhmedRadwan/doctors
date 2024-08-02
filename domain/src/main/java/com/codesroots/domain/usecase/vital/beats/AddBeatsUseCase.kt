package com.codesroots.domain.usecase.vital.beats

import com.codesroots.data.GraphqlRequest
import com.codesroots.data.models.request.vital.addbeats.AddBeatsRecordRequest
import com.codesroots.data.models.request.vital.addoxygen.AddOxygenRecordRequest
import com.codesroots.data.repo.vital.IVitalRepository

class AddBeatsUseCase(private val repository: IVitalRepository) {
    suspend operator fun invoke(requestBody: GraphqlRequest<AddBeatsRecordRequest>) = repository.addBeatsRecord(requestBody)
}

