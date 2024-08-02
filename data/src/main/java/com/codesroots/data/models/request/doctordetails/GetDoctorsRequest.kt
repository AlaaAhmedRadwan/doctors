package com.codesroots.data.models.request.doctordetails

import com.codesroots.data.GraphqlRequest

data class GetDoctorsRequest(val id: String) {
    fun buildRequestBody(): GraphqlRequest<GetDoctorsRequest> {
        val query = """
        {
            doctorz(category_Eq: "$id") { 
                id
         first_name
         last_name
         biography
        price
        address
        category{id}
            }
        }
        """.trimIndent()

        return GraphqlRequest(query, this)
    }
}
