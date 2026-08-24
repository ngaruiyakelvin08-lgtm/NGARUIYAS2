package com.kelvin.ngaruiyas.ui.screens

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
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.ArrowBack
import androidx.compose.material.icons.automirrored.outlined.TrendingUp
import androidx.compose.material.icons.outlined.AutoAwesome
import androidx.compose.material.icons.outlined.Business
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.Language
import androidx.compose.material.icons.outlined.LocationOn
import androidx.compose.material.icons.outlined.Search
import androidx.compose.material.icons.outlined.Security
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.kelvin.ngaruiyas.ui.theme.NgaruiyasGold
import com.kelvin.ngaruiyas.ui.theme.NgaruiyasGreen
import com.kelvin.ngaruiyas.ui.theme.NgaruiyasIvory
import com.kelvin.ngaruiyas.ui.theme.NgaruiyasText
import com.kelvin.ngaruiyas.ui.theme.NgaruiyasTextSecondary

@Composable
fun MyJourneyScreen(
    navController: NavController
) {

    Scaffold(
        containerColor = NgaruiyasIvory,
        topBar = {

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(NgaruiyasIvory)
                    .padding(
                        horizontal = 14.dp,
                        vertical = 10.dp
                    ),
                verticalAlignment = Alignment.CenterVertically
            ) {

                IconButton(
                    onClick = {
                        navController.popBackStack()
                    }
                ) {

                    Icon(
                        imageVector = Icons.AutoMirrored.Outlined.ArrowBack,
                        contentDescription = "Back",
                        tint = NgaruiyasGreen
                    )
                }

                Column(
                    modifier = Modifier.weight(1f)
                ) {

                    Text(
                        text = "MY JOURNEY",
                        color = NgaruiyasGreen,
                        fontSize = 10.sp,
                        fontWeight = FontWeight.Bold,
                        letterSpacing = 1.4.sp
                    )

                    Text(
                        text = "Your future with NGA'RUIYA'S",
                        color = NgaruiyasText,
                        fontSize = 17.sp,
                        fontWeight = FontWeight.Bold
                    )
                }

                Icon(
                    imageVector = Icons.Outlined.Language,
                    contentDescription = "Language",
                    tint = NgaruiyasGreen,
                    modifier = Modifier
                        .padding(end = 8.dp)
                        .size(22.dp)
                )
            }
        }
    ) { innerPadding ->

        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .background(NgaruiyasIvory)
                .padding(innerPadding),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {

            // -----------------------------------------
            // HERO
            // -----------------------------------------

            item {

                Column(
                    modifier = Modifier
                        .padding(
                            horizontal = 20.dp,
                            vertical = 8.dp
                        )
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(25.dp))
                        .background(NgaruiyasGreen)
                        .padding(22.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {

                    Box(
                        modifier = Modifier
                            .size(76.dp)
                            .clip(CircleShape)
                            .background(
                                Color.White.copy(alpha = 0.12f)
                            ),
                        contentAlignment = Alignment.Center
                    ) {

                        Icon(
                            imageVector = Icons.Outlined.AutoAwesome,
                            contentDescription = "Vision",
                            tint = NgaruiyasGold,
                            modifier = Modifier.size(40.dp)
                        )
                    }

                    Spacer(
                        modifier = Modifier.height(14.dp)
                    )

                    Text(
                        text = "A VISION FOR TOMORROW",
                        color = NgaruiyasGold,
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold,
                        letterSpacing = 1.3.sp
                    )

                    Spacer(
                        modifier = Modifier.height(7.dp)
                    )

                    Text(
                        text = "Home is where the heart is.",
                        color = Color.White,
                        fontSize = 22.sp,
                        fontWeight = FontWeight.Bold
                    )

                    Spacer(
                        modifier = Modifier.height(5.dp)
                    )

                    Text(
                        text = "And your heart is always connected to home.",
                        color = Color.White.copy(alpha = 0.8f),
                        fontSize = 12.sp,
                        textAlign = androidx.compose.ui.text.style.TextAlign.Center
                    )
                }
            }

            // -----------------------------------------
            // JOURNEY STEPS
            // -----------------------------------------

            item {

                Column(
                    modifier = Modifier.padding(horizontal = 20.dp)
                ) {

                    Text(
                        text = "Your property journey",
                        color = NgaruiyasText,
                        fontSize = 19.sp,
                        fontWeight = FontWeight.Bold
                    )

                    Spacer(
                        modifier = Modifier.height(12.dp)
                    )

                    JourneyStep(
                        number = "01",
                        title = "Discovery",
                        description = "Explore curated properties and land opportunities that match your vision.",
                        icon = Icons.Outlined.Search
                    )

                    JourneyStep(
                        number = "02",
                        title = "Verification",
                        description = "Understand the background with our future property passport and verification pathways.",
                        icon = Icons.Outlined.Security
                    )

                    JourneyStep(
                        number = "03",
                        title = "Professional Network",
                        description = "Connect with trusted lawyers, surveyors and professionals to guide you.",
                        icon = Icons.Outlined.Business
                    )

                    JourneyStep(
                        number = "04",
                        title = "Acquisition",
                        description = "Move forward with confidence, knowing every step is structured and secure.",
                        icon = Icons.Outlined.Home
                    )
                }
            }

            // -----------------------------------------
            // DIASPORA VISION
            // -----------------------------------------

            item {

                Column(
                    modifier = Modifier
                        .padding(horizontal = 20.dp)
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(21.dp))
                        .background(Color.White)
                        .padding(20.dp)
                ) {

                    Row(
                        verticalAlignment = Alignment.CenterVertically
                    ) {

                        Box(
                            modifier = Modifier
                                .size(42.dp)
                                .clip(CircleShape)
                                .background(
                                    NgaruiyasGreen.copy(alpha = 0.08f)
                                ),
                            contentAlignment = Alignment.Center
                        ) {

                            Icon(
                                imageVector = Icons.Outlined.Language,
                                contentDescription = null,
                                tint = NgaruiyasGreen,
                                modifier = Modifier.size(22.dp)
                            )
                        }

                        Spacer(
                            modifier = Modifier.width(11.dp)
                        )

                        Column(
                            modifier = Modifier.weight(1f)
                        ) {

                            Text(
                                text = "FOR KENYANS EVERYWHERE",
                                color = NgaruiyasGreen,
                                fontSize = 9.sp,
                                fontWeight = FontWeight.Bold,
                                letterSpacing = 1.sp
                            )

                            Spacer(
                                modifier = Modifier.height(3.dp)
                            )

                            Text(
                                text = "Home should never feel too far away.",
                                color = NgaruiyasText,
                                fontSize = 14.sp,
                                fontWeight = FontWeight.Bold
                            )

                            Text(
                                text = "Connecting diaspora dreams with opportunities back home.",
                                color = NgaruiyasTextSecondary,
                                fontSize = 11.sp,
                                lineHeight = 16.sp
                            )
                        }
                    }
                }
            }

            // -----------------------------------------
            // FUTURE PLANS
            // -----------------------------------------

            item {

                Column(
                    modifier = Modifier.padding(horizontal = 20.dp)
                ) {

                    Text(
                        text = "The road ahead",
                        color = NgaruiyasText,
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold
                    )

                    Spacer(
                        modifier = Modifier.height(10.dp)
                    )

                    FuturePlanCard(
                        title = "Investment Intelligence",
                        description = "Future data-driven insights to help you grow your wealth with real assets.",
                        icon = Icons.AutoMirrored.Outlined.TrendingUp
                    )

                    Spacer(
                        modifier = Modifier.height(10.dp)
                    )

                    FuturePlanCard(
                        title = "Location Mapping",
                        description = "Advanced tools to explore neighborhoods and land from anywhere in the world.",
                        icon = Icons.Outlined.LocationOn
                    )
                }
            }

            // -----------------------------------------
            // START JOURNEY
            // -----------------------------------------

            item {

                Box(
                    modifier = Modifier
                        .padding(horizontal = 20.dp)
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(17.dp))
                        .background(NgaruiyasGreen)
                        .clickable {
                            // Start journey action
                        }
                        .padding(vertical = 15.dp),
                    contentAlignment = Alignment.Center
                ) {

                    Text(
                        text = "START YOUR JOURNEY",
                        color = Color.White,
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold,
                        letterSpacing = 0.7.sp
                    )
                }
            }

            item {
                Spacer(
                    modifier = Modifier.height(20.dp)
                )
            }
        }
    }
}


