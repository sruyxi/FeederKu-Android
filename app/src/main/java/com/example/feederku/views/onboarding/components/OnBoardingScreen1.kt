package com.example.feederku.views.onboarding.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.feederku.R
import com.example.feederku.ui.theme.DMSans
import com.example.feederku.ui.theme.FeederkuTheme
import com.example.feederku.ui.theme.boxFitur
import com.example.feederku.ui.theme.boxIcon
import com.example.feederku.ui.theme.creamBackground
import com.example.feederku.ui.theme.skipOnclick
import com.example.feederku.ui.theme.textBrown
import com.example.feederku.views.onboarding.model.fiturFeeder

@Composable
fun OnBoardingScreen1 (
    onSkip: () -> Unit,
    modifier: Modifier = Modifier,
){
    Column(
        modifier = modifier
            .fillMaxSize()
            .background(creamBackground)
            .verticalScroll(rememberScrollState()),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // Cat Photo Header
        Image(
            painter = painterResource(id = R.drawable.foto_kucing),
            contentDescription = null,
            modifier = Modifier
                .fillMaxWidth()
                .height(240.dp),
            contentScale = ContentScale.Crop
        )

        // Content
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp, vertical = 16.dp),
            verticalArrangement = Arrangement.Top,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
            ) {
                Text(
                    text = "Feederku",
                    fontSize = 32.sp,
                    fontWeight = FontWeight.ExtraBold,
                    fontFamily = DMSans,
                    color = textBrown,
                    modifier = Modifier.align(Alignment.Center)
                )
                Text(
                    text = "Skip",
                    fontSize = 12.sp,
                    fontFamily = DMSans,
                    fontWeight = FontWeight.ExtraBold,
                    color = skipOnclick,
                    textDecoration = TextDecoration.Underline,
                    modifier = Modifier
                        .align(Alignment.TopEnd)
                        .padding(end = 4.dp)
                        .clickable(onClick = onSkip)
                )
            }

            Text(
                text = "Help Stray Cats Around You!",
                fontSize = 14.sp,
                fontWeight = FontWeight.Bold,
                fontFamily = DMSans,
                color = textBrown,
                modifier = Modifier.padding(top = 6.dp)
            )

            Spacer(Modifier.height(16.dp))

            Column(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(8.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                fiturFeeder.forEach { fitur ->
                    fiturCard(
                        iconRes = fitur.resId,
                        title = fitur.nama,
                        description = fitur.desc
                    )
                }
            }
        }
    }
}

@Composable
private fun fiturCard(
    iconRes: Int,
    title: String,
    description: String,
    modifier: Modifier = Modifier
){
    Card(
        modifier = Modifier
            .fillMaxWidth(0.95f)
            .padding(2.dp),
        colors = CardDefaults.cardColors(
            containerColor = boxFitur
        )
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .background(
                        color = boxIcon,
                        shape = RoundedCornerShape(16.dp)
                    )
                    .padding(8.dp),
                contentAlignment = Alignment.Center
            ) {
                Image(
                    painter = painterResource(id = iconRes),
                    contentDescription = null,
                    modifier = Modifier
                        .width(22.dp)
                        .height(22.dp)
                )
            }
            Column(
                modifier = Modifier.padding(start = 16.dp)
            ) {
                Text(
                    text = title,
                    fontFamily = FontFamily.Default,
                    fontWeight = FontWeight.Bold,
                    fontSize = 14.sp,
                    color = textBrown
                )
                Spacer(modifier = Modifier.height(2.dp))
                Text(
                    text = description,
                    fontFamily = FontFamily.Default,
                    color = textBrown,
                    style = TextStyle(fontSize = 10.sp)
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun OnBoarding1Preview() {
    FeederkuTheme {
        OnBoardingScreen1(onSkip = {})
    }
}
