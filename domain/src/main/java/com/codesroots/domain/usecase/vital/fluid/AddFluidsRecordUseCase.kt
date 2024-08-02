package com.codesroots.domain.usecase.vital.fluid

import com.codesroots.data.GraphqlRequest
import com.codesroots.data.models.request.vital.addbloodsugar.AddRBSRecordRequest
import com.codesroots.data.models.request.vital.addfluids.AddFluidsRecordRequest
import com.codesroots.data.models.request.vital.weight.AddWeightRecordRequest
import com.codesroots.data.repo.vital.IVitalRepository
class AddFluidsRecordUseCase(private val repository: IVitalRepository) {
    suspend operator fun invoke(requestBody: GraphqlRequest<AddFluidsRecordRequest>) = repository.addFluidsRecord(requestBody)
}
