package com.codesroots.data.mapper.images

import com.codesroots.core.mapping.Mapper
import com.codesroots.data.models.response.images.ImagesModel

import com.codesroots.data.models.response.images.upload.UploadImageResponse
import com.codesroots.data.models.response.images.upload.Xray
import com.codesroots.data.models.response.medications.Medication
import com.codesroots.data.models.response.medications.MedicationsModel
import com.codesroots.data.models.response.medications.Medicine
import com.codesroots.data.models.response.reports.VitalSignsData
import com.codesroots.data.models.ui.MedicineModel

class UploadImageMapper : Mapper<UploadImageResponse, Xray> {
    override fun map(input: UploadImageResponse): Xray {
        return input.data.xrays.firstOrNull() ?: throw IllegalStateException("No xray found in response")
    }
}
