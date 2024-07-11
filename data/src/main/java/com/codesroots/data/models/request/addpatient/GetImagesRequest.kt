package com.codesroots.data.models.request.addpatient

import com.codesroots.data.GraphqlRequest

data class AddPatientRequest(
    val id: String,
    val tall: Int,
    val weight: Int,
    val pmi: String,
    val age: Int,
    val patient: String,
    val basic_diagnosis: String,
    val secondary_diagnosis: String
) {
    fun buildRequestBody(): GraphqlRequest<AddPatientRequest> {
        val query = """
     
           query {
        Diagnosiss(Function: "Add") {
            id
        }
    }
        """.trimIndent()

        return GraphqlRequest(query, this)
    }
}
