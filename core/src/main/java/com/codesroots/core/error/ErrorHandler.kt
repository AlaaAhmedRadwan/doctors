package com.codesroots.core.error

import com.apollographql.apollo3.api.Error
import okhttp3.ResponseBody
import java.io.Reader
import com.codesroots.core.models.ErrorResponse


interface ErrorHandler {
    fun getError(throwable: Throwable): ErrorEntity

    fun getErrorGraphQl(error: Error?): ErrorEntity

    fun getErrorResponseServer(errorBody: ResponseBody?, errorCode: Int): ErrorEntity

    fun getErrorResponseServer(charStream: Reader?): ErrorResponse
}
