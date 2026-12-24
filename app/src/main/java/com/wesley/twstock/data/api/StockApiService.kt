/*
 * Project Name : TW STOCK PRO
 * Developer    : Wesley Chiou
 * Created Date : 2026-12-23
 * Description：Taiwan stock market API service interface
 *
 * Copyright (c) 2026 Wesley Chiou
 * All Rights Reserved.
 */
package com.wesley.twstock.data.api

import retrofit2.http.GET

interface StockApiService {

    // 每日個股交易資訊
    @GET("exchangeReport/STOCK_DAY_ALL")
    suspend fun getDailyStockData(): List<Map<String, String>>

    // 個股本益比、殖利率、股價淨值比
    @GET("exchangeReport/BWIBBU_ALL")
    suspend fun getStockValuation(): List<Map<String, String>>

    // 個股收盤價及月平均價
    @GET("exchangeReport/STOCK_DAY_AVG_ALL")
    suspend fun getMonthlyAverage(): List<Map<String, String>>
}