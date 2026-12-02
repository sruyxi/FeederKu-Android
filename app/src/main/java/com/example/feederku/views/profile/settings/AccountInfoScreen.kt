package com.example.feederku.views.profile.settings

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.example.feederku.R
import com.example.feederku.ui.theme.DMSans
import com.example.feederku.ui.theme.boxFitur
import com.example.feederku.ui.theme.creamBackground
import com.example.feederku.ui.theme.headerFooter
import com.example.feederku.ui.theme.textBrown
import com.example.feederku.views.profile.data.ProfileRepository
import com.example.feederku.views.profile.settings.components.SettingsSectionHeader
import com.example.feederku.views.profile.settings.components.SettingsTopBar
import com.google.firebase.auth.FirebaseAuth

@Composable
fun AccountInfoScreen(
    onBackClick: () -> Unit
) {
    val currentUser = FirebaseAuth.getInstance().currentUser
    val profileUser = ProfileRepository.currentUser.collectAsState().value

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(creamBackground)
    ) {
        SettingsTopBar(
            title = "Account Information",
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
            Spacer(Modifier.height(8.dp))
            if (profileUser.profileUri != null) {
                AsyncImage(
                    model = profileUser.profileUri,
                    contentDescription = "Profile Photo",
                    contentScale = ContentScale.Crop,
                    modifier = Modifier
                        .size(100.dp)
                        .border(BorderStroke(3.dp, headerFooter), CircleShape)
                        .padding(4.dp)
                        .clip(CircleShape)
                )
            } else {
                Image(
                    painter = painterResource(R.drawable.profile_circle),
                    contentDescription = "Profile Photo",
                    contentScale = ContentScale.Crop,
                    modifier = Modifier
                        .size(100.dp)
                        .border(BorderStroke(3.dp, headerFooter), CircleShape)
                        .padding(4.dp)
                        .clip(CircleShape)
                )
            }

            Spacer(Modifier.height(8.dp))

            Column(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                SettingsSectionHeader("PERSONAL INFO")
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = boxFitur)
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        InfoRow(label = "Full Name", value = profileUser.name)
                        InfoRow(label = "Username", value = profileUser.username)
                        InfoRow(label = "Email", value = currentUser?.email ?: "sarahlovecats@gmail.com")
                        InfoRow(label = "Birthday", value = "20 September 2002")
                    }
                }

                Spacer(Modifier.height(4.dp))
                SettingsSectionHeader("BIO")
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = boxFitur)
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp)
                    ) {
                        Text(
                            text = profileUser.bio.ifBlank { "Animal lover | Jakarta stray feeder since 2023 🐾" },
                            fontSize = 14.sp,
                            color = textBrown,
                            fontFamily = DMSans
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun InfoRow(label: String, value: String) {
    Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
        Text(
            text = label,
            fontSize = 12.sp,
            color = textBrown.copy(alpha = 0.6f),
            fontFamily = DMSans
        )
        Text(
            text = value,
            fontSize = 15.sp,
            fontWeight = FontWeight.Bold,
            color = textBrown,
            fontFamily = DMSans
        )
    }
}
