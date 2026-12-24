/*
 * Project Name : TW STOCK PRO
 * Developer    : Wesley Chiou
 * Created Date : 2026-12-23
 * Description：Stock valuation data model
 *
 * Copyright (c) 2026 Wesley Chiou
 * All Rights Reserved.
 */
package com.wesley.twstock.data.model

import com.google.gson.annotations.SerializedName

data class StockValuation(

    @SerializedName("Code")
    val code: String = "",

    @SerializedName("Name")
    val name: String = "",

    @SerializedName("PEratio")
    val peRatio: String = "",

    @SerializedName("DividendYield")
    val dividendYield: String = "",

    @SerializedName("PBratio")
    val pbRatio: String = ""
)