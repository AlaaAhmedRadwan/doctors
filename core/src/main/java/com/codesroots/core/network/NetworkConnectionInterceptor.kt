package com.codesroots.core.network

import android.content.Context
import android.net.ConnectivityManager
import com.codesroots.core.local.SharedPrefEncryptionUtil
import com.codesroots.core.local.SharedPrefEncryptionUtil.Companion.PREF_TOKEN

import com.codesroots.core.R

import okhttp3.Interceptor
import okhttp3.Request
import okhttp3.Response
import java.io.IOException
import javax.inject.Inject

class NetworkConnectionInterceptor @Inject constructor(
    val context: Context,
    private val sharedPrefUtil: SharedPrefEncryptionUtil
) : Interceptor {

    override fun intercept(chain: Interceptor.Chain): Response {
        if (!isConnected()) {
            throw NoConnectivityException()
        }
        val originalRequest = chain.request()
        val isAuthorization = originalRequest.headers["isAuthorization"] != "false"
        val builder: Request.Builder = originalRequest
            .newBuilder()
            .addHeader("lang", sharedPrefUtil.lang)
            .addHeader("Content-Type","application/json")
        if (isAuthorization) {
            builder
                .addHeader("Authorization", "Bearer ${sharedPrefUtil.getModelData(PREF_TOKEN, String::class.java)}")

        }
        return chain.proceed(builder.build())
    }

    private fun isConnected(): Boolean {
        val connectivityManager   =
            context.getSystemService(Context.CONNECTIVITY_SERVICE) as ConnectivityManager
        val netInfo = connectivityManager.activeNetworkInfo
        return netInfo?.isConnected ?: false
    }

    inner class NoConnectivityException : IOException() {
        override val message: String
            get() = context.getString(R.string.NoInternetConnection)
    }
}
