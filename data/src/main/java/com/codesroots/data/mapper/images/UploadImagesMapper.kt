package com.codesroots.data.mapper.images

import com.codesroots.core.mapping.Mapper
import com.codesroots.data.models.response.images.category.ImagesCategoryResponse
import com.codesroots.data.models.response.images.category.ImagesCategoryResponseX

import com.codesroots.data.models.response.images.upload.UploadImageResponse
import com.codesroots.data.models.response.images.upload.Xray

class UploadImageMapper : Mapper<ImagesCategoryResponseX, ImagesCategoryResponseX> {
    override fun map(input: ImagesCategoryResponseX): ImagesCategoryResponseX {
        return input ?: throw IllegalStateException("No xray found in response")
    }
}
