package com.example.feederku.views.profile.settings

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.feederku.ui.theme.creamBackground
import com.example.feederku.views.profile.settings.components.SettingsSectionHeader
import com.example.feederku.views.profile.settings.components.SettingsSwitchRow
import com.example.feederku.views.profile.settings.components.SettingsTopBar

@Composable
fun NotificationsScreen(
    onBackClick: () -> Unit
) {
    var pushNotifs by remember { mutableStateOf(true) }
    var emailNotifs by remember { mutableStateOf(true) }
    var donationAlerts by remember { mutableStateOf(true) }
    var chatMessages by remember { mutableStateOf(true) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(creamBackground)
    ) {
        SettingsTopBar(
            title = "Notifications",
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
                SettingsSectionHeader("NOTIFICATION PREFERENCES")
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    SettingsSwitchRow(
                        title = "Push Notifications",
                        checked = pushNotifs,
                        onCheckedChange = { pushNotifs = it }
                    )
                    SettingsSwitchRow(
                        title = "Email Notifications",
                        checked = emailNotifs,
                        onCheckedChange = { emailNotifs = it }
                    )
                    SettingsSwitchRow(
                        title = "Donation & Campaign Alerts",
                        checked = donationAlerts,
                        onCheckedChange = { donationAlerts = it }
                    )
                    SettingsSwitchRow(
                        title = "Chat & Community Messages",
                        checked = chatMessages,
                        onCheckedChange = { chatMessages = it }
                    )
                }
            }
        }
    }
}
