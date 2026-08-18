package com.example.test_retrofit.data.remote

import okhttp3.OkHttpClient
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class  Api @Inject constructor(){
    private val baseUrl = "https://6a77bc74f0f1cdf3922410c2.mockapi.io/api/app/"

    private val client = OkHttpClient
        .Builder()
        .addInterceptor { chain ->
            val baseRequest = chain.request()
            val newRequest = baseRequest
                .newBuilder()
                .build()
            chain.proceed(newRequest)
        }.build()

    val instant by lazy {
        Retrofit
            .Builder()
            .baseUrl(baseUrl)
            .client(client)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(ApiInterface::class.java)
    }
}