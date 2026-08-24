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
import androidx.compose.material.icons.outlined.CheckCircle
import androidx.compose.material.icons.outlined.DocumentScanner
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.Info
import androidx.compose.material.icons.outlined.LocationOn
import androidx.compose.material.icons.outlined.Security
import androidx.compose.material.icons.outlined.Verified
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
import com.navigation.Routes

@Composable
fun PropertyPassportScreen(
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
                        text = "PROPERTY PASSPORT",
                        color = NgaruiyasGreen,
                        fontSize = 10.sp,
                        fontWeight = FontWeight.Bold,
                        letterSpacing = 1.4.sp
                    )

                    Text(
                        text = "Digital property identity",
                        color = NgaruiyasText,
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold
                    )
                }

                Icon(
                    imageVector = Icons.Outlined.Security,
                    contentDescription = "Security",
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

            // -------------------------------------------------
            // PROPERTY IDENTITY
            // -------------------------------------------------

            item {

                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(
                            horizontal = 20.dp,
                            vertical = 8.dp
                        )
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
                            imageVector = Icons.Outlined.Verified,
                            contentDescription = "Verified property",
                            tint = NgaruiyasGold,
                            modifier = Modifier.size(43.dp)
                        )
                    }

                    Spacer(modifier = Modifier.height(13.dp))

                    Text(
                        text = "PROPERTY VERIFIED",
                        color = NgaruiyasGold,
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold,
                        letterSpacing = 1.3.sp
                    )

                    Spacer(modifier = Modifier.height(7.dp))

                    Text(
                        text = "Modern 4-Bedroom Villa",
                        color = Color.White,
                        fontSize = 22.sp,
                        fontWeight = FontWeight.Bold
                    )

                    Spacer(modifier = Modifier.height(5.dp))

                    Row(
                        verticalAlignment = Alignment.CenterVertically
                    ) {

                        Icon(
                            imageVector = Icons.Outlined.LocationOn,
                            contentDescription = null,
                            tint = Color.White.copy(alpha = 0.8f),
                            modifier = Modifier.size(16.dp)
                        )

                        Spacer(modifier = Modifier.width(4.dp))

                        Text(
                            text = "Karen, Nairobi",
                            color = Color.White.copy(alpha = 0.8f),
                            fontSize = 11.sp
                        )
                    }
                }
            }

            // -------------------------------------------------
            // PROPERTY ID
            // -------------------------------------------------

            item {

                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 20.dp)
                        .clip(RoundedCornerShape(19.dp))
                        .background(Color.White)
                        .padding(18.dp)
                ) {

                    Text(
                        text = "PROPERTY ID",
                        color = NgaruiyasTextSecondary,
                        fontSize = 9.sp,
                        fontWeight = FontWeight.Bold,
                        letterSpacing = 1.1.sp
                    )

                    Spacer(modifier = Modifier.height(6.dp))

                    Row(
                        verticalAlignment = Alignment.CenterVertically
                    ) {

                        Icon(
                            imageVector = Icons.Outlined.Home,
                            contentDescription = null,
                            tint = NgaruiyasGreen,
                            modifier = Modifier.size(21.dp)
                        )

                        Spacer(modifier = Modifier.width(9.dp))

                        Text(
                            text = "NGA-KEN-2026-00481",
                            color = NgaruiyasText,
                            fontSize = 17.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }

                    Spacer(modifier = Modifier.height(8.dp))

                    Text(
                        text = "A future unique identity for every property on the NGA'RUIYA'S ecosystem.",
                        color = NgaruiyasTextSecondary,
                        fontSize = 10.sp,
                        lineHeight = 16.sp
                    )
                }
            }

            // -------------------------------------------------
            // PROPERTY DNA / TRUST SCORE
            // -------------------------------------------------

            item {

                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 20.dp)
                        .clip(RoundedCornerShape(21.dp))
                        .background(Color.White)
                        .padding(20.dp)
                ) {

                    Row(
                        verticalAlignment = Alignment.CenterVertically
                    ) {

                        Column(
                            modifier = Modifier.weight(1f)
                        ) {

                            Text(
                                text = "PROPERTY DNA",
                                color = NgaruiyasGreen,
                                fontSize = 10.sp,
                                fontWeight = FontWeight.Bold,
                                letterSpacing = 1.2.sp
                            )

                            Spacer(modifier = Modifier.height(4.dp))

                            Text(
                                text = "Trust profile",
                                color = NgaruiyasText,
                                fontSize = 18.sp,
                                fontWeight = FontWeight.Bold
                            )
                        }

                        Column(
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {

                            Text(
                                text = "92",
                                color = NgaruiyasGreen,
                                fontSize = 32.sp,
                                fontWeight = FontWeight.Bold
                            )

                            Text(
                                text = "TRUST SCORE",
                                color = NgaruiyasTextSecondary,
                                fontSize = 8.sp,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(15.dp))

                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(9.dp)
                            .clip(RoundedCornerShape(50.dp))
                            .background(
                                NgaruiyasGreen.copy(alpha = 0.10f)
                            )
                    ) {

                        Box(
                            modifier = Modifier
                                .fillMaxWidth(0.92f)
                                .height(9.dp)
                                .clip(RoundedCornerShape(50.dp))
                                .background(NgaruiyasGreen)
                        )
                    }

                    Spacer(modifier = Modifier.height(8.dp))

                    Text(
                        text = "Designed to combine property information into one easy-to-understand trust profile.",
                        color = NgaruiyasTextSecondary,
                        fontSize = 10.sp,
                        lineHeight = 15.sp
                    )
                }
            }

            // -------------------------------------------------
            // VERIFICATION PROFILE
            // -------------------------------------------------

            item {

                Column(
                    modifier = Modifier.padding(horizontal = 20.dp)
                ) {

                    Text(
                        text = "Verification profile",
                        color = NgaruiyasText,
                        fontSize = 19.sp,
                        fontWeight = FontWeight.Bold
                    )

                    Spacer(modifier = Modifier.height(10.dp))

                    PassportVerificationItem(
                        icon = Icons.Outlined.Security,
                        title = "Ownership pathway",
                        subtitle = "Designed for ownership information review"
                    )

                    PassportVerificationItem(
                        icon = Icons.Outlined.LocationOn,
                        title = "Location profile",
                        subtitle = "Designed for location and property mapping"
                    )

                    PassportVerificationItem(
                        icon = Icons.Outlined.DocumentScanner,
                        title = "Property records",
                        subtitle = "Designed for organized property documentation"
                    )

                    PassportVerificationItem(
                        icon = Icons.Outlined.CheckCircle,
                        title = "Property information",
                        subtitle = "Structured information for future verification"
                    )
                }
            }

            // -------------------------------------------------
            // HOW IT WORKS
            // -------------------------------------------------

            item {

                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 20.dp)
                        .clip(RoundedCornerShape(21.dp))
                        .background(
                            NgaruiyasGreen.copy(alpha = 0.07f)
                        )
                        .padding(19.dp)
                ) {

                    Row(
                        verticalAlignment = Alignment.CenterVertically
                    ) {

                        Icon(
                            imageVector = Icons.Outlined.Info,
                            contentDescription = null,
                            tint = NgaruiyasGreen,
                            modifier = Modifier.size(21.dp)
                        )

                        Spacer(modifier = Modifier.width(8.dp))

                        Text(
                            text = "How the future system works",
                            color = NgaruiyasText,
                            fontSize = 16.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }

                    Spacer(modifier = Modifier.height(10.dp))

                    Text(
                        text = "NGA'RUIYA'S is designed to bring property information, verification pathways and trusted professionals together so buyers can understand an opportunity before making important decisions.",
                        color = NgaruiyasTextSecondary,
                        fontSize = 11.sp,
                        lineHeight = 18.sp
                    )
                }
            }

            // -------------------------------------------------
            // NEXT JOURNEY
            // -------------------------------------------------

            item {

                Column(
                    modifier = Modifier.padding(horizontal = 20.dp)
                ) {

                    Text(
                        text = "Continue the property journey",
                        color = NgaruiyasText,
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold
                    )

                    Spacer(modifier = Modifier.height(10.dp))

                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(17.dp))
                            .background(NgaruiyasGreen)
                            .clickable {
                                navController.navigate(
                                    Routes.LandExplorer.route
                                )
                            }
                            .padding(vertical = 15.dp),
                        contentAlignment = Alignment.Center
                    ) {

                        Text(
                            text = "EXPLORE LAND & VERIFICATION →",
                            color = Color.White,
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold,
                            letterSpacing = 0.6.sp
                        )
                    }
                }
            }

            item {
                Spacer(modifier = Modifier.height(20.dp))
            }
        }
    }
}

// =========================================================
// VERIFICATION ITEM
// =========================================================

@Composable
private fun PassportVerificationItem(
    icon: ImageVector,
    title: String,
    subtitle: String
) {

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 6.dp)
            .clip(RoundedCornerShape(17.dp))
            .background(Color.White)
            .padding(13.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {

        Box(
            modifier = Modifier
                .size(40.dp)
                .clip(CircleShape)
                .background(
                    NgaruiyasGreen.copy(alpha = 0.09f)
                ),
            contentAlignment = Alignment.Center
        ) {

            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = NgaruiyasGreen,
                modifier = Modifier.size(20.dp)
            )
        }

        Spacer(modifier = Modifier.width(11.dp))

        Column(
            modifier = Modifier.weight(1f)
        ) {

            Text(
                text = title,
                color = NgaruiyasText,
                fontSize = 12.sp,
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(2.dp))

            Text(
                text = subtitle,
                color = NgaruiyasTextSecondary,
                fontSize = 9.sp,
                lineHeight = 14.sp
            )
        }

        Icon(
            imageVector = Icons.Outlined.CheckCircle,
            contentDescription = "Included",
            tint = NgaruiyasGreen,
            modifier = Modifier.size(19.dp)
        )
    }
}