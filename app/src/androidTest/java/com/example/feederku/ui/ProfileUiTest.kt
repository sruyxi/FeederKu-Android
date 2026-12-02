package com.example.feederku.ui

import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.example.feederku.views.profile.ProfileScreen
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class ProfileUiTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    @Test
    fun testProfileScreenRenders() {
        composeTestRule.setContent {
            ProfileScreen(
                onBackClick = {},
                onSettingsClick = {}
            )
        }
        composeTestRule.onNodeWithText("My Profile").assertExists()
        composeTestRule.onNodeWithText("Feeding History").assertExists()
        composeTestRule.onNodeWithText("Donation History").assertExists()
    }
}
