package com.example.mars_hafiz.data.api

import okhttp3.Interceptor
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import java.util.concurrent.TimeUnit

object ApiClient {
    private const val BASE_URL = "https://fepthrjucrqqktvbgllw.supabase.co/rest/v1/"
    private const val API_KEY = "sb_publishable_X2l4dGix_EZPdCWAEtSXQw_lhzpzvnO"

    private val headerInterceptor = Interceptor { chain ->
        val originalRequest = chain.request()
        val requestBuilder = originalRequest.newBuilder()
            .addHeader("apikey", API_KEY)
            .addHeader("Authorization", "Bearer $API_KEY")
            .addHeader("Prefer", "return=representation")

        when (originalRequest.method.uppercase()) {
            "GET" -> {
                requestBuilder.addHeader("Accept-Profile", "mobile")
            }
            "POST", "PATCH", "DELETE" -> {
                requestBuilder.addHeader("Content-Profile", "mobile")
                requestBuilder.addHeader("Accept-Profile", "mobile")
            }
            else -> {
                requestBuilder.addHeader("Accept-Profile", "mobile")
                requestBuilder.addHeader("Content-Profile", "mobile")
            }
        }

        chain.proceed(requestBuilder.build())
    }

    private val loggingInterceptor = HttpLoggingInterceptor().apply {
        level = HttpLoggingInterceptor.Level.BODY
    }

    private val okHttpClient = OkHttpClient.Builder()
        .addInterceptor(headerInterceptor)
        .addInterceptor(loggingInterceptor)
        .connectTimeout(30, TimeUnit.SECONDS)
        .readTimeout(30, TimeUnit.SECONDS)
        .build()

    val apiService: ApiService by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .client(okHttpClient)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(ApiService::class.java)
    }
}
