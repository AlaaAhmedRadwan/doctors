package com.codesroots.data.models.request.images

import com.codesroots.data.GraphqlQueryRequest
import com.codesroots.data.GraphqlRequest

data class GetImagesRequest(val id: String?=null)

 class GetImagesCatsRequest {
    fun buildRequestBody(): GraphqlQueryRequest{
        val query = """
     
  {Raycat {
    count
    name
    id
  }
  }
        """.trimIndent()

        return GraphqlQueryRequest(query)
    }
}
