/*
 * Project Name : TW STOCK PRO
 * Developer    : Wesley Chiou
 * Created Date : 2026-12-23
 * Description  : Stock list screen and valuation dialog UI
 *
 * Copyright (c) 2026 Wesley Chiou
 * All Rights Reserved.
 */package com.wesley.twstock.ui.screen
import com.wesley.twstock.formatMoney
import com.wesley.twstock.formatNumber
import androidx.compose.runtime.getValue
import androidx.compose.animation.animateContentSize
import com.wesley.twstock.viewmodel.StockSortType
import androidx.compose.runtime.remember
import androidx.compose.runtime.mutableStateOf
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.wesley.twstock.data.repository.StockInfo
import com.wesley.twstock.ui.theme.*
import com.wesley.twstock.viewmodel.StockViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun StockListScreen(viewModel: StockViewModel) {

    val stocks by viewModel.stocks.collectAsState()
    val isLoading by viewModel.isLoading.collectAsState()
    val errorMessage by viewModel.errorMessage.collectAsState()
    val sortType by viewModel.sortType.collectAsState()
    val configuration = LocalConfiguration.current

    val isLandscape =
        configuration.orientation ==
                android.content.res.Configuration.ORIENTATION_LANDSCAPE

    val showSortSheet = remember {
        mutableStateOf(false)
    }

    Scaffold(
        containerColor = AppBackground,
        topBar = {
            TopAppBar(
                title = {
                    Column {
                        Text(
                            "TW STOCK PRO",
                            color = TextPrimary,
                            fontWeight = FontWeight.Bold,
                            fontSize = 20.sp
                        )
                        Text(
                            "TAIWAN STOCK MARKET",
                            color = TextSecondary,
                            fontSize = 10.sp
                        )
                    }
                },
                actions = {
                    IconButton(
                        onClick = {
                            showSortSheet.value = true
                        }
                    ) {
                        Text(
                            text = "☷",
                            color = BrandBlue,
                            fontSize = 28.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = AppBackground
                )
            )
        }
    ) { paddingValues ->

        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(AppBackground)
                .padding(paddingValues)
        ) {

            when {

                isLoading -> {
                    CircularProgressIndicator(
                        modifier = Modifier.align(Alignment.Center),
                        color = BrandBlue
                    )
                }

                errorMessage != null -> {
                    Column(
                        modifier = Modifier.align(Alignment.Center),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(
                            "資料取得失敗",
                            color = StockRise
                        )

                        Text(
                            errorMessage ?: "",
                            color = TextSecondary
                        )

                        Button(onClick = {
                            viewModel.loadStocks()
                        }) {
                            Text("重新載入")
                        }
                    }
                }

                stocks.isEmpty() -> {
                    Text(
                        "目前沒有股票資料",
                        color = TextSecondary,
                        modifier = Modifier.align(Alignment.Center)
                    )
                }

                else -> {
                    LazyColumn(
                        modifier = Modifier.fillMaxSize(),
                        contentPadding = PaddingValues(16.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        items(
                            items = stocks,
                            key = { stock -> stock.daily.code }
                        ) { stock ->

                                    StockCard(stock = stock)
                            }
                    }
                    if (isLoading) {
                        CircularProgressIndicator(
                            modifier = Modifier.align(Alignment.TopCenter),
                            color = BrandBlue
                        )
                    }
                }
            }
        }
    }

    if (showSortSheet.value) {
        ModalBottomSheet(
            onDismissRequest = {
                showSortSheet.value = false
            },
            containerColor = CardBackground
        ) {
            if (showSortSheet.value) {

                ModalBottomSheet(
                    onDismissRequest = {
                        showSortSheet.value = false
                    },
                    containerColor = CardBackground,
                    contentColor = TextPrimary
                ) {

                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 24.dp)
                            .padding(top = 12.dp, bottom = 40.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {

                        Text(
                            text = "排序方式",
                            color = TextPrimary,
                            fontSize = 22.sp,
                            fontWeight = FontWeight.Bold
                        )

                        Text(
                            text = "選擇股票列表的排列方式",
                            color = TextSecondary,
                            fontSize = 13.sp
                        )

                        Spacer(modifier = Modifier.height(8.dp))

                        HorizontalDivider(color = DividerColor)

                        val options = listOf(
                            StockSortType.CODE_ASC to "股票代號升冪",
                            StockSortType.CODE_DESC to "股票代號降冪",
                            StockSortType.PRICE_ASC to "收盤價由低至高",
                            StockSortType.PRICE_DESC to "收盤價由高至低"
                        )

                        options.forEach { (type, title) ->

                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clickable {
                                        viewModel.setSortType(type)
                                        showSortSheet.value = false
                                    }
                                    .padding(vertical = 16.dp),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {

                                Text(
                                    text = title,
                                    color = TextPrimary,
                                    fontSize = 16.sp
                                )

                                if (sortType == type) {
                                    Text(
                                        text = "✓",
                                        color = BrandBlue,
                                        fontSize = 22.sp,
                                        fontWeight = FontWeight.Bold
                                    )
                                }
                            }

                            HorizontalDivider(
                                color = DividerColor.copy(alpha = 0.5f)
                            )
                        }
                    }
                }
            }
        }
    }
}

/*
 * Project Name : TW STOCK PRO
 * Developer    : Wesley Chiou
 * Created Date : 2026-12-23
 * Description  : Stock card UI and valuation dialog
 *
 * Copyright (c) 2026 Wesley Chiou
 * All Rights Reserved.
 */

@Composable
fun StockCard(
    stock: StockInfo,
    modifier: Modifier = Modifier
) {

    // 控制估值 Dialog 顯示
    val showDialog = remember { mutableStateOf(false) }

    val closing = stock.daily.closingPrice.toDoubleOrNull()
    val average = stock.monthlyAverage
        ?.monthlyAveragePrice
        ?.toDoubleOrNull()

    val priceChange = stock.daily.change.toDoubleOrNull()

    val changeColor = when {
        priceChange == null || priceChange == 0.0 -> TextSecondary
        priceChange > 0 -> StockRise
        else -> StockFall
    }

    val averageColor = when {
        closing == null || average == null -> TextSecondary
        closing > average -> StockRise
        closing < average -> StockFall
        else -> TextSecondary
    }

    Card(
        modifier = modifier
            .fillMaxWidth()
            .testTag("stock_card")
            .animateContentSize()
            .clickable {
                showDialog.value = true
            },
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = CardBackground
        ),
        elevation = CardDefaults.cardElevation(
            defaultElevation = 3.dp
        )
    ) {

        Column(
            modifier = Modifier.padding(16.dp)
        ) {

            // 1. 股票名稱、代號、收盤價及漲跌
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {

                Column(
                    modifier = Modifier.weight(1f)
                ) {
                    Text(
                        stock.daily.name,
                        color = TextPrimary,
                        fontSize = 17.sp,
                        fontWeight = FontWeight.Bold
                    )

                    Text(
                        stock.daily.code,
                        color = TextSecondary,
                        fontSize = 12.sp
                    )
                }

                Column(
                    horizontalAlignment = Alignment.End
                ) {
                    Text(
                        stock.daily.closingPrice,
                        color = changeColor,
                        fontSize = 22.sp,
                        fontWeight = FontWeight.Bold,
                        maxLines = 1
                    )

                    Text(
                        stock.daily.change,
                        color = changeColor,
                        fontSize = 13.sp,
                        maxLines = 1
                    )
                }
            }

            Spacer(modifier = Modifier.height(14.dp))

            HorizontalDivider(color = DividerColor)

            Spacer(modifier = Modifier.height(12.dp))

            // 2. 開盤、最高、最低
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                PriceInfo("開盤", stock.daily.openingPrice)
                PriceInfo("最高", stock.daily.highestPrice)
                PriceInfo("最低", stock.daily.lowestPrice)
            }

            Spacer(modifier = Modifier.height(12.dp))

            HorizontalDivider(color = DividerColor)

            Spacer(modifier = Modifier.height(12.dp))

            // 3. 月平均價及成交股數
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {

                Column {
                    Text(
                        "月平均價",
                        color = TextSecondary,
                        fontSize = 11.sp
                    )

                    Text(
                        stock.monthlyAverage
                            ?.monthlyAveragePrice ?: "暫無資料",
                        color = averageColor,
                        fontWeight = FontWeight.Bold
                    )
                }

                Column(
                    horizontalAlignment = Alignment.End
                ) {
                    Text(
                        "成交股數",
                        color = TextSecondary,
                        fontSize = 11.sp
                    )

                    Text(
                        formatNumber(stock.daily.tradeVolume),
                        color = TextPrimary,
                        fontSize = 13.sp
                    )
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            HorizontalDivider(color = DividerColor)

            Spacer(modifier = Modifier.height(12.dp))

            // 4. 成交金額及成交筆數
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {

                Column(
                    modifier = Modifier.weight(1f)
                ) {
                    Text(
                        "成交金額",
                        color = TextSecondary,
                        fontSize = 11.sp
                    )

                    Text(
                        text = formatMoney(stock.daily.tradeValue),
                        color = TextPrimary,
                        fontSize = 13.sp,
                        fontWeight = FontWeight.Medium,
                        maxLines = 1
                    )
                }

                Column(
                    modifier = Modifier.weight(1f),
                    horizontalAlignment = Alignment.End
                ) {
                    Text(
                        "成交筆數",
                        color = TextSecondary,
                        fontSize = 11.sp
                    )

                    Text(
                        formatNumber(stock.daily.transaction),
                        color = TextPrimary,
                        fontSize = 13.sp,
                        fontWeight = FontWeight.Medium,
                        maxLines = 1
                    )
                }
            }
        }
    }

    // 5. 股票估值 Dialog
    if (showDialog.value) {

        AlertDialog(
            onDismissRequest = {
                showDialog.value = false
            },

            containerColor = CardBackground,

            title = {
                Column {
                    Text(
                        "股票估值分析",
                        color = TextPrimary,
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold
                    )

                    Spacer(modifier = Modifier.height(4.dp))

                    Text(
                        "${stock.daily.name} · ${stock.daily.code}",
                        color = TextSecondary,
                        fontSize = 13.sp
                    )
                }
            },

            text = {
                Column(
                    modifier = Modifier.fillMaxWidth().animateContentSize()
                ) {

                    HorizontalDivider(color = DividerColor)

                    Spacer(modifier = Modifier.height(20.dp))

                    val valuation = stock.valuation

                    if (
                        valuation != null &&
                        (
                                valuation.peRatio.isNotBlank() ||
                                        valuation.dividendYield.isNotBlank() ||
                                        valuation.pbRatio.isNotBlank()
                                )
                    ) {

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            ValuationItem(
                                "本益比",
                                valuation.peRatio.ifBlank { "暫無資料" },
                                "PER"
                            )

                            ValuationItem(
                                "殖利率",
                                valuation.dividendYield.ifBlank { "暫無資料" },
                                "%"
                            )

                            ValuationItem(
                                "股價淨值比",
                                valuation.pbRatio.ifBlank { "暫無資料" },
                                "PBR"
                            )
                        }

                    } else {

                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 24.dp),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Text(
                                "暫無個股估值資料",
                                color = TextPrimary,
                                fontWeight = FontWeight.Bold,
                                fontSize = 16.sp
                            )

                            Spacer(modifier = Modifier.height(8.dp))

                            Text(
                                "此商品可能不適用上市個股估值資料",
                                color = TextSecondary,
                                fontSize = 12.sp
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(20.dp))

                    HorizontalDivider(color = DividerColor)

                    Spacer(modifier = Modifier.height(12.dp))

                    Text(
                        "VALUATION INFORMATION",
                        color = TextSecondary,
                        fontSize = 10.sp
                    )
                }
            },

            confirmButton = {
                TextButton(
                    onClick = {
                        showDialog.value = false
                    }
                ) {
                    Text(
                        "關閉",
                        color = BrandBlue,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        )
    }
}



@Composable
fun ValuationItem(
    title: String,
    value: String,
    unit: String
) {

    Column(
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Text(
            text = title,
            color = TextSecondary,
            fontSize = 12.sp
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = value,
            color = BrandBlue,
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold
        )

        Text(
            text = unit,
            color = TextSecondary,
            fontSize = 10.sp
        )
    }
}


@Composable
fun PriceInfo(label: String, value: String) {

    Column {
        Text(
            label,
            color = TextSecondary,
            fontSize = 11.sp
        )

        Text(
            value,
            color = TextPrimary,
            fontSize = 13.sp,
            fontWeight = FontWeight.Medium
        )
    }
}