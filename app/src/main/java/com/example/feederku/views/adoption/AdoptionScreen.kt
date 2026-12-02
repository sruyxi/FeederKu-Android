package com.example.feederku.views.adoption

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Pets
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.feederku.ui.theme.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AdoptionScreen(
    onBackClick: () -> Unit,
    modifier: Modifier = Modifier,
    viewModel: AdoptionViewModel = androidx.lifecycle.viewmodel.compose.viewModel()
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    Scaffold(
        modifier = modifier,
        topBar = {
            TopAppBar(
                title = { Text("Stray Cat Adoption & Foster", fontWeight = FontWeight.Bold, color = Color.White) },
                navigationIcon = {
                    IconButton(onClick = onBackClick) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back", tint = Color.White)
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = headerFooter)
            )
        },
        containerColor = ColorFogCream
    ) { padding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
        ) {
            if (uiState.isLoading) {
                CircularProgressIndicator(modifier = Modifier.align(Alignment.Center), color = buttonGreen)
            } else {
                LazyColumn(
                    modifier = Modifier.fillMaxSize().padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    item {
                        Text(
                            text = "Powered by Supabase PostgreSQL Database",
                            fontSize = 11.sp,
                            color = textBrown.copy(alpha = 0.6f),
                            fontFamily = DMSans
                        )
                    }
                    items(uiState.cats) { cat ->
                        Surface(
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(16.dp),
                            color = ColorLinenWarm,
                            shadowElevation = 2.dp
                        ) {
                            Row(
                                modifier = Modifier.padding(16.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(16.dp)
                            ) {
                                Box(
                                    modifier = Modifier
                                        .size(60.dp)
                                        .clip(RoundedCornerShape(12.dp))
                                        .background(buttonGreen.copy(alpha = 0.2f)),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Icon(Icons.Default.Pets, contentDescription = null, tint = greenDark, modifier = Modifier.size(30.dp))
                                }
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(text = cat.catName, fontWeight = FontWeight.Bold, fontSize = 16.sp, color = textBrown, fontFamily = DMSans)
                                    Text(text = "${cat.breed} • ${cat.age}", fontSize = 12.sp, color = textBrown.copy(alpha = 0.8f), fontFamily = DMSans)
                                    Spacer(Modifier.height(4.dp))
                                    Surface(
                                        shape = RoundedCornerShape(6.dp),
                                        color = buttonGreen.copy(alpha = 0.15f)
                                    ) {
                                        Text(
                                            text = cat.healthStatus,
                                            fontSize = 10.sp,
                                            color = greenDark,
                                            fontWeight = FontWeight.Bold,
                                            modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                                        )
                                    }
                                    Spacer(Modifier.height(4.dp))
                                    Text(text = "📍 ${cat.shelterLocation}", fontSize = 11.sp, color = textBrown.copy(alpha = 0.6f), fontFamily = DMSans)
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}
