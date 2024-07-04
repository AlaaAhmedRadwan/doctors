package com.codesroots.data.models.request.medicine

import com.codesroots.data.GraphqlQueryRequest

class GetMedicineRequest {
    fun buildRequestBody(): GraphqlQueryRequest {
        val query = """
        {
            medications { 
                patient
                amount 
                notes
                id
                name
                duration
                alarm
                photo
                lastalarmdate
                took
            }
        }
    """.trimIndent()

        return GraphqlQueryRequest(query)
    }
    }