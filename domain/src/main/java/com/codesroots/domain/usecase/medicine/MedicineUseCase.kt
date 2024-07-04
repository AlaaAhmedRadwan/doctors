package com.codesroots.domain.usecase.medicine

import com.codesroots.data.GraphqlQueryRequest
import com.codesroots.data.models.request.auth.forgotpassword.ForgotPasswordRequest
import com.codesroots.data.models.request.medicine.GetMedicineRequest
import com.codesroots.data.repo.auth.IAuthRepository
import com.codesroots.data.repo.medicine.MedicineRepository

class MedicineUseCase (private val repository: MedicineRepository) {
    suspend operator fun invoke(requestBody: GraphqlQueryRequest) = repository.getMedicine(requestBody)
}