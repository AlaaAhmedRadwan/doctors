package com.codesroots.data.mapper.images

import com.codesroots.core.mapping.Mapper
import com.codesroots.data.models.response.images.ImagesModel
import com.codesroots.data.models.response.images.Xray
import com.codesroots.data.models.response.medications.Medication
import com.codesroots.data.models.response.medications.MedicationsModel
import com.codesroots.data.models.response.medications.Medicine
import com.codesroots.data.models.response.reports.VitalSignsData
import com.codesroots.data.models.ui.MedicineModel

class ImagesMapper: Mapper<ImagesModel, List<com.codesroots.data.models.ui.images.Xray>> {
        override fun map(input: ImagesModel): List<com.codesroots.data.models.ui.images.Xray>  {
            kotlin.io.println("Mapping Data: ${input.data.xrays}")
            return input.data.xrays!!.map {
                XrayMapper().map(it)!!
            }
        }
    }
