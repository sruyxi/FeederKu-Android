package com.example.feederku.views.profile.settings

import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CameraAlt
import androidx.compose.material.icons.filled.Check
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.example.feederku.R
import com.example.feederku.ui.theme.DMSans
import com.example.feederku.ui.theme.boxFitur
import com.example.feederku.ui.theme.buttonGreen
import com.example.feederku.ui.theme.creamBackground
import com.example.feederku.ui.theme.textBrown
import com.example.feederku.views.components.InputField
import com.example.feederku.views.profile.data.ProfileRepository
import com.example.feederku.views.profile.settings.components.SettingsTopBar
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.userProfileChangeRequest
import kotlinx.coroutines.launch
import kotlinx.coroutines.tasks.await

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EditProfileScreen(
    onBackClick: () -> Unit,
    onSaveClick: () -> Unit
) {
    val currentUser = FirebaseAuth.getInstance().currentUser
    val profileUser = ProfileRepository.currentUser.collectAsState().value

    var fullName by remember { mutableStateOf(profileUser.name.ifBlank { currentUser?.displayName ?: "Sarah Anderson" }) }
    var username by remember { mutableStateOf(profileUser.username.ifBlank { currentUser?.email?.substringBefore("@") ?: "sarahfeeder" }) }
    val email = currentUser?.email ?: "sarah@example.com"
    var bio by remember { mutableStateOf(profileUser.bio.ifBlank { "Animal lover | Jakarta stray feeder since 2023 🐾" }) }
    var phone by remember { mutableStateOf(profileUser.phone) }
    var primaryArea by remember { mutableStateOf(profileUser.primaryArea) }
    var profileUri by remember { mutableStateOf<Uri?>(profileUser.profileUri) }
    var expandedArea by remember { mutableStateOf(false) }

    val countries = listOf(
        "Indonesia (All Countries)",
        "Singapore",
        "Malaysia",
        "United States",
        "Australia",
        "Japan",
        "United Kingdom",
        "Canada",
        "Germany",
        "France",
        "India",
        "China",
        "Brazil",
        "South Korea",
        "Thailand",
        "Philippines",
        "Vietnam",
        "Netherlands",
        "Italy",
        "Spain",
        "New Zealand",
        "Saudi Arabia",
        "United Arab Emirates",
        "Egypt",
        "South Africa",
        "Argentina",
        "Mexico",
        "Global / Worldwide"
    )

    val galleryLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.GetContent()
    ) { uri ->
        if (uri != null) {
            profileUri = uri
        }
    }

    val scope = rememberCoroutineScope()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(creamBackground)
    ) {
        SettingsTopBar(
            title = "Edit Profile",
            onBackClick = onBackClick,
            actions = {
                Button(
                    onClick = {
                        scope.launch {
                            try {
                                val profileUpdates = userProfileChangeRequest {
                                    displayName = fullName
                                }
                                currentUser?.updateProfile(profileUpdates)?.await()
                            } catch (_: Exception) {}

                            ProfileRepository.updateUser(
                                name = fullName,
                                username = username,
                                bio = bio,
                                phone = phone,
                                primaryArea = primaryArea,
                                profileUri = profileUri
                            )
                            onSaveClick()
                        }
                    },
                    modifier = Modifier.height(36.dp),
                    shape = RoundedCornerShape(18.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = buttonGreen),
                    contentPadding = PaddingValues(horizontal = 16.dp, vertical = 0.dp)
                ) {
                    Text(
                        text = "Save",
                        color = Color.White,
                        fontSize = 13.sp,
                        fontWeight = FontWeight.Bold,
                        fontFamily = DMSans
                    )
                }
            }
        )

        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .imePadding()
                .navigationBarsPadding()
                .padding(20.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Box(
                contentAlignment = Alignment.BottomEnd,
                modifier = Modifier.clickable { galleryLauncher.launch("image/*") }
            ) {
                if (profileUri != null) {
                    AsyncImage(
                        model = profileUri,
                        contentDescription = "Profile Photo",
                        contentScale = ContentScale.Crop,
                        modifier = Modifier
                            .size(90.dp)
                            .border(2.dp, buttonGreen, CircleShape)
                            .clip(CircleShape)
                    )
                } else {
                    Image(
                        painter = painterResource(R.drawable.profile_circle),
                        contentDescription = "Profile Photo",
                        contentScale = ContentScale.Crop,
                        modifier = Modifier
                            .size(90.dp)
                            .border(2.dp, buttonGreen, CircleShape)
                            .clip(CircleShape)
                    )
                }
                Box(
                    modifier = Modifier
                        .size(28.dp)
                        .background(buttonGreen, CircleShape)
                        .border(2.dp, Color.White, CircleShape),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Default.CameraAlt,
                        contentDescription = "Change Photo",
                        tint = Color.White,
                        modifier = Modifier.size(14.dp)
                    )
                }
            }

            Text(
                text = "Change Profile Photo",
                fontSize = 13.sp,
                fontWeight = FontWeight.Bold,
                color = buttonGreen,
                fontFamily = DMSans,
                modifier = Modifier.clickable { galleryLauncher.launch("image/*") }
            )

            Spacer(Modifier.height(4.dp))

            Column(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                InputField(
                    label = "Full Name",
                    value = fullName,
                    onValueChange = { fullName = it },
                    placeholder = ""
                )
                InputField(
                    label = "Username",
                    value = username,
                    onValueChange = { username = it },
                    placeholder = ""
                )

                // Email Read-only matching Auth
                Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    Text(
                        text = "Email Address (Verified & Locked)",
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Bold,
                        color = textBrown,
                        fontFamily = DMSans
                    )
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(12.dp))
                            .background(boxFitur)
                            .padding(horizontal = 16.dp, vertical = 14.dp)
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text(
                                text = email,
                                fontSize = 14.sp,
                                color = textBrown,
                                fontFamily = DMSans
                            )
                            Icon(
                                imageVector = Icons.Default.Check,
                                contentDescription = "Verified",
                                tint = buttonGreen,
                                modifier = Modifier.size(20.dp)
                            )
                        }
                    }
                }

                InputField(
                    label = "Bio",
                    value = bio,
                    onValueChange = { bio = it },
                    placeholder = ""
                )
                InputField(
                    label = "Phone Number (Add Phone Number)",
                    value = phone,
                    onValueChange = { phone = it },
                    placeholder = "+62 812-...",
                    keyboardType = KeyboardType.Phone
                )

                // Primary Area dropdown for all countries
                Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    Text(
                        text = "Primary Area (All Countries / Regions)",
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Bold,
                        color = textBrown,
                        fontFamily = DMSans
                    )
                    ExposedDropdownMenuBox(
                        expanded = expandedArea,
                        onExpandedChange = { expandedArea = !expandedArea }
                    ) {
                        OutlinedTextField(
                            value = primaryArea,
                            onValueChange = {},
                            readOnly = true,
                            trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = expandedArea) },
                            modifier = Modifier
                                .fillMaxWidth()
                                .menuAnchor(),
                            shape = RoundedCornerShape(12.dp),
                            colors = OutlinedTextFieldDefaults.colors(
                                focusedBorderColor = buttonGreen,
                                unfocusedBorderColor = Color.Transparent,
                                focusedContainerColor = boxFitur,
                                unfocusedContainerColor = boxFitur,
                                focusedTextColor = textBrown,
                                unfocusedTextColor = textBrown
                            )
                        )
                        ExposedDropdownMenu(
                            expanded = expandedArea,
                            onDismissRequest = { expandedArea = false },
                            modifier = Modifier.heightIn(max = 250.dp)
                        ) {
                            countries.forEach { country ->
                                DropdownMenuItem(
                                    text = { Text(country, color = textBrown, fontFamily = DMSans) },
                                    onClick = {
                                        primaryArea = country
                                        expandedArea = false
                                    }
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}
