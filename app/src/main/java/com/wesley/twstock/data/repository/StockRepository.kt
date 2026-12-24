/*
 * Project Name : TW STOCK PRO
 * Developer    : Wesley Chiou
 * Created Date : 2026-12-23
 * Description：Stock market data repository and integration
 *
 * Copyright (c) 2026 Wesley Chiou
 * All Rights Reserved.
 */
package com.wesley.twstock.data.repository

import com.wesley.twstock.data.api.RetrofitClient
import com.wesley.twstock.data.model.StockDaily
import com.wesley.twstock.data.model.StockValuation
import com.wesley.twstock.data.model.StockMonthlyAverage
import kotlinx.coroutines.async
import kotlinx.coroutines.coroutineScope

class StockRepository {

    private val api = RetrofitClient.stockApiService

    suspend fun getAllStocks(): List<StockInfo> = coroutineScope {

        // 同時呼叫三個 API
        val dailyDeferred = async { api.getDailyStockData() }
        val valuationDeferred = async { api.getStockValuation() }
        val monthlyDeferred = async { api.getMonthlyAverage() }

        val dailyData = dailyDeferred.await()
        val valuationData = valuationDeferred.await()
        val monthlyData = monthlyDeferred.await()

        // 依照股票代號建立查詢表
        val valuationMap = valuationData.associateBy { it["Code"] }
        val monthlyMap = monthlyData.associateBy { it["Code"] }

        // 以每日交易資料為主，整合另外兩份資料
        dailyData.map { daily ->

            val code = daily["Code"].orEmpty()

            StockInfo(
                daily = StockDaily(
                    code = code,
                    name = daily["Name"].orEmpty(),
                    tradeVolume = daily["TradeVolume"].orEmpty(),
                    tradeValue = daily["TradeValue"].orEmpty(),
                    openingPrice = daily["OpeningPrice"].orEmpty(),
                    highestPrice = daily["HighestPrice"].orEmpty(),
                    lowestPrice = daily["LowestPrice"].orEmpty(),
                    closingPrice = daily["ClosingPrice"].orEmpty(),
                    change = daily["Change"].orEmpty(),
                    transaction = daily["Transaction"].orEmpty()
                ),
                valuation = valuationMap[code]?.let { data ->
                    StockValuation(
                        code = code,
                        name = data["Name"].orEmpty(),
                        peRatio = data["PEratio"].orEmpty(),
                        dividendYield = data["DividendYield"].orEmpty(),
                        pbRatio = data["PBratio"].orEmpty()
                    )
                },
                monthlyAverage = monthlyMap[code]?.let { data ->
                    StockMonthlyAverage(
                        code = code,
                        name = data["Name"].orEmpty(),
                        closingPrice = data["ClosingPrice"].orEmpty(),
                        monthlyAveragePrice = data["MonthlyAveragePrice"].orEmpty()
                    )
                }
            )
        }
    }
}

// 整合後的單一股票資料
data class StockInfo(
    val daily: StockDaily,
    val valuation: StockValuation?,
    val monthlyAverage: StockMonthlyAverage?
)