import com.codesroots.data.GraphqlRequest
import com.google.gson.annotations.SerializedName

data class GetVitalRequest(
    @SerializedName("date_from")
    val dateFrom: String,
    @SerializedName("date_to")
    val dateTo: String
) {
    fun buildRequestBody(): GraphqlRequest<GetVitalRequest> {
        val query = """
        {
            Vitals(Function: "report") {
                id
                beats
                date
                fluids
                oxygen
                pressure
            }
        }
        """

        return GraphqlRequest(query,this)
    }
}










