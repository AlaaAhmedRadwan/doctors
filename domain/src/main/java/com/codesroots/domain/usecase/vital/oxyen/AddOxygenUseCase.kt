package com.codesroots.domain.usecase.vital.oxyen

import com.codesroots.data.GraphqlRequest
import com.codesroots.data.models.request.vital.addoxygen.AddOxygenRecordRequest
import com.codesroots.data.models.request.vital.weight.AddWeightRecordRequest
import com.codesroots.data.repo.vital.IVitalRepository

class AddOxygenUseCase(private val repository: IVitalRepository) {
    suspend operator fun invoke(requestBody: GraphqlRequest<AddOxygenRecordRequest>) = repository.addOxygenRecord(requestBody)
}

