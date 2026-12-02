package com.example.feederku.views.profile.components

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.feederku.ui.theme.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProfileTabs(
    selectedTab: Int,
    onTabSelected: (Int) -> Unit,
    modifier: Modifier = Modifier
){
    val tabs = listOf(
        "Feeding History",
        "Donation History"
    )

    Column(
        modifier = modifier
            .fillMaxWidth()
    ) {
        PrimaryTabRow(
            selectedTabIndex = selectedTab,
            containerColor = ColorFogCream,
            contentColor = textBrown,
            indicator = {
                TabRowDefaults.PrimaryIndicator(
                    modifier = Modifier.tabIndicatorOffset(selectedTab),
                    color = buttonGreen,
                    height = 3.dp
                )
            },
            divider = {
                HorizontalDivider(color = textBrown.copy(alpha = 0.2f), thickness = 1.dp)
            }
        ){
            tabs.forEachIndexed { index, title ->
                Tab(
                    selected = selectedTab == index,
                    onClick = {
                        onTabSelected(index)
                    },
                    text = {
                        Text(
                            text = title,
                            fontWeight = if (selectedTab == index) FontWeight.Bold else FontWeight.Normal,
                            color = if (selectedTab == index) greenDark else textBrown.copy(alpha = 0.7f),
                            fontFamily = DMSans
                        )
                    }
                )
            }
        }

        Spacer(
            modifier = Modifier
                .height(12.dp)
        )
    }
}
