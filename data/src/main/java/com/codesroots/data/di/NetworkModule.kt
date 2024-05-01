package com.codesroots.data.di

import android.annotation.SuppressLint
import android.content.Context
import com.apollographql.apollo3.ApolloClient
import com.apollographql.apollo3.network.okHttpClient
import com.codesroots.core.error.ErrorHandlerImpl
import com.codesroots.core.local.SharedPrefEncryptionUtil
import com.codesroots.core.network.NetworkConnectionInterceptor
import com.google.gson.GsonBuilder
import com.codesroots.data.remote.ApiService
import com.jakewharton.retrofit2.adapter.kotlin.coroutines.CoroutineCallAdapterFactory

import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import java.security.SecureRandom
import java.security.cert.X509Certificate
import java.util.concurrent.TimeUnit
import javax.inject.Singleton
import javax.net.ssl.SSLContext
import javax.net.ssl.SSLSocketFactory
import javax.net.ssl.TrustManager
import javax.net.ssl.X509TrustManager
import javax.security.cert.CertificateException

@Module
@InstallIn(SingletonComponent::class)
object NetworkModule {

    @Provides
    @Singleton
    fun provideApiService(
        @ApplicationContext context: Context,
        sharedPrefUtil: SharedPrefEncryptionUtil,
        arrTrustManager: Array<TrustManager>,
        sslSocketFactory: SSLSocketFactory,
    ): ApiService {
        val loggingInterceptor = HttpLoggingInterceptor()
        loggingInterceptor.level = HttpLoggingInterceptor.Level.BODY

        val client = OkHttpClient.Builder()
            .addInterceptor(NetworkConnectionInterceptor(context, sharedPrefUtil))
            .sslSocketFactory(sslSocketFactory, arrTrustManager[0] as X509TrustManager)
            .hostnameVerifier { hostname, session -> true }
            .readTimeout(15, TimeUnit.SECONDS)
            .connectTimeout(15, TimeUnit.SECONDS)
            .writeTimeout(15, TimeUnit.SECONDS)

        client.addInterceptor(loggingInterceptor)


        return Retrofit.Builder()
            .baseUrl(com.codesroots.data.BuildConfig.BASE_URL)
            .addCallAdapterFactory(CoroutineCallAdapterFactory())
            .addConverterFactory(GsonConverterFactory.create(GsonBuilder().create()))
            .client(client.build())

            .build()
            .create(ApiService::class.java)
    }
    @Provides
    @Singleton
    fun provideInterceptor(): HttpLoggingInterceptor {
        val loggingInterceptor = HttpLoggingInterceptor()
        loggingInterceptor.level = HttpLoggingInterceptor.Level.BODY
        return loggingInterceptor
    }

    @Provides
    @Singleton
    fun provideNetworkConnectionInterceptor(
        @ApplicationContext context: Context,
        sharedPrefUtil: SharedPrefEncryptionUtil
    ): NetworkConnectionInterceptor {
        return NetworkConnectionInterceptor(context, sharedPrefUtil)
    }

    @Provides
    @Singleton
    fun provideOkHttpClient(
        loggingInterceptor: HttpLoggingInterceptor,
        sharedPrefUtil: SharedPrefEncryptionUtil,
        arrTrustManager: Array<TrustManager>,
        sslSocketFactory: SSLSocketFactory,
        networkConnectionInterceptor: NetworkConnectionInterceptor
    ): OkHttpClient {

        val client: OkHttpClient.Builder = OkHttpClient.Builder()
            .addInterceptor(networkConnectionInterceptor)
            .sslSocketFactory(sslSocketFactory, arrTrustManager[0] as X509TrustManager)
            .hostnameVerifier { hostname, session -> true }
            .readTimeout(15, TimeUnit.SECONDS)
            .connectTimeout(15, TimeUnit.SECONDS)
            .writeTimeout(15, TimeUnit.SECONDS)

        client.addInterceptor(loggingInterceptor)

        return client.build()
    }


    @Singleton
    @Provides
    fun provideErrorHandler(@ApplicationContext context: Context) = ErrorHandlerImpl(context)


    @Singleton
    @Provides
    fun provideSSLSocketFactory(arrTrustManager: Array<TrustManager>): SSLSocketFactory {
        val sslContext = SSLContext.getInstance("SSL")
        sslContext.init(null, arrTrustManager, SecureRandom())

        return sslContext.socketFactory
    }

    @Singleton
    @Provides
    fun provideTrustManagerArray(): Array<TrustManager> {
        val trustAllCerts = arrayOf<TrustManager>(
            @SuppressLint("CustomX509TrustManager")
            object : X509TrustManager {
                @SuppressLint("TrustAllX509TrustManager")
                @Throws(CertificateException::class)
                override fun checkClientTrusted(chain: Array<X509Certificate>, authType: String) {
                }

                @SuppressLint("TrustAllX509TrustManager")
                @Throws(CertificateException::class)
                override fun checkServerTrusted(chain: Array<X509Certificate>, authType: String) {
                }

                override fun getAcceptedIssuers(): Array<X509Certificate> {
                    return arrayOf()
                }
            })

        return trustAllCerts
    }

    fun getunsafeOkHttpClient(): OkHttpClient.Builder {
        try {
            val trustAllCerts = arrayOf<TrustManager>(
                @SuppressLint("CustomX509TrustManager")
                object : X509TrustManager {
                    @SuppressLint("TrustAllX509TrustManager")
                    @Throws(CertificateException::class)
                    override fun checkClientTrusted(
                        chain: Array<X509Certificate>,
                        authType: String
                    ) {
                    }

                    @Throws(CertificateException::class)
                    override fun checkServerTrusted(
                        chain: Array<X509Certificate>,
                        authType: String
                    ) {
                    }

                    override fun getAcceptedIssuers(): Array<X509Certificate> {
                        return arrayOf()
                    }
                })

            val sslContext = SSLContext.getInstance("SSL")
            sslContext.init(null, trustAllCerts, java.security.SecureRandom())
            val sslSocketFactory = sslContext.socketFactory
            val builder = OkHttpClient.Builder()
            builder.sslSocketFactory(sslSocketFactory, trustAllCerts[0] as X509TrustManager)
            builder.hostnameVerifier { hostname, session -> true }
            return builder
        } catch (e: Exception) {
            throw RuntimeException(e)
        }
    }


    @Provides
    fun provideApolloClient(
        @ApplicationContext context: Context,
        sharedPrefUtil: SharedPrefEncryptionUtil,
        arrTrustManager: Array<TrustManager>,
        sslSocketFactory: SSLSocketFactory,
        networkConnectionInterceptor: NetworkConnectionInterceptor
    ): ApolloClient {
        val loggingInterceptor = HttpLoggingInterceptor()
        loggingInterceptor.level = HttpLoggingInterceptor.Level.BODY

        val client: OkHttpClient.Builder = OkHttpClient.Builder()
            .addInterceptor(networkConnectionInterceptor)
            .sslSocketFactory(sslSocketFactory, arrTrustManager[0] as X509TrustManager)
            .hostnameVerifier { hostname, session -> true }
            .readTimeout(15, TimeUnit.SECONDS)
            .connectTimeout(15, TimeUnit.SECONDS)
            .writeTimeout(15, TimeUnit.SECONDS)

        val okHttpClient = client.build()


        return ApolloClient.Builder()
            .serverUrl("")
            .okHttpClient(okHttpClient)
            .build()
    }

}