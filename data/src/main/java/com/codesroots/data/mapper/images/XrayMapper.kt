package com.codesroots.data.mapper.images

import com.codesroots.core.mapping.Mapper
import com.codesroots.data.models.response.images.xray.Data
import com.codesroots.data.models.response.medications.Medication
import com.codesroots.data.models.ui.MedicineModel


class XrayMapper : Mapper<Data?, Data?> {
    override fun map(input: Data?): Data? = input?.run {
        Data(
            date = date,
            name = name,
            photo = photo, // Use first image if available
            _id = _id,
            Raycat = Raycat,
            __v = __v,
            createdAt = createdAt,
            patient = patient,
            updatedAt = updatedAt,
            xraysImages = xraysImages,
            cat =  cat,
            xRaycat = xRaycat
        )
    }
}
