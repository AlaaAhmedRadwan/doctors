package com.codesroots.data.mapper.medicine

import com.codesroots.core.mapping.Mapper
import com.codesroots.data.models.response.addpatient.Diagnosis
import com.codesroots.data.models.response.medications.MedicationsModel
import com.codesroots.imakeapp.core.models.ResponseGraph


class DeleteMedicineReminderMapper : Mapper<ResponseGraph<MedicationsModel>, Boolean?> {
    override fun map(input: ResponseGraph<MedicationsModel>): Boolean? = input.data?.let {
        true
    }
}