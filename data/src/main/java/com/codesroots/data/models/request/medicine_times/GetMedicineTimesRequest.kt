package com.codesroots.data.models.request.medicine_times

import com.codesroots.data.GraphqlQueryRequest

class GetMedicineTimesRequest {
    fun buildRequestBody(): GraphqlQueryRequest {
        val query = """
       {
    medicationtimes {id name}
}
    """.trimIndent()

        return GraphqlQueryRequest(query)
    }
}