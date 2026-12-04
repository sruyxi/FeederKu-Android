package com.example.feederku.views.profile.settings

import android.widget.Toast
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Share
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.feederku.R
import com.example.feederku.ui.theme.DMSans
import com.example.feederku.ui.theme.buttonGreen
import com.example.feederku.ui.theme.creamBackground
import com.example.feederku.ui.theme.textBrown
import com.example.feederku.views.profile.settings.components.SettingsRow
import com.example.feederku.views.profile.settings.components.SettingsSectionHeader
import com.example.feederku.views.profile.settings.components.SettingsTopBar

@Composable
fun AboutScreen(
    onBackClick: () -> Unit
) {
    val context = LocalContext.current

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(creamBackground)
    ) {
        SettingsTopBar(
            title = "About Feederku",
            onBackClick = onBackClick
        )

        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(20.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Spacer(Modifier.height(12.dp))
            Image(
                painter = painterResource(R.drawable.profile_circle),
                contentDescription = "Logo",
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .size(100.dp)
                    .border(2.dp, buttonGreen, CircleShape)
                    .clip(CircleShape)
            )

            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text(
                    text = "Feederku",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold,
                    color = textBrown,
                    fontFamily = DMSans
                )
                Text(
                    text = "Version 3.4.1 Build 2409",
                    fontSize = 13.sp,
                    color = textBrown.copy(alpha = 0.6f),
                    fontFamily = DMSans
                )
            }

            Spacer(Modifier.height(8.dp))

            Column(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                SettingsSectionHeader("APP INFO")
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    SettingsRow(
                        title = "Version",
                        value = "3.4.1",
                        onClick = {
                            Toast.makeText(context, "FeederKu v3.4.1 (Latest)", Toast.LENGTH_SHORT).show()
                        }
                    )
                    SettingsRow(
                        title = "Release Date",
                        value = "Sep 20, 26",
                        onClick = {
                            Toast.makeText(context, "Released September 20, 2026", Toast.LENGTH_SHORT).show()
                        }
                    )
                }

                Spacer(Modifier.height(4.dp))
                SettingsSectionHeader("SOCIAL")
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    SettingsRow(
                        title = "Follow on X",
                        icon = Icons.Default.Share,
                        onClick = {
                            Toast.makeText(context, "Opening @feederku on X", Toast.LENGTH_SHORT).show()
                        }
                    )
                    SettingsRow(
                        title = "Follow on Instagram",
                        icon = Icons.Default.Share,
                        onClick = {
                            Toast.makeText(context, "Opening @feederku_official on Instagram", Toast.LENGTH_SHORT).show()
                        }
                    )
                }
            }
        }
    }
}
