package com.codesroots.data.models.response.images.upload

import kotlinx.serialization.Serializable

@Serializable
data class UploadImageResponse(
    val data: Data
) {
    @Serializable
    data class Data(
        val xrays: List<Xray>
    )
}