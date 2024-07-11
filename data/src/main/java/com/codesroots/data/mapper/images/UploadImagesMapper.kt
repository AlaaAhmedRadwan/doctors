package com.codesroots.data.mapper.images

import com.codesroots.core.mapping.Mapper
import com.codesroots.data.models.response.addpatient.Diagnosis

import com.codesroots.data.models.response.images.upload.UploadImageResponse
import com.codesroots.data.models.response.images.upload.Xray

class UploadImageMapper : Mapper<UploadImageResponse, Xray> {
    override fun map(input: UploadImageResponse): Xray {
        return input.data.xrays.firstOrNull() ?: throw IllegalStateException("No xray found in response")
    }
}
