package com.codesroots.data.mapper.medicine.medicine_time

import com.codesroots.core.mapping.Mapper
import com.codesroots.data.models.response.medications_time.Medicationtime

class MedicineTimesItemMapper: Mapper<Medicationtime, Medicationtime> {
        override fun map(input: Medicationtime): Medicationtime {
            return input.run {Medicationtime(
                name = name,
                id = id
            )
            }
        }
    }
