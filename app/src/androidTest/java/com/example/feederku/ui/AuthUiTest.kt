package com.example.feederku.ui

import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.example.feederku.views.auth.LoginScreen
import com.example.feederku.views.auth.model.AuthUiState
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class AuthUiTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    @Test
    fun testLoginScreenRenders() {
        composeTestRule.setContent {
            LoginScreen(
                uiState = AuthUiState(),
                onEmailChange = {},
                onPasswordChange = {},
                onLoginClick = {},
                onBackClick = {},
                onSignUpClick = {},
                onForgotPasswordClick = {},
                onGoogleClick = {}
            )
        }
        composeTestRule.onNodeWithText("Login").assertExists()
    }
}
