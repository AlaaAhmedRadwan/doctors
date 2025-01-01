package com.codesroots.data.models.request.medicine

import com.codesroots.data.GraphqlRequest

class CheckMedicine(
    val id: String,
    val done: String
) {
    fun buildRequestBody(): GraphqlRequest<CheckMedicine> {
        val query = "{medications(Function:\"Edit\"){id done}}"

        return GraphqlRequest(
            query,
            this
        )
    }
}

