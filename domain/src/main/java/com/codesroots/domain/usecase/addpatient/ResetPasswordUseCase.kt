package com.codesroots.domain.usecase.addpatient

import com.codesroots.data.GraphqlRequest
import com.codesroots.data.models.request.addpatient.AddPatientRequest
import com.codesroots.data.repo.auth.IAuthRepository

class  AddPatientUseCase(private val repository: IAuthRepository) {
    suspend operator fun invoke(requestBody: GraphqlRequest<AddPatientRequest>) = repository.addPatient(requestBody)
}