package com.codesroots.data.mapper.images

import com.codesroots.core.mapping.Mapper
import com.codesroots.data.models.response.images.xray.Data
import com.codesroots.data.models.response.images.xray.XrayModel

class ImagesMapper: Mapper<XrayModel, List<Data>> {
        override fun map(input: XrayModel): List<Data> {
            kotlin.io.println("Mapping Data: ${input.data}")
            return input.data.map {
                XrayMapper().map(it)!!
            }
        }
    }
