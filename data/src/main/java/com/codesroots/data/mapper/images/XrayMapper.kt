package com.codesroots.data.mapper.images

import com.codesroots.core.mapping.Mapper
import com.codesroots.data.models.response.addpatient.Diagnosis
import com.codesroots.data.models.response.images.Xray
import com.codesroots.data.models.response.medications.Medication
import com.codesroots.data.models.ui.MedicineModel


class XrayMapper : Mapper<Xray?, com.codesroots.data.models.ui.images.Xray?> {


    override fun map(input: Xray?): com.codesroots.data.models.ui.images.Xray? = input?.run {
        com.codesroots.data.models.ui.images.Xray(
            date = date,
            name = name,
            photo = photo,
            id = id)
    }
}