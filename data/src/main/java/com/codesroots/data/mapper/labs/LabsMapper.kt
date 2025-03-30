package com.codesroots.data.mapper.labs

import com.codesroots.core.mapping.Mapper
import com.codesroots.data.mapper.labs.categories.LabCatMapper
import com.codesroots.data.models.response.labs.getlabs.Data
import com.codesroots.data.models.response.labs.getlabs.LabsResponse

class LabsMapper: Mapper<LabsResponse, List<Data>> {
        override fun map(input: LabsResponse): List<Data> {
            kotlin.io.println("Mapping Data: ${input.data}")
            return input.data.map {
                LabsItemMapper().map(it)!!
            }
        }
    }
