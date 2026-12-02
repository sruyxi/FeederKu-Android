package com.example.feederku.ui

import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.example.feederku.views.donation.DonationScreen
import com.example.feederku.views.donation.DonationUiState
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class DonationUiTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    @Test
    fun testDonationScreenRenders() {
        composeTestRule.setContent {
            DonationScreen(
                uiState = DonationUiState(),
                onSearchQueryChange = {},
                onCategorySelect = {},
                onCampaignClick = {},
                onRegisterClick = {},
                onHomeClick = {},
                onMapClick = {},
                onChatClick = {}
            )
        }
        composeTestRule.onNodeWithText("Donation Campaigns").assertExists()
        composeTestRule.onNodeWithText("Medical").assertExists()
        composeTestRule.onNodeWithText("Rescue").assertExists()
    }
}
