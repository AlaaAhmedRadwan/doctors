package com.codesroots.domain.usecase.vital.weight

import com.codesroots.data.GraphqlRequest
import com.codesroots.data.models.request.vital.addfluids.AddFluidsRecordRequest
import com.codesroots.data.models.request.vital.weight.AddWeightRecordRequest
import com.codesroots.data.repo.vital.IVitalRepository

class AddWeightUseCase(private val repository: IVitalRepository) {
    suspend operator fun invoke(requestBody: GraphqlRequest<AddWeightRecordRequest>) = repository.addWeightRecord(requestBody)
}
