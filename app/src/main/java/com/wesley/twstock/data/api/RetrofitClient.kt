/*
 * Project Name : TW STOCK PRO
 * Developer    : Wesley Chiou
 * Created Date : 2026-12-23
 * Description  : Retrofit API client configuration
 *
 * Copyright (c) 2026 Wesley Chiou
 * All Rights Reserved.
 */
package com.wesley.twstock.data.api

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object RetrofitClient {

    private const val BASE_URL = "https://openapi.twse.com.tw/v1/"

    private val retrofit: Retrofit by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
    }

    val stockApiService: StockApiService by lazy {
        retrofit.create(StockApiService::class.java)
    }
}