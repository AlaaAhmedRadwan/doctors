package com.codesroots.data.models.request.labs

import com.codesroots.data.GraphqlQueryRequest
import com.codesroots.data.GraphqlRequest

data class GetImagesRequest(val id: String?=null)

 class GetLabsCatsRequest {
    fun buildRequestBody(): GraphqlQueryRequest{
        val query = """
     
 {labcats {
    count
    name
    id
  }
  }
        """.trimIndent()

        return GraphqlQueryRequest(query)
    }
}
