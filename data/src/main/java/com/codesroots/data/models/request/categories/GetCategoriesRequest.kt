package com.codesroots.data.models.request.categories

import com.codesroots.data.GraphqlQueryRequest

class GetCategoriesRequest {
    fun buildRequestBody(lang: String): GraphqlQueryRequest {
        val query = """
        {
            categories { 
          name: name_$lang
         id
            }
        }
    """.trimIndent()

        return GraphqlQueryRequest(query)
    }
}