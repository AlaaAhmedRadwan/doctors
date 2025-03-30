package com.codesroots.data.mapper.labs

import com.codesroots.core.mapping.Mapper
import com.codesroots.data.models.response.images.category.ImagesCategoryResponse
import com.codesroots.data.models.response.images.category.ImagesCategoryResponseX

import com.codesroots.data.models.response.images.upload.UploadImageResponse
import com.codesroots.data.models.response.images.upload.Xray
import com.codesroots.data.models.response.labs.upload.UploadFilesResponse

class UploadFilesMapper : Mapper<UploadFilesResponse, UploadFilesResponse> {
    override fun map(input: UploadFilesResponse): UploadFilesResponse {
        return input ?: throw IllegalStateException("No xray found in response")
    }
}
