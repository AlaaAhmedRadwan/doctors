package com.codesroots.data.mapper.medicine

import com.codesroots.core.mapping.Mapper
import com.codesroots.data.models.response.medications.Medication
import com.codesroots.data.models.response.medications.MedicationsModel
import com.codesroots.data.models.response.medications.Medicine
import com.codesroots.data.models.response.reports.VitalSignsData
import com.codesroots.data.models.ui.MedicineModel

class MedicineMapper: Mapper<MedicationsModel, List<MedicineModel>> {
        override fun map(input: MedicationsModel): List<MedicineModel>  {
            kotlin.io.println("Mapping Data: ${input.data?.medications}")
            return input.data?.medications!!.map {
                MedicineMethodMapper().map(it)!!
            }
        }
    }
