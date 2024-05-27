package com.codesroots.domain.usecase.vital

import com.codesroots.data.GraphqlQueryRequest

import com.codesroots.data.repo.vital.IVitalRepository


class VitalUseCase(private val repository: IVitalRepository) {
    suspend operator fun invoke(requestBody: GraphqlQueryRequest) = repository.getVital(requestBody)
}