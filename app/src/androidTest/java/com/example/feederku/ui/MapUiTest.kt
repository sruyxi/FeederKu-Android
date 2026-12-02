package com.example.feederku.ui

import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.example.feederku.views.map.pages.MapScreen
import com.example.feederku.views.map.MapViewModel
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class MapUiTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    @Test
    fun testMapScreenRenders() {
        composeTestRule.setContent {
            MapScreen(
                viewModel = MapViewModel(),
                onNavigateToHome = {},
                onNavigateToDonation = {},
                onNavigateToChat = {}
            )
        }
        composeTestRule.onNodeWithText("Search for location...").assertExists()
    }
}
