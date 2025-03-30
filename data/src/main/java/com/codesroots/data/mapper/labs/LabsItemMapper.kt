package com.codesroots.data.mapper.labs

import com.codesroots.core.mapping.Mapper
import com.codesroots.data.models.response.labs.getlabs.Data


class LabsItemMapper : Mapper<Data?, Data?> {
    override fun map(input: Data?): Data? = input?.run {
        Data(
            date = date,
            name = name,
            file = file, // Use file instead of photo
            _id = _id,
            labcat = labcat, // Assuming xRaycat should map to labcat
            __v = __v,
            createdAt = createdAt,
            patient = patient,
            updatedAt = updatedAt,
            labsImages = labsImages, // Assuming xraysImages should map to labsImages
            cats = cats // Ensure correct mapping
        )
    }
}
