package com.codesroots.data.models.request.vital.weight

import com.codesroots.data.GraphqlRequest
import com.google.gson.annotations.SerializedName
import kotlinx.serialization.Serializable

@Serializable
data class AddWeightRecordRequest(

    @SerializedName("value")
    val value: String,
    @SerializedName("patientId")
    val patientId: String,

    ) {
    fun buildRequestBody(): GraphqlRequest<AddWeightRecordRequest> {

        val query = """
    query {
     weights(Function:"Add"){
        createdAt
        value
        
    } 
    }
""".trimIndent()
        return GraphqlRequest(query, this)
    }
}

