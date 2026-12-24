# TW STOCK PRO

Taiwan Stock Market Android Application

使用 Kotlin 與 Jetpack Compose 開發的台灣股票行情查詢 App，採用 MVVM 架構，透過 TWSE OpenAPI 取得股票交易及估值資料。

## Features

- 股票每日行情查詢
- 開盤價、最高價、最低價、收盤價及成交資訊
- 本益比（PER）、殖利率及股價淨值比（PBR）
- 股票月平均收盤價
- 股票代號及股價排序
- 漲跌顏色提示
- 深色主題及橫向畫面支援

## Tech Stack

- Kotlin
- Jetpack Compose
- MVVM Architecture
- Retrofit
- Gson
- OkHttp
- Kotlin Coroutines
- Android ViewModel

## Data Source

Taiwan Stock Exchange OpenAPI (TWSE)

- [Daily Stock Trading Information](https://openapi.twse.com.tw/v1/exchangeReport/STOCK_DAY_ALL)
- [Stock Valuation Information](https://openapi.twse.com.tw/v1/exchangeReport/BWIBBU_ALL)
- [Monthly Average Price](https://openapi.twse.com.tw/v1/exchangeReport/STOCK_DAY_AVG_ALL)

## Testing

- Unit Tests: 2 passed
- Android UI Tests: 2 passed

## Demo

YouTube: [Unlisted Demo Video]

## Developer

Wesley Chiou

2026/12/24