/*
 * Project Name : TW STOCK PRO
 * Developer    : Wesley Chiou
 * Created Date : 2026-12-23
 * Description：Daily stock trading data model
 *
 * Copyright (c) 2026 Wesley Chiou
 * All Rights Reserved.
 */
package com.wesley.twstock.data.model

import com.google.gson.annotations.SerializedName

data class StockDaily(

    @SerializedName("Code")
    val code: String = "",

    @SerializedName("Name")
    val name: String = "",

    @SerializedName("TradeVolume")
    val tradeVolume: String = "",

    @SerializedName("TradeValue")
    val tradeValue: String = "",

    @SerializedName("OpeningPrice")
    val openingPrice: String = "",

    @SerializedName("HighestPrice")
    val highestPrice: String = "",

    @SerializedName("LowestPrice")
    val lowestPrice: String = "",

    @SerializedName("ClosingPrice")
    val closingPrice: String = "",

    @SerializedName("Change")
    val change: String = "",

    @SerializedName("Transaction")
    val transaction: String = ""
)