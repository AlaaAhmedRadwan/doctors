package com.codesroots.data.models.request.vital.addpressurerecord

import com.codesroots.data.GraphqlRequest
import com.google.gson.annotations.SerializedName
import kotlinx.serialization.Serializable

@Serializable
data class AddPressureRecordRequest(
    @SerializedName("sys")
    val sys: String,
    @SerializedName("mean")
    val mean: String,
    @SerializedName("dys")
    val dys: String,
    @SerializedName("patientId")
    val patientId: String,

) {
    fun buildRequestBody(): GraphqlRequest<AddPressureRecordRequest> {

        val query = """
    query {
           pressures(Function:"Add"){
      
        dys
        sys
        mean
    }
    }
""".trimIndent()
        return GraphqlRequest(query, this)
    }
}
