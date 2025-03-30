package com.codesroots.data.models.response.labs.getlabs

data class LabsResponse(
    val `data`: List<Data>,
    val message: String,
    val status: Int
)