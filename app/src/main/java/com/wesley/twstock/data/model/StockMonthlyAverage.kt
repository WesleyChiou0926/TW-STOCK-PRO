/*
 * Project Name : TW STOCK PRO
 * Developer    : Wesley Chiou
 * Created Date : 2026-12-23
 * Description：Monthly average stock price data model
 *
 * Copyright (c) 2026 Wesley Chiou
 * All Rights Reserved.
 */
package com.wesley.twstock.data.model

import com.google.gson.annotations.SerializedName

data class StockMonthlyAverage(

    @SerializedName("Code")
    val code: String = "",

    @SerializedName("Name")
    val name: String = "",

    @SerializedName("ClosingPrice")
    val closingPrice: String = "",

    @SerializedName("MonthlyAveragePrice")
    val monthlyAveragePrice: String = ""
)