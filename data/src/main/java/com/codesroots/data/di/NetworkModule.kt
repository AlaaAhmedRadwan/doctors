package com.codesroots.data.di

import android.content.Context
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
import java.util.concurrent.TimeUnit
import javax.inject.Singleton
import javax.net.ssl.SSLSocketFactory
import javax.net.ssl.TrustManager
import javax.net.ssl.X509TrustManager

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
}