package com.codesroots.domain.usecase.medicine

import com.codesroots.data.GraphqlQueryRequest
import com.codesroots.data.models.request.auth.forgotpassword.ForgotPasswordRequest
import com.codesroots.data.models.request.medicine.DelayMedicineRequest
import com.codesroots.data.models.request.medicine.GetMedicineDetailsRequest
import com.codesroots.data.models.request.medicine.GetMedicineListRequest
import com.codesroots.data.models.request.medicine.GetMedicineRequest
import com.codesroots.data.models.request.medicine.takemedicine.TakeMedicineRequest
import com.codesroots.data.repo.auth.IAuthRepository
import com.codesroots.data.repo.medicine.MedicineRepository

class MedicineListUseCase (private val repository: MedicineRepository,) {
    suspend operator fun invoke(requestBody: GetMedicineListRequest,patientID: String) = repository.getMedicineList(requestBody,patientID)
}

class MedicineDetailsUseCase (private val repository: MedicineRepository,) {
    suspend operator fun invoke(requestBody: GetMedicineDetailsRequest, patientID: String) = repository.getMedicineDetailsList(requestBody,patientID)
}

class DelayMedicineReminderUseCase (private val repository: MedicineRepository,) {
    suspend operator fun invoke(requestBody: DelayMedicineRequest) = repository.delayMedicineReminder(requestBody)
}
class TakeMedicineUseCase (private val repository: MedicineRepository,) {
    suspend operator fun invoke(requestBody: TakeMedicineRequest, patientID: String) = repository.takeMedicine(requestBody,patientID)
}