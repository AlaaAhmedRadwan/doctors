package com.codesroots.data

import kotlinx.serialization.Serializable

@Serializable

class GraphqlRequest<T> (
    val query: String,
    val variables: T
)

class GraphqlQueryRequest (
    val query: String
)