// =====================================================
// JOURNEY STEP
// =====================================================

@Composable
private fun JourneyStep(
    number: String,
    title: String,
    description: String,
    icon: ImageVector
) {

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp),
        verticalAlignment = Alignment.Top
    ) {

        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier.width(35.dp)
        ) {

            Text(
                text = number,
                color = NgaruiyasGreen,
                fontSize = 13.sp,
                fontWeight = FontWeight.Bold
            )

            Spacer(
                modifier = Modifier.height(4.dp)
            )

            Box(
                modifier = Modifier
                    .width(1.dp)
                    .height(45.dp)
                    .background(
                        NgaruiyasGreen.copy(alpha = 0.2f)
                    )
            )
        }

        Spacer(
            modifier = Modifier.width(14.dp)
        )

        Column(
            modifier = Modifier
                .weight(1f)
                .clip(RoundedCornerShape(18.dp))
                .background(Color.White)
                .padding(16.dp)
        ) {

            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {

                Icon(
                    imageVector = icon,
                    contentDescription = null,
                    tint = NgaruiyasGreen,
                    modifier = Modifier.size(20.dp)
                )

                Spacer(
                    modifier = Modifier.width(10.dp)
                )

                Text(
                    text = title,
                    color = NgaruiyasText,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Bold
                )
            }

            Spacer(
                modifier = Modifier.height(6.dp)
            )

            Text(
                text = description,
                color = NgaruiyasTextSecondary,
                fontSize = 11.sp,
                lineHeight = 16.sp
            )
        }
    }
}


// =====================================================
// FUTURE PLAN CARD
// =====================================================

@Composable
private fun FuturePlanCard(
    title: String,
    description: String,
    icon: ImageVector
) {

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(17.dp))
            .background(
                NgaruiyasGreen.copy(alpha = 0.06f)
            )
            .padding(15.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {

        Box(
            modifier = Modifier
                .size(40.dp)
                .clip(CircleShape)
                .background(Color.White),
            contentAlignment = Alignment.Center
        ) {

            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = NgaruiyasGreen,
                modifier = Modifier.size(20.dp)
            )
        }

        Spacer(
            modifier = Modifier.width(12.dp)
        )

        Column {

            Text(
                text = title,
                color = NgaruiyasText,
                fontSize = 13.sp,
                fontWeight = FontWeight.Bold
            )

            Text(
                text = description,
                color = NgaruiyasTextSecondary,
                fontSize = 10.sp,
                lineHeight = 15.sp
            )
        }
    }
}
