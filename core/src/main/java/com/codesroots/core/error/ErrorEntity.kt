package com.codesroots.core.error

import com.codesroots.core.models.ErrorResponse


sealed class ErrorEntity(val errorMessage: String = "", val errorResponse: ErrorResponse? = null) {

    sealed class ApiError(private val error: String): ErrorEntity(error) {
        data class Network(val error: String) : ErrorEntity(error)

        data class NotFound(val error: String) : ErrorEntity(error)

        data class AccessDenied(val error: String) : ErrorEntity(error)

        data class ServiceUnavailable(val error: String) : ErrorEntity(error)

        data class Unknown(val error: String) : ErrorEntity(error)

        data class ServerErrorResponse(val error: ErrorResponse) : ErrorEntity(errorResponse = error)

    }

    sealed class FileError(val error: String): ErrorEntity(error) {

        data class NotFound(val message: String): FileError(message)

        data class ReadError(val message: String):  FileError(message)
    }

}