import com.codesroots.data.GraphqlQueryRequest
import com.google.gson.annotations.SerializedName


class GetVitalRequest(
    @SerializedName("date_from")
    val dateFrom: String,
    @SerializedName("date_to")
    val dateTo: String
) {
    fun buildRequestBody(): GraphqlQueryRequest {
        val query = """
            query GetVitalsReport(${'$'}dateFrom: String!, ${'$'}dateTo: String!) {
                Vitals(Function: "report", date_Eq: ${'$'}dateFrom, date_In: ${'$'}dateTo) {
                    id
                    beats
                    date
                    fluids
                    oxygen
                    pressure
                }
            }
        """

        return GraphqlQueryRequest(query)
    }
}

