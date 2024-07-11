package com.codesroots.data.mapper.medicine

import com.codesroots.core.mapping.Mapper
import com.codesroots.data.models.response.addpatient.Diagnosis
import com.codesroots.data.models.response.medications.Medication
import com.codesroots.data.models.ui.MedicineModel


class MedicineMethodMapper : Mapper<Medication?, MedicineModel?> {
    override fun map(input: Medication?): MedicineModel? = input?.run {
        MedicineModel(
            alarm = alarm,
            name = name,
            duration = duration,
            id = id,
            lastalarmdate = lastalarmdate,
            took = took,

        )
    }
}