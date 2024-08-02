package com.codesroots.data.models.request.vital.addbeats

import com.codesroots.data.GraphqlRequest
import com.google.gson.annotations.SerializedName
import kotlinx.serialization.Serializable

@Serializable
data class AddBeatsRecordRequest(
    @SerializedName("average")
    val average: String,
    @SerializedName("value")
    val value: String,
    @SerializedName("patientId")
    val patientId: String,

    ) {
    fun buildRequestBody(): GraphqlRequest<AddBeatsRecordRequest> {

        val query = """
    query {
       beats(Function:"Add"){
        average
        value
        patientId
    }
    }
""".trimIndent()
        return GraphqlRequest(query, this)
    }
}

