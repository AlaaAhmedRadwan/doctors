package com.codesroots.core.network

import android.content.Context
import android.util.Log
import com.apollographql.apollo3.api.ApolloResponse
import com.apollographql.apollo3.api.Query
import com.codesroots.core.error.ErrorEntity
import com.codesroots.core.error.ErrorHandlerImpl
import com.codesroots.core.mapping.Mapper

import retrofit2.Response

abstract class BaseDataSource(
    val context: Context,
    private val errorHandler: ErrorHandlerImpl
) {
    
    protected suspend fun <M, D : Query.Data> getResultGraphQl(mapper: Mapper<D, M>, call: suspend () -> ApolloResponse<D>): DataState<M> {
        try {
            val response = call()
            if (!response.hasErrors()) {
                val body = response.data
                if (body != null)
                    return DataState.success(mapper.map(body))
            }

            return error(errorHandler.getErrorGraphQl(response.errors?.get(0)))
            
        } catch (e: Exception) {
            Log.d("TAG", "getResult GraphQl: Exception$e")
            return error(errorHandler.getError(e))
        }
    }
    
    protected suspend fun <D : Query.Data> getResultGraphQl(call: suspend () -> ApolloResponse<D>): DataState<D> {
        try {
            val response = call()
            if (!response.hasErrors()) {
                val body = response.data
                if (body != null)
                    return DataState.success(body)
            }
            
            return error(errorHandler.getErrorGraphQl(response.errors?.get(0)))
            
        } catch (e: Exception) {
            Log.d("TAG", "getResult GraphQl: Exception$e")
            return error(errorHandler.getError(e))
        }
    }

    protected suspend fun <M, T> getResultRemote(mapper: Mapper<T, M>, call: suspend () -> Response<T>): DataState<M> {
        try {
            val response = call()
            if (response.isSuccessful) {
                val body = response.body()
                if (body != null) {
                    return DataState.success(mapper.map(body))
                } else {
                    Log.e("TAG", "Response body is null, code: ${response.code()}")
                    return DataState.error(ErrorEntity.ApiError.Unknown("Response body is null"))
                }
            } else {
                val errorResponse = errorHandler.getErrorResponseServer(response.errorBody(), response.code())
                return DataState.error(errorResponse)
            }
            return DataState.error(errorHandler.getErrorResponseServer(response.errorBody(), response.code()))
        } catch (e: Exception) {
            Log.d("TAG", "getResult Rest exc: Exception$e")

            return DataState.error(errorHandler.getError(e))
        }
    }


    protected suspend fun <T> getResultRemote(call: suspend () -> Response<T>): DataState<T> {
        try {
            val response = call()
            if (response.isSuccessful) {
                val body = response.body()
                if (body != null) return DataState.success(body)
            }

            Log.d("TAG", "getResultRemotegetResultRemote: " + response.code())
            return error(errorHandler.getErrorResponseServer(response.errorBody(), response.code()))

        } catch (e: Exception) {
            Log.d("TAG", "getResult Rest exc: Exception$e")
            return error(errorHandler.getError(e))
        }
    }

    private fun <T> error(
        error: ErrorEntity? = null
    ): DataState<T> {
        Log.d("TAG", "getResult :  Exception2/$error")
        return DataState.error(error!!)
    }

    protected suspend fun <T> getResultQuery(call: suspend () -> T): DataState<T> {
        return try {
            val response = call()
            DataState.success(response)

        } catch (e: Exception) {
            Log.d("TAG", "getResult: Exception$e")
            error(errorHandler.getError(e))
        }
    }


    protected suspend fun <M, T> getResultQuery(mapper: Mapper<T, M>, call: suspend () -> T): DataState<M> {
        return try {
            val response = call()
            DataState.success(mapper.map(response))

        } catch (e: Exception) {
            Log.d("TAG", "getResult: Exception$e")
            error(errorHandler.getError(e))
        }
    }

}