package com.codesroots.core.network

import com.codesroots.core.error.ErrorEntity


data class DataState<out T>(
    val status: Status = Status.INACTIVE,
    val loading: Boolean = false,
    val data: T? = null,
    val message: String? = null,
    val errorEntity: ErrorEntity? = null
) {

    enum class Status {
        INACTIVE,
        SUCCESS,
        ERROR,
        LOADING
    }

    companion object {
        fun <T> success(data: T?): DataState<T> {
            return DataState(Status.SUCCESS, false, data, null)
        }

        fun <T> error(error: ErrorEntity?,data: T? = null): DataState<T> {
            return DataState(Status.ERROR, false, errorEntity = error , data = data)
        }

        fun <T> loading(data: T? = null): DataState<T> {
            return DataState(Status.LOADING, true, data, null)
        }
    }
}