/*
 * Project Name : TW STOCK PRO
 * Developer    : Wesley Chiou
 * Created Date : 2026-12-24
 * Description  : UI Test
 *
 * Copyright (c) 2026 Wesley Chiou
 * All Rights Reserved.
 */
package com.wesley.twstock
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.assertIsDisplayed
import org.junit.Rule
import org.junit.Test

class StockListUiTest {

    @get:Rule
    val composeTestRule =
        createAndroidComposeRule<MainActivity>()

    @Test
    fun stockListTitle_isDisplayed() {
        composeTestRule
            .onNodeWithText("TW STOCK PRO")
            .assertIsDisplayed()
    }

    @Test
    fun sortButton_click_opensSortSheet() {
        composeTestRule
            .onNodeWithText("☷")
            .performClick()

        composeTestRule
            .onNodeWithText("排序方式")
            .assertIsDisplayed()
    }


}