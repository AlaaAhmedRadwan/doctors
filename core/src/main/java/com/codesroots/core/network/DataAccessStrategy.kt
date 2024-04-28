package com.codesroots.core.network

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow


fun <T> executeGraphQl(networkCall: suspend () -> DataState<T>): Flow<DataState<T>> =
    flow {
        emit(DataState.loading())
        val responseStatus = networkCall.invoke()
        if (responseStatus.status == DataState.Status.SUCCESS) {
            emit(DataState.success(responseStatus.data))
        } else if (responseStatus.status == DataState.Status.ERROR) {
            emit(DataState.error(responseStatus.errorEntity))
        }
    }

fun <T> executeRemoteAPI(networkCall: suspend () -> DataState<T>): Flow<DataState<T>> =
    flow {
        emit(DataState.loading())
        val responseStatus = networkCall.invoke()
        if (responseStatus.status == DataState.Status.SUCCESS) {
            emit(DataState.success(responseStatus.data))
        } else if (responseStatus.status == DataState.Status.ERROR) {
            emit(DataState.error(responseStatus.errorEntity))
        }
    }

fun <T> executeLocalQuery(queryCall: suspend () -> DataState<T>): Flow<DataState<T>> =
    flow {
        emit(DataState.loading())
        val responseStatus = queryCall.invoke()
        if (responseStatus.status == DataState.Status.SUCCESS) {
            emit(DataState.success(responseStatus.data))
        } else if (responseStatus.status == DataState.Status.ERROR) {
            emit(DataState.error(responseStatus.errorEntity))
        }
    }