package com.codesroots.data.models.request.images

import com.codesroots.data.GraphqlRequest
import com.google.gson.annotations.SerializedName
import kotlinx.serialization.Serializable


@Serializable
data class UploadImagesRequest(
    @SerializedName("patient")
    val patient: String,
    @SerializedName("name")
    val name: String
) {
    fun buildRequestBody(): GraphqlRequest<UploadImagesRequest> {

        val query = """
    query {
        xrays(Function: "AddWithPhoto") {
            id
        }
    }
""".trimIndent()
        return GraphqlRequest(query, this)
    }
}

