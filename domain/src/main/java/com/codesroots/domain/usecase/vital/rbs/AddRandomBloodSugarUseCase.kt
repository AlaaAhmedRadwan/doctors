package com.codesroots.domain.usecase.vital.rbs

import com.codesroots.data.GraphqlRequest
import com.codesroots.data.models.request.vital.addbloodsugar.AddRBSRecordRequest
import com.codesroots.data.models.request.vital.addfluids.AddFluidsRecordRequest
import com.codesroots.data.models.request.vital.weight.AddWeightRecordRequest
import com.codesroots.data.repo.vital.IVitalRepository
class AddRandomBloodSugarUseCase(private val repository: IVitalRepository) {
    suspend operator fun invoke(requestBody: GraphqlRequest<AddRBSRecordRequest>) = repository.addRandomBloodSugarRecord(requestBody)
}