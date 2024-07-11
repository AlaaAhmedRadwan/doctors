package com.codesroots.data.mapper.images

import com.codesroots.core.mapping.Mapper
import com.codesroots.data.models.response.addpatient.Diagnosis
import com.codesroots.data.models.response.images.ImagesModel

class ImagesMapper: Mapper<ImagesModel, List<com.codesroots.data.models.ui.images.Xray>> {
        override fun map(input: ImagesModel): List<com.codesroots.data.models.ui.images.Xray> {
            kotlin.io.println("Mapping Data: ${input.data.xrays}")
            return input.data.xrays.map {
                XrayMapper().map(it)!!
            }
        }
    }
