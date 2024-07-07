package com.codesroots.data.models.request.images

import com.codesroots.data.GraphqlRequest

data class UploadImagesRequest(
    val patient: String,
    val name: String
) {
    fun buildRequestBody(): GraphqlRequest<Map<String, Any>> {
        val query = """
        mutation UploadImage($$patient: String!, $$name: String!) {
            xrays(patient: $$patient, name: $$name) {
                id
            }
        }
        """.trimIndent()

        return GraphqlRequest(
            query = query,
            variables = mapOf("patient" to patient, "name" to name)
        )
    }
}