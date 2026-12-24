
/*
 * Project Name : TW STOCK PRO
 * Developer    : Wesley Chiou
 * Created Date : 2026-12-24
 * Description  : Unit tests for stock formatting utilities
 *
 * Copyright (c) 2026 Wesley Chiou
 * All Rights Reserved.
 */

package com.wesley.twstock

import org.junit.Assert.assertEquals
import org.junit.Test

class StockFormatUtilsTest {

    @Test
    fun formatNumber_addsThousandsSeparator() {
        val result = formatNumber("1234567")

        assertEquals("1,234,567", result)
    }

    @Test
    fun formatMoney_addsCurrencyAndThousandsSeparator() {
        val result = formatMoney("1234567")

        assertEquals("NT$ 1,234,567", result)
    }
}
