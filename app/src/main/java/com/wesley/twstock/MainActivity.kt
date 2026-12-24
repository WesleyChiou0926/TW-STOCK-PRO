/*
 * Project Name : TW STOCK PRO
 * Developer    : Wesley Chiou
 * Created Date : 2026-12-23
 * Last Updated : 2026-12-23
 * Description  : Main activity and application entry point
 *
 * Copyright (c) 2026 Wesley Chiou
 * All Rights Reserved.
 */
package com.wesley.twstock

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.lifecycle.viewmodel.compose.viewModel
import com.wesley.twstock.ui.screen.StockListScreen
import com.wesley.twstock.ui.theme.TaiwanStockTheme
import com.wesley.twstock.viewmodel.StockViewModel

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        enableEdgeToEdge()

        setContent {
            TaiwanStockTheme {

                val stockViewModel: StockViewModel = viewModel()

                StockListScreen(
                    viewModel = stockViewModel
                )
            }
        }
    }
}