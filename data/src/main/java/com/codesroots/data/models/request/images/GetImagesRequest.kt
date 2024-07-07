package com.codesroots.data.models.request.images

import com.codesroots.data.GraphqlRequest

data class GetImagesRequest(val id: String) {
    fun buildRequestBody(): GraphqlRequest<GetImagesRequest> {
        val query = """
        {
            xrays(patient_Eq: "$id") { 
                id
                name
                photo
                date
            }
        }
        """.trimIndent()

        return GraphqlRequest(query, this)
    }
}
