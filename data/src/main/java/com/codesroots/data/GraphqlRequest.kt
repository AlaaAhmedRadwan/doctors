package com.codesroots.data


class GraphqlRequest<M> (
    val query: String,
    val variables: M
)

class GraphqlQueryRequest (
    val query: String
)