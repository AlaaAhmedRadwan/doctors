package com.codesroots.data.mapper.medicine.medicine_time

import com.codesroots.core.mapping.Mapper
import com.codesroots.data.models.response.medications.MedicationsModel
import com.codesroots.data.models.response.medications_time.MedicationsTimeModel
import com.codesroots.data.models.response.medications_time.Medicationtime

class MedicineTimesMapper : Mapper<MedicationsTimeModel, List<Medicationtime>> {
    override fun map(input: MedicationsTimeModel): List<Medicationtime> {
        return input.data.medicationTimes.map {
            MedicineTimesItemMapper(
            ).map(it)
        }
    }
}
