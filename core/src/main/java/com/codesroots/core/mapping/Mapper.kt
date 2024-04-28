package com.codesroots.core.mapping

interface Mapper<in I, out O> {
    fun map(input: I): O
}