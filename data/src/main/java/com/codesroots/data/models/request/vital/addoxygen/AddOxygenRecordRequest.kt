package com.codesroots.data.models.request.vital.addoxygen

import com.codesroots.data.GraphqlRequest
import com.google.gson.annotations.SerializedName
import kotlinx.serialization.Serializable

@Serializable
data class AddOxygenRecordRequest(

    @SerializedName("value")
    val value: String,
    @SerializedName("patientId")
    val patientId: String,

    ) {
    fun buildRequestBody(): GraphqlRequest<AddOxygenRecordRequest> {

        val query = """
    query {
   oxygens(Function:"Add"){
    value
    patientId
    createdAt
    
 }  
    }
""".trimIndent()
        return GraphqlRequest(query, this)
    }
}
