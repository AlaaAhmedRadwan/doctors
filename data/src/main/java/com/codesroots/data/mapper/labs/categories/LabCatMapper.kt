package com.codesroots.data.mapper.labs.categories

import com.codesroots.core.mapping.Mapper
import com.codesroots.data.models.response.labs.Labcat


class LabCatMapper : Mapper<Labcat?, Labcat?> {
    override fun map(input: Labcat?): Labcat? = input?.run {
        Labcat(
            name = name,
            count = count, id = id
        )
    }
}
