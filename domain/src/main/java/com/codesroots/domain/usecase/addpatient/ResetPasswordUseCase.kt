package com.codesroots.domain.usecase.addpatient

import com.codesroots.data.GraphqlQueryRequest
import com.codesroots.data.GraphqlRequest
import com.codesroots.data.models.request.addpatient.AddPatientRequest
import com.codesroots.data.models.request.addpatient.GetPatientDataRequest
import com.codesroots.data.models.request.diagnosis.GetDiagnosisRequest
import com.codesroots.data.repo.auth.IAuthRepository

class  AddPatientUseCase(private val repository: IAuthRepository) {
    suspend operator fun invoke(requestBody: GraphqlRequest<AddPatientRequest>) = repository.addPatient(requestBody)
}

class  GetDiagnosisUseCase(private val repository: IAuthRepository) {
    suspend operator fun invoke(requestBody: GraphqlQueryRequest) = repository.getDiagnosis(requestBody)
}

class  GetPatientUseCase(private val repository: IAuthRepository) {
    suspend operator fun invoke(requestBody: GraphqlRequest<GetPatientDataRequest>) = repository.getPatientData(requestBody)
}