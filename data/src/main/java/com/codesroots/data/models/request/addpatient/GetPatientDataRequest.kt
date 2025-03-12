package com.codesroots.data.models.request.addpatient

import com.codesroots.data.GraphqlQueryRequest
import com.codesroots.data.GraphqlRequest

class GetPatientDataRequest(val id: String) {
    fun buildRequestBody(): GraphqlRequest<GetPatientDataRequest> {
        val query = """
        query {
            users(id_Eq: "$id", address_orderBy: "1") {
                first_name
                last_name
                email
                first_diagnosis { name }
                secondary_diagnosis { name }
                third_diagnosis { name }
                photo
                biography
                mobile
                gender
                nationalId
                dateOfBirth
                age
                race
                weight
                height
                bsa
                bmi
                marital_state
                language
                address
            }
        }
        """.trimIndent()

        return GraphqlRequest(query, this)
    }
}
