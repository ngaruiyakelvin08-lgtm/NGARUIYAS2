package com.kelvin.ngaruiyas.ui.screens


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
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.ArrowBack
import androidx.compose.material.icons.outlined.CheckCircle
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.LocationOn
import androidx.compose.material.icons.outlined.Security
import androidx.compose.material.icons.outlined.SupportAgent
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
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.kelvin.ngaruiyas.R
import com.kelvin.ngaruiyas.ui.theme.NgaruiyasGold
import com.kelvin.ngaruiyas.ui.theme.NgaruiyasGreen
import com.kelvin.ngaruiyas.ui.theme.NgaruiyasIvory
import com.kelvin.ngaruiyas.ui.theme.NgaruiyasText
import com.kelvin.ngaruiyas.ui.theme.NgaruiyasTextSecondary

@Composable
fun DiasporaCenterScreen(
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
                        text = "DIASPORA CENTER",
                        color = NgaruiyasGreen,
                        fontSize = 10.sp,
                        fontWeight = FontWeight.Bold,
                        letterSpacing = 1.4.sp
                    )

                    Text(
                        text = "Home should never feel far away",
                        color = NgaruiyasText,
                        fontSize = 17.sp,
                        fontWeight = FontWeight.Bold
                    )
                }

                Icon(
                    imageVector = Icons.Outlined.Home,
                    contentDescription = null,
                    tint = NgaruiyasGreen,
                    modifier = Modifier
                        .padding(end = 8.dp)
                        .size(23.dp)
                )
            }
        }
    ) { innerPadding ->

        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .background(NgaruiyasIvory)
                .padding(innerPadding),
            verticalArrangement = Arrangement.spacedBy(17.dp)
        ) {

            // -----------------------------------------
            // HERO
            // -----------------------------------------

            item {

                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(275.dp)
                        .padding(horizontal = 20.dp)
                        .clip(RoundedCornerShape(25.dp))
                ) {

                    Image(
                        painter = painterResource(
                            id = R.drawable.home_hero
                        ),
                        contentDescription = "Property in Kenya",
                        modifier = Modifier.fillMaxSize(),
                        contentScale = ContentScale.Crop
                    )

                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .background(
                                Color.Black.copy(alpha = 0.42f)
                            )
                    )

                    Column(
                        modifier = Modifier
                            .align(Alignment.BottomStart)
                            .padding(20.dp)
                    ) {

                        Text(
                            text = "YOUR HOME.",
                            color = NgaruiyasGold,
                            fontSize = 10.sp,
                            fontWeight = FontWeight.Bold,
                            letterSpacing = 1.5.sp
                        )

                        Spacer(
                            modifier = Modifier.height(5.dp)
                        )

                        Text(
                            text = "WHEREVER YOU ARE.",
                            color = Color.White,
                            fontSize = 25.sp,
                            fontWeight = FontWeight.Bold
                        )

                        Spacer(
                            modifier = Modifier.height(7.dp)
                        )

                        Text(
                            text = "A future designed to make property discovery and ownership feel closer to home.",
                            color = Color.White.copy(alpha = 0.85f),
                            fontSize = 11.sp,
                            lineHeight = 17.sp
                        )
                    }
                }
            }

            // -----------------------------------------
            // INTRO
            // -----------------------------------------

            item {

                Column(
                    modifier = Modifier.padding(
                        horizontal = 20.dp
                    )
                ) {

                    Text(
                        text = "THE DIASPORA EXPERIENCE",
                        color = NgaruiyasGreen,
                        fontSize = 10.sp,
                        fontWeight = FontWeight.Bold,
                        letterSpacing = 1.2.sp
                    )

                    Spacer(
                        modifier = Modifier.height(6.dp)
                    )

                    Text(
                        text = "Build your future back home.",
                        color = NgaruiyasText,
                        fontSize = 22.sp,
                        fontWeight = FontWeight.Bold
                    )

                    Spacer(
                        modifier = Modifier.height(6.dp)
                    )

                    Text(
                        text = "Discover opportunities, understand properties and stay connected to your journey from wherever you live.",
                        color = NgaruiyasTextSecondary,
                        fontSize = 12.sp,
                        lineHeight = 18.sp
                    )
                }
            }

            // -----------------------------------------
            // QUICK ACTIONS
            // -----------------------------------------

            item {

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 20.dp),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {

                    DiasporaActionCard(
                        modifier = Modifier.weight(1f),
                        icon = Icons.Outlined.Home,
                        title = "Find Property",
                        subtitle = "Explore home"
                    )

                    DiasporaActionCard(
                        modifier = Modifier.weight(1f),
                        icon = Icons.Outlined.LocationOn,
                        title = "Find Land",
                        subtitle = "Explore land"
                    )

                    DiasporaActionCard(
                        modifier = Modifier.weight(1f),
                        icon = Icons.Outlined.Security,
                        title = "Verify",
                        subtitle = "Build trust"
                    )
                }
            }

            // -----------------------------------------
            // REMOTE PROPERTY JOURNEY
            // -----------------------------------------

            item {

                Column(
                    modifier = Modifier
                        .padding(horizontal = 20.dp)
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(23.dp))
                        .background(Color.White)
                        .padding(19.dp)
                ) {

                    Text(
                        text = "YOUR REMOTE PROPERTY JOURNEY",
                        color = NgaruiyasGreen,
                        fontSize = 10.sp,
                        fontWeight = FontWeight.Bold,
                        letterSpacing = 1.1.sp
                    )

                    Spacer(
                        modifier = Modifier.height(14.dp)
                    )

                    JourneyStep(
                        number = "01",
                        title = "Discover",
                        description = "Explore homes, land and investment opportunities."
                    )

                    JourneyLine()

                    JourneyStep(
                        number = "02",
                        title = "Understand",
                        description = "View structured property and location information."
                    )

                    JourneyLine()

                    JourneyStep(
                        number = "03",
                        title = "Verify",
                        description = "Connect with future verification professionals."
                    )

                    JourneyLine()

                    JourneyStep(
                        number = "04",
                        title = "Move Forward",
                        description = "Continue your property journey with greater confidence."
                    )
                }
            }

            // -----------------------------------------
            // FEATURED OPPORTUNITY
            // -----------------------------------------

            item {

                Column(
                    modifier = Modifier.padding(
                        horizontal = 20.dp
                    )
                ) {

                    Text(
                        text = "A place to call home",
                        color = NgaruiyasText,
                        fontSize = 19.sp,
                        fontWeight = FontWeight.Bold
                    )

                    Spacer(
                        modifier = Modifier.height(10.dp)
                    )

                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(205.dp)
                            .clip(RoundedCornerShape(22.dp))
                    ) {

                        Image(
                            painter = painterResource(
                                id = R.drawable.home_hero3
                            ),
                            contentDescription = "Featured property",
                            modifier = Modifier.fillMaxSize(),
                            contentScale = ContentScale.Crop
                        )

                        Box(
                            modifier = Modifier
                                .fillMaxSize()
                                .background(
                                    Color.Black.copy(alpha = 0.32f)
                                )
                        )

                        Column(
                            modifier = Modifier
                                .align(Alignment.BottomStart)
                                .padding(17.dp)
                        ) {

                            Row(
                                verticalAlignment = Alignment.CenterVertically
                            ) {

                                Icon(
                                    imageVector = Icons.Outlined.Verified,
                                    contentDescription = null,
                                    tint = NgaruiyasGold,
                                    modifier = Modifier.size(16.dp)
                                )

                                Spacer(
                                    modifier = Modifier.width(5.dp)
                                )

                                Text(
                                    text = "PRESENTATION OPPORTUNITY",
                                    color = NgaruiyasGold,
                                    fontSize = 8.sp,
                                    fontWeight = FontWeight.Bold
                                )
                            }

                            Spacer(
                                modifier = Modifier.height(5.dp)
                            )

                            Text(
                                text = "Modern Family Villa",
                                color = Color.White,
                                fontSize = 19.sp,
                                fontWeight = FontWeight.Bold
                            )

                            Text(
                                text = "Nairobi • Kenya",
                                color = Color.White.copy(alpha = 0.8f),
                                fontSize = 10.sp
                            )
                        }
                    }
                }
            }

            // -----------------------------------------
            // TRUST & SUPPORT
            // -----------------------------------------

            item {

                Column(
                    modifier = Modifier
                        .padding(horizontal = 20.dp)
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(23.dp))
                        .background(NgaruiyasGreen)
                        .padding(20.dp)
                ) {

                    Row(
                        verticalAlignment = Alignment.CenterVertically
                    ) {

                        Box(
                            modifier = Modifier
                                .size(46.dp)
                                .clip(CircleShape)
                                .background(
                                    Color.White.copy(alpha = 0.12f)
                                ),
                            contentAlignment = Alignment.Center
                        ) {

                            Icon(
                                imageVector = Icons.Outlined.SupportAgent,
                                contentDescription = null,
                                tint = NgaruiyasGold,
                                modifier = Modifier.size(25.dp)
                            )
                        }

                        Spacer(
                            modifier = Modifier.width(11.dp)
                        )

                        Column {

                            Text(
                                text = "REMOTE SUPPORT",
                                color = NgaruiyasGold,
                                fontSize = 10.sp,
                                fontWeight = FontWeight.Bold,
                                letterSpacing = 1.1.sp
                            )

                            Text(
                                text = "A future connected experience",
                                color = Color.White,
                                fontSize = 17.sp,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }

                    Spacer(
                        modifier = Modifier.height(12.dp)
                    )

                    Text(
                        text = "Imagine having access to property information, trusted professionals and your entire property journey without needing to be physically present.",
                        color = Color.White.copy(alpha = 0.82f),
                        fontSize = 11.sp,
                        lineHeight = 18.sp
                    )

                    Spacer(
                        modifier = Modifier.height(14.dp)
                    )

                    Row(
                        verticalAlignment = Alignment.CenterVertically
                    ) {

                        Icon(
                            imageVector = Icons.Outlined.CheckCircle,
                            contentDescription = null,
                            tint = NgaruiyasGold,
                            modifier = Modifier.size(17.dp)
                        )

                        Spacer(
                            modifier = Modifier.width(7.dp)
                        )

                        Text(
                            text = "Designed for transparency and confidence",
                            color = Color.White,
                            fontSize = 10.sp
                        )
                    }
                }
            }

            // -----------------------------------------
            // FINAL CTA
            // -----------------------------------------

            item {

                Box(
                    modifier = Modifier
                        .padding(horizontal = 20.dp)
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(17.dp))
                        .background(NgaruiyasGold)
                        .clickable {
                            // Future diaspora journey
                        }
                        .padding(vertical = 16.dp),
                    contentAlignment = Alignment.Center
                ) {

                    Text(
                        text = "START YOUR PROPERTY JOURNEY",
                        color = NgaruiyasGreen,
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
// DIASPORA ACTION CARD
// =====================================================

@Composable
private fun DiasporaActionCard(
    modifier: Modifier,
    icon: ImageVector,
    title: String,
    subtitle: String
) {

    Column(
        modifier = modifier
            .clip(RoundedCornerShape(17.dp))
            .background(Color.White)
            .padding(12.dp)
    ) {

        Box(
            modifier = Modifier
                .size(38.dp)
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

        Spacer(
            modifier = Modifier.height(8.dp)
        )

        Text(
            text = title,
            color = NgaruiyasText,
            fontSize = 11.sp,
            fontWeight = FontWeight.Bold
        )

        Text(
            text = subtitle,
            color = NgaruiyasTextSecondary,
            fontSize = 9.sp
        )
    }
}


// =====================================================
// JOURNEY STEP
// =====================================================

@Composable
private fun JourneyStep(
    number: String,
    title: String,
    description: String
) {

    Row(
        verticalAlignment = Alignment.Top
    ) {

        Box(
            modifier = Modifier
                .size(37.dp)
                .clip(CircleShape)
                .background(NgaruiyasGreen),
            contentAlignment = Alignment.Center
        ) {

            Text(
                text = number,
                color = Color.White,
                fontSize = 9.sp,
                fontWeight = FontWeight.Bold
            )
        }

        Spacer(
            modifier = Modifier.width(11.dp)
        )

        Column(
            modifier = Modifier.weight(1f)
        ) {

            Text(
                text = title,
                color = NgaruiyasText,
                fontSize = 13.sp,
                fontWeight = FontWeight.Bold
            )

            Spacer(
                modifier = Modifier.height(2.dp)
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


// =====================================================
// JOURNEY LINE
// =====================================================

@Composable
private fun JourneyLine() {

    Box(
        modifier = Modifier
            .padding(start = 18.dp)
            .width(1.dp)
            .height(14.dp)
            .background(
                NgaruiyasGreen.copy(alpha = 0.18f)
            )
    )
}

