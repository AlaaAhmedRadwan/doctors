package com.codesroots.core.error

import android.content.Context

import com.apollographql.apollo3.exception.ApolloNetworkException
import com.codesroots.core.R
import com.codesroots.core.models.ErrorResponse
import com.codesroots.core.network.NetworkConnectionInterceptor

import com.google.gson.Gson
import com.google.gson.JsonSyntaxException
import com.google.gson.reflect.TypeToken
import okhttp3.ResponseBody
import retrofit2.HttpException
import java.io.FileNotFoundException
import java.io.IOException
import java.io.Reader
import java.net.HttpURLConnection
import java.net.SocketTimeoutException
import java.net.UnknownHostException
import java.util.concurrent.TimeoutException
import javax.inject.Inject

class ErrorHandlerImpl @Inject constructor(private val context: Context) : ErrorHandler {

    override fun getError(throwable: Throwable): ErrorEntity {
        return when (throwable) {
            is NetworkConnectionInterceptor.NoConnectivityException -> ErrorEntity.ApiError.Network(
                context.getString(R.string.failedConnection)
            )
            is ApolloNetworkException, is IllegalStateException -> ErrorEntity.ApiError.Network(
                context.getString(R.string.errorOccurred)
            )
            is TimeoutException, is UnknownHostException, is SocketTimeoutException -> ErrorEntity.ApiError.Network(
                context.getString(R.string.timeoutExceeded)
            )
            is IllegalArgumentException -> ErrorEntity.ApiError.Network(context.getString(R.string.missing_data))
            is JsonSyntaxException -> ErrorEntity.ApiError.Network(context.getString(R.string.missing_response))
            is IOException -> ErrorEntity.ApiError.Network(context.getString(R.string.errorOccurred))
            is HttpException -> {
                when (throwable.code()) {
                    // no cache found in case of no network, thrown by retrofit -> treated as network error
//                    DataConstants.Network.HttpStatusCode.UNSATISFIABLE_REQUEST -> ErrorEntity.Network

                    // not found
                    HttpURLConnection.HTTP_NOT_FOUND -> ErrorEntity.ApiError.NotFound(
                        context.getString(
                            R.string.errorOccurred
                        )
                    )

                    // access denied
                    HttpURLConnection.HTTP_FORBIDDEN -> ErrorEntity.ApiError.AccessDenied(
                        context.getString(
                            R.string.errorOccurred
                        )
                    )

                    // unavailable service
                    HttpURLConnection.HTTP_UNAVAILABLE -> ErrorEntity.ApiError.ServiceUnavailable(
                        context.getString(R.string.errorOccurred)
                    )

                    // unavailable service
                    HttpURLConnection.HTTP_UNAUTHORIZED -> ErrorEntity.ApiError.AccessDenied(
                        context.getString(R.string.un_authorized)
                    )

                    // all the others will be treated as unknown error
                    else -> ErrorEntity.ApiError.Unknown(context.getString(R.string.errorOccurred))
                }
            }
            is FileNotFoundException -> ErrorEntity.FileError.NotFound(context.getString(R.string.errorOccurred))
            else -> ErrorEntity.ApiError.Unknown(context.getString(R.string.errorOccurred))
        }
    }


    override fun getErrorGraphQl(error: com.apollographql.apollo3.api.Error?): ErrorEntity {
        return ErrorEntity.ApiError.Network(
            context.getString(R.string.errorOccurred)
        )
    }

    override fun getErrorResponseServer(errorBody: ResponseBody?, errorCode: Int): ErrorEntity {
        return when(errorCode){
            HttpURLConnection.HTTP_UNAUTHORIZED ->
                ErrorEntity.ApiError.AccessDenied(context.getString(R.string.un_authorized))
            else -> {
                val gson = Gson()

                val type = object : TypeToken<ErrorResponse?>() {}.type
                val errorResponse: ErrorResponse? =
                    gson.fromJson(errorBody?.charStream(), type)

                if (errorResponse != null)
                    ErrorEntity.ApiError.ServerErrorResponse(errorResponse)
                else
                    ErrorEntity.ApiError.ServerErrorResponse(getErrorResponseServer(errorBody?.charStream()))
            }
        }
    }

    override fun getErrorResponseServer(charStream: Reader?): ErrorResponse {
        val gson = Gson()

        val errorMessage = gson.fromJson(charStream, String::class.java)

        return ErrorResponse(
            error = errorMessage,
            message = errorMessage,
            statusCode = 0
        )
    }

}