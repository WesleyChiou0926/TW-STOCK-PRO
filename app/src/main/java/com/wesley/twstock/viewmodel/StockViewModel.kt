/*
 * Project Name : TW STOCK PRO
 * Developer    : Wesley Chiou
 * Created Date : 2026-12-23
 * Description  : Stock data and sorting state management
 *
 * Copyright (c) 2026 Wesley Chiou
 * All Rights Reserved.
 */

package com.wesley.twstock.viewmodel

import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.runtime.remember
import androidx.compose.runtime.mutableStateOf
import com.wesley.twstock.viewmodel.StockSortType
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.wesley.twstock.data.repository.StockInfo
import com.wesley.twstock.data.repository.StockRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

enum class StockSortType {
    CODE_ASC,
    CODE_DESC,
    PRICE_ASC,
    PRICE_DESC
}

class StockViewModel : ViewModel() {

    private val repository = StockRepository()

    private val _stocks = MutableStateFlow<List<StockInfo>>(emptyList())
    val stocks: StateFlow<List<StockInfo>> = _stocks.asStateFlow()

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading.asStateFlow()

    private val _errorMessage = MutableStateFlow<String?>(null)
    val errorMessage: StateFlow<String?> = _errorMessage.asStateFlow()

    private val _sortType = MutableStateFlow(StockSortType.CODE_ASC)
    val sortType: StateFlow<StockSortType> = _sortType.asStateFlow()

    init {
        loadStocks()
    }

    fun loadStocks() {
        viewModelScope.launch {
            _isLoading.value = true
            _errorMessage.value = null

            try {
                val result = repository.getAllStocks()
                _stocks.value = sortStocks(result)

            } catch (e: Exception) {
                _errorMessage.value = e.message ?: "取得股票資料失敗"

            } finally {
                _isLoading.value = false
            }
        }
    }

    fun setSortType(type: StockSortType) {
        _sortType.value = type
        _stocks.value = sortStocks(_stocks.value)
    }

    private fun sortStocks(data: List<StockInfo>): List<StockInfo> {

        return when (_sortType.value) {

            StockSortType.CODE_ASC ->
                data.sortedBy { it.daily.code }

            StockSortType.CODE_DESC ->
                data.sortedByDescending { it.daily.code }

            StockSortType.PRICE_ASC ->
                data.sortedBy {
                    it.daily.closingPrice.toDoubleOrNull() ?: 0.0
                }

            StockSortType.PRICE_DESC ->
                data.sortedByDescending {
                    it.daily.closingPrice.toDoubleOrNull() ?: 0.0
                }
        }
    }
}