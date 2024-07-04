package com.codesroots.domain.usecase.medicine

import com.codesroots.data.GraphqlRequest
import com.codesroots.data.models.request.medicine.DeleteMedicineReminder

import com.codesroots.data.repo.medicine.MedicineRepository



class DeleteMedicineReminderUseCase(private val repository: MedicineRepository) {
    suspend operator fun invoke(requestBody: GraphqlRequest<DeleteMedicineReminder>) = repository.deleteMedicineReminder(requestBody)
}