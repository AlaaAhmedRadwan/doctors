package com.codesroots.data.models.request.vital.addbloodsugar

import com.codesroots.data.GraphqlRequest
import com.google.gson.annotations.SerializedName
import kotlinx.serialization.Serializable

@Serializable
data class AddRBSRecordRequest(

    @SerializedName("value")
    val value: String,
    @SerializedName("average")
    val average: String,
    @SerializedName("patientId")
    val patientId: String,
) {
    fun buildRequestBody(): GraphqlRequest<AddRBSRecordRequest> {

        val query = """
    query {
        rbs(Function:"Add"){
        value
        average
    }
    }
""".trimIndent()
        return GraphqlRequest(query, this)
    }
}