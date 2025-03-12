package com.codesroots.data.models.request.diagnosis

import com.codesroots.data.GraphqlQueryRequest

class GetDiagnosisRequest {
    fun buildRequestBody(): GraphqlQueryRequest {
        val query = """
        {
            Diagnosiss { 
                id
                name
            }
        }
    """.trimIndent()

        return GraphqlQueryRequest(query)
    }
    }