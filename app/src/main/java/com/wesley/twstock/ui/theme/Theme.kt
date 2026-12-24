/*
 * Project Name : TW STOCK PRO
 * Developer    : Wesley Chiou
 * Created Date : 2026-12-23
 * Description  : Application theme configuration
 *
 * Copyright (c) 2026 Wesley Chiou
 * All Rights Reserved.
 */

package com.wesley.twstock.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable

private val StockDarkColorScheme = darkColorScheme(

    primary = BrandBlue,
    onPrimary = AppBackground,

    secondary = StockRise,
    onSecondary = AppBackground,

    background = AppBackground,
    onBackground = TextPrimary,

    surface = CardBackground,
    onSurface = TextPrimary,

    surfaceVariant = DividerColor,
    onSurfaceVariant = TextSecondary,

    outline = DividerColor
)

@Composable
fun TaiwanStockTheme(
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = StockDarkColorScheme,
        typography = Typography,
        content = content
    )
}