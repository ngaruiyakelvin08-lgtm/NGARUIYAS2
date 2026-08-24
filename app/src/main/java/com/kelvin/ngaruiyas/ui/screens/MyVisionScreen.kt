package com.kelvin.ngaruiyas.ui.screens


import androidx.compose.foundation.background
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
import androidx.compose.material.icons.outlined.ArrowBack
import androidx.compose.material.icons.outlined.AutoAwesome
import androidx.compose.material.icons.outlined.Business
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.Language
import androidx.compose.material.icons.outlined.LocationOn
import androidx.compose.material.icons.outlined.Security
import androidx.compose.material.icons.outlined.TrendingUp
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
fun MyVisionScreen(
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
                        imageVector = Icons.Outlined.ArrowBack,
                        contentDescription = "Back",
                        tint = NgaruiyasGreen
                    )
                }

                Column(
                    modifier = Modifier.weight(1f)
                ) {

                    Text(
                        text = "NGA'RUIYA'S",
                        color = NgaruiyasGreen,
                        fontSize = 10.sp,
                        fontWeight = FontWeight.Bold,
                        letterSpacing = 1.5.sp
                    )

                    Text(
                        text = "My Vision",
                        color = NgaruiyasText,
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold
                    )
                }

                Icon(
                    imageVector = Icons.Outlined.AutoAwesome,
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

            verticalArrangement = Arrangement.spacedBy(18.dp)
        ) {

            // =================================================
            // HERO
            // =================================================

            item {

                Column(
                    modifier = Modifier
                        .padding(
                            horizontal = 20.dp,
                            vertical = 8.dp
                        )
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(30.dp))
                        .background(NgaruiyasGreen)
                        .padding(25.dp)
                ) {

                    Box(
                        modifier = Modifier
                            .size(58.dp)
                            .clip(CircleShape)
                            .background(
                                Color.White.copy(alpha = 0.10f)
                            ),
                        contentAlignment = Alignment.Center
                    ) {

                        Icon(
                            imageVector = Icons.Outlined.AutoAwesome,
                            contentDescription = null,
                            tint = NgaruiyasGold,
                            modifier = Modifier.size(30.dp)
                        )
                    }

                    Spacer(
                        modifier = Modifier.height(18.dp)
                    )

                    Text(
                        text = "MY VISION",
                        color = NgaruiyasGold,
                        fontSize = 10.sp,
                        fontWeight = FontWeight.Bold,
                        letterSpacing = 1.6.sp
                    )

                    Spacer(
                        modifier = Modifier.height(9.dp)
                    )

                    Text(
                        text = "A better future\nfor property.",
                        color = Color.White,
                        fontSize = 29.sp,
                        fontWeight = FontWeight.Bold,
                        lineHeight = 35.sp
                    )

                    Spacer(
                        modifier = Modifier.height(13.dp)
                    )

                    Text(
                        text = "I don't just want to build a property app. I want to build an ecosystem that changes how people discover, understand, trust and interact with property.",
                        color = Color.White.copy(alpha = 0.82f),
                        fontSize = 11.sp,
                        lineHeight = 18.sp
                    )
                }
            }

            // =================================================
            // VISION STATEMENT
            // =================================================

            item {

                Column(
                    modifier = Modifier
                        .padding(horizontal = 20.dp)
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(24.dp))
                        .background(Color.White)
                        .padding(21.dp)
                ) {

                    Text(
                        text = "THE BIG IDEA",
                        color = NgaruiyasGreen,
                        fontSize = 10.sp,
                        fontWeight = FontWeight.Bold,
                        letterSpacing = 1.3.sp
                    )

                    Spacer(
                        modifier = Modifier.height(10.dp)
                    )

                    Text(
                        text = "Property should be more than a transaction.",
                        color = NgaruiyasText,
                        fontSize = 21.sp,
                        fontWeight = FontWeight.Bold,
                        lineHeight = 28.sp
                    )

                    Spacer(
                        modifier = Modifier.height(10.dp)
                    )

                    Text(
                        text = "It should be a connected experience where people can discover opportunities, understand what they are buying, connect with trusted professionals and confidently build their future.",
                        color = NgaruiyasTextSecondary,
                        fontSize = 11.sp,
                        lineHeight = 18.sp
                    )
                }
            }

            // =================================================
            // VISION PILLARS
            // =================================================

            item {

                Column(
                    modifier = Modifier
                        .padding(horizontal = 20.dp)
                        .fillMaxWidth()
                ) {

                    Text(
                        text = "THE VISION",
                        color = NgaruiyasGreen,
                        fontSize = 10.sp,
                        fontWeight = FontWeight.Bold,
                        letterSpacing = 1.3.sp
                    )

                    Spacer(
                        modifier = Modifier.height(10.dp)
                    )

                    VisionPillar(
                        icon = Icons.Outlined.Home,
                        title = "Property",
                        description = "Make discovering homes and properties simple, beautiful and accessible."
                    )

                    VisionPillar(
                        icon = Icons.Outlined.LocationOn,
                        title = "Land",
                        description = "Help people explore land opportunities with better information and understanding."
                    )

                    VisionPillar(
                        icon = Icons.Outlined.Security,
                        title = "Trust",
                        description = "Create a future where people can make property decisions with greater confidence."
                    )

                    VisionPillar(
                        icon = Icons.Outlined.AutoAwesome,
                        title = "Artificial Intelligence",
                        description = "Use intelligent technology to simplify complex property questions and decisions."
                    )

                    VisionPillar(
                        icon = Icons.Outlined.TrendingUp,
                        title = "Investment",
                        description = "Help people see property as an opportunity for long-term growth and wealth creation."
                    )

                    VisionPillar(
                        icon = Icons.Outlined.Business,
                        title = "People",
                        description = "Connect buyers, sellers, lawyers, surveyors, developers and other professionals."
                    )
                }
            }

            // =================================================
            // DIASPORA
            // =================================================

            item {

                Column(
                    modifier = Modifier
                        .padding(horizontal = 20.dp)
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(24.dp))
                        .background(
                            NgaruiyasGreen.copy(alpha = 0.08f)
                        )
                        .padding(21.dp)
                ) {

                    Row(
                        verticalAlignment = Alignment.CenterVertically
                    ) {

                        Box(
                            modifier = Modifier
                                .size(48.dp)
                                .clip(CircleShape)
                                .background(NgaruiyasGreen),
                            contentAlignment = Alignment.Center
                        ) {

                            Icon(
                                imageVector = Icons.Outlined.Language,
                                contentDescription = null,
                                tint = NgaruiyasGold,
                                modifier = Modifier.size(24.dp)
                            )
                        }

                        Spacer(
                            modifier = Modifier.width(11.dp)
                        )

                        Column {

                            Text(
                                text = "THE DIASPORA VISION",
                                color = NgaruiyasGreen,
                                fontSize = 9.sp,
                                fontWeight = FontWeight.Bold,
                                letterSpacing = 1.1.sp
                            )

                            Text(
                                text = "Home should never feel too far away.",
                                color = NgaruiyasText,
                                fontSize = 15.sp,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }

                    Spacer(
                        modifier = Modifier.height(12.dp)
                    )

                    Text(
                        text = "I envision a future where someone living thousands of kilometres away can explore property opportunities back home, understand the information, connect with the right people and participate in the journey with confidence.",
                        color = NgaruiyasTextSecondary,
                        fontSize = 10.sp,
                        lineHeight = 17.sp
                    )
                }
            }

            // =================================================
            // AFRICA
            // =================================================

            item {

                Column(
                    modifier = Modifier
                        .padding(horizontal = 20.dp)
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(24.dp))
                        .background(Color.White)
                        .padding(21.dp)
                ) {

                    Row(
                        verticalAlignment = Alignment.CenterVertically
                    ) {

                        Icon(
                            imageVector = Icons.Outlined.Language,
                            contentDescription = null,
                            tint = NgaruiyasGreen,
                            modifier = Modifier.size(24.dp)
                        )

                        Spacer(
                            modifier = Modifier.width(9.dp)
                        )

                        Text(
                            text = "BUILT IN KENYA. THINKING BEYOND.",
                            color = NgaruiyasGreen,
                            fontSize = 10.sp,
                            fontWeight = FontWeight.Bold,
                            letterSpacing = 1.1.sp
                        )
                    }

                    Spacer(
                        modifier = Modifier.height(10.dp)
                    )

                    Text(
                        text = "The long-term vision is bigger than one city.",
                        color = NgaruiyasText,
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold
                    )

                    Spacer(
                        modifier = Modifier.height(7.dp)
                    )

                    Text(
                        text = "Start with Kenya. Learn from the people and the market. Build technology that works. Then imagine a connected property ecosystem across East Africa.",
                        color = NgaruiyasTextSecondary,
                        fontSize = 10.sp,
                        lineHeight = 17.sp
                    )
                }
            }

            // =================================================
            // PERSONAL STATEMENT
            // =================================================

            item {

                Column(
                    modifier = Modifier
                        .padding(horizontal = 20.dp)
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(28.dp))
                        .background(NgaruiyasGreen)
                        .padding(24.dp)
                ) {

                    Text(
                        text = "MY PROMISE",
                        color = NgaruiyasGold,
                        fontSize = 10.sp,
                        fontWeight = FontWeight.Bold,
                        letterSpacing = 1.5.sp
                    )

                    Spacer(
                        modifier = Modifier.height(12.dp)
                    )

                    Text(
                        text = "Build something useful.\nBuild something trusted.\nBuild something that lasts.",
                        color = Color.White,
                        fontSize = 22.sp,
                        fontWeight = FontWeight.Bold,
                        lineHeight = 30.sp
                    )

                    Spacer(
                        modifier = Modifier.height(14.dp)
                    )

                    Text(
                        text = "NGA'RUIYA'S is a vision of what property could become when technology, people and opportunity are brought together.",
                        color = Color.White.copy(alpha = 0.78f),
                        fontSize = 10.sp,
                        lineHeight = 17.sp
                    )
                }
            }

            // =================================================
            // FINAL STATEMENT
            // =================================================

            item {

                Column(
                    modifier = Modifier
                        .padding(horizontal = 20.dp)
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(30.dp))
                        .background(NgaruiyasGreen)
                        .padding(
                            horizontal = 24.dp,
                            vertical = 28.dp
                        ),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {

                    Text(
                        text = "NGA'RUIYA'S",
                        color = NgaruiyasGold,
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Bold,
                        letterSpacing = 2.sp
                    )

                    Spacer(
                        modifier = Modifier.height(13.dp)
                    )

                    Text(
                        text = "Find it.\nUnderstand it.\nTrust it.\nBuild with it.",
                        color = Color.White,
                        fontSize = 25.sp,
                        fontWeight = FontWeight.Bold,
                        lineHeight = 32.sp
                    )

                    Spacer(
                        modifier = Modifier.height(13.dp)
                    )

                    Text(
                        text = "The future of property starts with a better journey.",
                        color = Color.White.copy(alpha = 0.75f),
                        fontSize = 10.sp
                    )

                    Spacer(
                        modifier = Modifier.height(20.dp)
                    )

                    Text(
                        text = "MY VISION • NGA'RUIYA'S",
                        color = NgaruiyasGold,
                        fontSize = 8.sp,
                        fontWeight = FontWeight.Bold,
                        letterSpacing = 1.sp
                    )
                }
            }

            item {
                Spacer(
                    modifier = Modifier.height(25.dp)
                )
            }
        }
    }
}


// =====================================================
// VISION PILLAR
// =====================================================

@Composable
private fun VisionPillar(
    icon: ImageVector,
    title: String,
    description: String
) {

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 7.dp),
        verticalAlignment = Alignment.Top
    ) {

        Box(
            modifier = Modifier
                .size(43.dp)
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
                modifier = Modifier.size(21.dp)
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
                fontSize = 12.sp,
                fontWeight = FontWeight.Bold
            )

            Spacer(
                modifier = Modifier.height(2.dp)
            )

            Text(
                text = description,
                color = NgaruiyasTextSecondary,
                fontSize = 9.sp,
                lineHeight = 14.sp
            )
        }
    }
}

