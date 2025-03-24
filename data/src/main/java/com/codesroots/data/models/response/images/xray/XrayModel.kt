package com.codesroots.data.models.response.images.xray

data class XrayModel(
    val `data`: List<Data>,
    val message: String,
    val status: Int
)