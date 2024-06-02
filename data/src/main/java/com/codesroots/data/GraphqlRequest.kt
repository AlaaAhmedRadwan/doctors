package com.codesroots.data


class GraphqlRequest<T> (
    val query: String,
    val variables: T
)

class GraphqlQueryRequest (
    val query: String
)