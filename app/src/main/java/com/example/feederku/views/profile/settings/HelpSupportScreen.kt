package com.example.feederku.views.profile.settings

import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.BugReport
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Help
import androidx.compose.material.icons.filled.QuestionAnswer
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import com.example.feederku.ui.theme.creamBackground
import com.example.feederku.views.profile.settings.components.SettingsRow
import com.example.feederku.views.profile.settings.components.SettingsSectionHeader
import com.example.feederku.views.profile.settings.components.SettingsTopBar

@Composable
fun HelpSupportScreen(
    onBackClick: () -> Unit
) {
    val context = LocalContext.current

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(creamBackground)
    ) {
        SettingsTopBar(
            title = "Help & Support",
            onBackClick = onBackClick
        )

        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 20.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            item {
                Spacer(Modifier.height(8.dp))
                SettingsSectionHeader("CONTACT US")
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    SettingsRow(
                        title = "Email Support",
                        icon = Icons.Default.Email,
                        onClick = {
                            Toast.makeText(context, "Opening support@feederku.com", Toast.LENGTH_SHORT).show()
                        }
                    )
                    SettingsRow(
                        title = "Report Bug",
                        icon = Icons.Default.BugReport,
                        onClick = {
                            Toast.makeText(context, "Opening bug report form", Toast.LENGTH_SHORT).show()
                        }
                    )
                }
            }

            item {
                SettingsSectionHeader("RESOURCES")
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    SettingsRow(
                        title = "Help Center",
                        icon = Icons.Default.Help,
                        onClick = {
                            Toast.makeText(context, "Opening FeederKu Help Center", Toast.LENGTH_SHORT).show()
                        }
                    )
                }
            }

            item {
                SettingsSectionHeader("FREQUENTLY ASKED")
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    SettingsRow(
                        title = "How do i curate my news feed?",
                        icon = Icons.Default.QuestionAnswer,
                        onClick = {
                            Toast.makeText(context, "FAQ: Tap filter chips in Dashboard or Community", Toast.LENGTH_LONG).show()
                        }
                    )
                    SettingsRow(
                        title = "Can i share articles to social media?",
                        icon = Icons.Default.QuestionAnswer,
                        onClick = {
                            Toast.makeText(context, "FAQ: Yes, use the share button on any feed post", Toast.LENGTH_LONG).show()
                        }
                    )
                    SettingsRow(
                        title = "How do i report inaccurate content?",
                        icon = Icons.Default.QuestionAnswer,
                        onClick = {
                            Toast.makeText(context, "FAQ: Tap Report Bug or contact support@feederku.com", Toast.LENGTH_LONG).show()
                        }
                    )
                }
            }
        }
    }
}
