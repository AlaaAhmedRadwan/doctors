package com.codesroots.domain.usecase.medicine.time

import com.codesroots.data.GraphqlQueryRequest
import com.codesroots.data.GraphqlRequest
import com.codesroots.data.models.request.medicine.CheckMedicine
import com.codesroots.data.repo.medicine.MedicineRepository

class MedicineTimeUseCase (private val repository: MedicineRepository) {
    suspend operator fun invoke(requestBody: GraphqlQueryRequest) = repository.getMedicineTimes(requestBody)
}

class CheckUseCase (private val repository: MedicineRepository) {
    suspend operator fun invoke(requestBody: GraphqlRequest<CheckMedicine>) = repository.checkMedicine(requestBody)
}