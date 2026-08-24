package com.kelvin.ngaruiyas.ui.screens

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.togetherWith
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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Explore
import androidx.compose.material.icons.outlined.VerifiedUser
import androidx.compose.material.icons.outlined.TrendingUp
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController

import com.kelvin.ngaruiyas.ui.theme.NgaruiyasGold
import com.kelvin.ngaruiyas.ui.theme.NgaruiyasGreen
import com.kelvin.ngaruiyas.ui.theme.NgaruiyasIvory
import com.navigation.Routes

private data class OnboardingPage(
    val title: String,
    val description: String,
    val icon: androidx.compose.ui.graphics.vector.ImageVector
)

@Composable
fun OnboardingScreen(
    navController: NavController
) {

    val pages = listOf(
        OnboardingPage(
            title = "Discover",
            description = "Explore homes, land and property opportunities designed around your goals.",
            icon = Icons.Outlined.Explore
        ),
        OnboardingPage(
            title = "Verify",
            description = "Discover the future of trusted property information through verification and transparency.",
            icon = Icons.Outlined.VerifiedUser
        ),
        OnboardingPage(
            title = "Invest",
            description = "Connect with opportunities and professionals whether you're in Kenya or abroad.",
            icon = Icons.Outlined.TrendingUp
        )
    )

    var currentPage by remember {
        mutableIntStateOf(0)
    }

    val page = pages[currentPage]

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(NgaruiyasIvory)
    ) {

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 24.dp, vertical = 28.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            // Brand
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.fillMaxWidth()
            ) {

                Box(
                    modifier = Modifier
                        .size(42.dp)
                        .clip(CircleShape)
                        .background(NgaruiyasGreen),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = "N",
                        color = NgaruiyasGold,
                        fontSize = 22.sp,
                        fontWeight = FontWeight.Bold
                    )
                }

                Spacer(modifier = Modifier.width(12.dp))

                Text(
                    text = "NGA'RUIYA'S",
                    color = NgaruiyasGreen,
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold,
                    letterSpacing = 1.5.sp
                )
            }

            Spacer(modifier = Modifier.height(32.dp))

            // Main visual area
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(330.dp)
                    .clip(RoundedCornerShape(32.dp))
                    .background(
                        brush = Brush.verticalGradient(
                            colors = listOf(
                                NgaruiyasGreen,
                                NgaruiyasGreen.copy(alpha = 0.88f)
                            )
                        )
                    ),
                contentAlignment = Alignment.Center
            ) {

                Column(
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {

                    Box(
                        modifier = Modifier
                            .size(120.dp)
                            .clip(CircleShape)
                            .background(NgaruiyasGold),
                        contentAlignment = Alignment.Center
                    ) {

                        AnimatedContent(
                            targetState = page.icon,
                            transitionSpec = {
                                fadeIn() togetherWith fadeOut()
                            },
                            label = "onboarding_icon"
                        ) { icon ->

                            Icon(
                                imageVector = icon,
                                contentDescription = null,
                                tint = NgaruiyasGreen,
                                modifier = Modifier.size(64.dp)
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(28.dp))

                    Text(
                        text = "PROPERTY • LAND • TRUST",
                        color = NgaruiyasGold,
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Medium,
                        letterSpacing = 2.sp
                    )

                    Spacer(modifier = Modifier.height(12.dp))

                    Text(
                        text = "A smarter way to\nexperience property",
                        color = NgaruiyasIvory,
                        fontSize = 25.sp,
                        fontWeight = FontWeight.Bold,
                        textAlign = TextAlign.Center,
                        lineHeight = 32.sp
                    )
                }
            }

            Spacer(modifier = Modifier.height(30.dp))

            // Current page
            AnimatedContent(
                targetState = page,
                transitionSpec = {
                    fadeIn() togetherWith fadeOut()
                },
                label = "onboarding_content"
            ) { selectedPage ->

                Column(
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {

                    Text(
                        text = selectedPage.title,
                        color = NgaruiyasGreen,
                        fontSize = 28.sp,
                        fontWeight = FontWeight.Bold
                    )

                    Spacer(modifier = Modifier.height(10.dp))

                    Text(
                        text = selectedPage.description,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        fontSize = 15.sp,
                        lineHeight = 23.sp,
                        textAlign = TextAlign.Center
                    )
                }
            }

            Spacer(modifier = Modifier.height(22.dp))

            // Page indicators
            Row(
                horizontalArrangement = Arrangement.Center,
                verticalAlignment = Alignment.CenterVertically
            ) {

                pages.indices.forEach { index ->

                    Box(
                        modifier = Modifier
                            .padding(horizontal = 4.dp)
                            .size(
                                width = if (index == currentPage) 28.dp else 8.dp,
                                height = 8.dp
                            )
                            .clip(CircleShape)
                            .background(
                                if (index == currentPage)
                                    NgaruiyasGold
                                else
                                    NgaruiyasGreen.copy(alpha = 0.25f)
                            )
                    )
                }
            }

            Spacer(modifier = Modifier.weight(1f))

            // Continue button
            Button(
                onClick = {

                    if (currentPage < pages.lastIndex) {
                        currentPage++
                    } else {
                        navController.navigate(Routes.Login.route) {
                            popUpTo(Routes.Onboarding.route) {
                                inclusive = true
                            }
                        }
                    }
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp),
                shape = RoundedCornerShape(18.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = NgaruiyasGreen,
                    contentColor = NgaruiyasIvory
                )
            ) {

                Text(
                    text = if (currentPage == pages.lastIndex)
                        "Get Started"
                    else
                        "Continue",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.SemiBold
                )
            }

            Spacer(modifier = Modifier.height(12.dp))

            // Skip
            if (currentPage < pages.lastIndex) {

                androidx.compose.material3.TextButton(
                    onClick = {
                        navController.navigate(Routes.Login.route) {
                            popUpTo(Routes.Onboarding.route) {
                                inclusive = true
                            }
                        }
                    }
                ) {

                    Text(
                        text = "Skip",
                        color = NgaruiyasGreen,
                        fontSize = 14.sp
                    )
                }
            }
        }
    }
}