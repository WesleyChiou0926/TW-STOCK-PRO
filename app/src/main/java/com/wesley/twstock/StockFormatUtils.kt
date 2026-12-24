
/*
 * Project Name : TW STOCK PRO
 * Developer    : Wesley Chiou
 * Created Date : 2026-12-24
 * Description  : Stock number and money formatting utilities
 *
 * Copyright (c) 2026 Wesley Chiou
 * All Rights Reserved.
 */

package com.wesley.twstock

import java.text.DecimalFormat
import java.text.DecimalFormatSymbols
import java.util.Locale

internal fun formatNumber(value: String): String {

    val number = value
        .replace(",", "")
        .trim()
        .toLongOrNull()

    return number?.let {
        "%,d".format(Locale.US, it)
    } ?: value.ifBlank { "暫無資料" }
}

internal fun formatMoney(value: String): String {

    val amount = value
        .replace(",", "")
        .trim()
        .toBigDecimalOrNull()

    if (amount == null) {
        return value.ifBlank { "暫無資料" }
    }

    val formatter = DecimalFormat(
        "#,##0",
        DecimalFormatSymbols(Locale.US)
    )

    return "NT$ ${formatter.format(amount)}"
}
