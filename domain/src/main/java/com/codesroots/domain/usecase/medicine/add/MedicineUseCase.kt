package com.codesroots.domain.usecase.medicine.add

import com.codesroots.data.models.request.medicine.AddMedicineRequest
import com.codesroots.data.repo.medicine.MedicineRepository

class AddMedicineUseCase (private val repository: MedicineRepository) {
    suspend operator fun invoke(requestBody: AddMedicineRequest,patientID: String) = repository.addMedicine(requestBody,patientID)
}