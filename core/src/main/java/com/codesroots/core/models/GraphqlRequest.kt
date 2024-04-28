package com.codesroots.core.models


class GraphqlRequest<M> (
    val query: String,
    val variables: M
)

class GraphqlQueryRequest (
    val query: String
)