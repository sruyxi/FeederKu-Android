package com.example.feederku.ui

import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.example.feederku.views.livestream.screens.StartLiveScreen
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class LiveStreamUiTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    @Test
    fun testStartLiveScreenRenders() {
        composeTestRule.setContent {
            StartLiveScreen(
                onStartClick = { _, _, _ -> },
                onCancel = {}
            )
        }
        composeTestRule.onNodeWithText("Start Live Stream").assertExists()
    }
}
