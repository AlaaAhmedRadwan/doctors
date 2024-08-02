package com.codesroots.data.models.request.vital.addfluids

import com.codesroots.data.GraphqlRequest
import com.google.gson.annotations.SerializedName
import kotlinx.serialization.Serializable

@Serializable
data class AddFluidsRecordRequest(

    @SerializedName("in")
    val _in: String,
    @SerializedName("out")
    val out: String,
    val balance: String,
    @SerializedName("patientId")
    val patientId: String,
) {
    fun buildRequestBody(): GraphqlRequest<AddFluidsRecordRequest> {

        val query = """
    query {
       fluids(Function:"Add"){

in
out
balance
}
    }
""".trimIndent()
        return GraphqlRequest(query, this)
    }
}