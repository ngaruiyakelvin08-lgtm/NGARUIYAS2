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
import androidx.compose.material.icons.automirrored.outlined.Chat
import androidx.compose.material.icons.automirrored.outlined.TrendingUp
import androidx.compose.material.icons.outlined.AutoAwesome
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.LocationOn
import androidx.compose.material.icons.outlined.Search
import androidx.compose.material.icons.outlined.Security
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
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
fun AIPropertyAssistantScreen(
    navController: NavController
) {

    var selectedQuestion by remember {
        mutableStateOf("")
    }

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
                        text = "NGA'RUIYA'S AI",
                        color = NgaruiyasGreen,
                        fontSize = 10.sp,
                        fontWeight = FontWeight.Bold,
                        letterSpacing = 1.4.sp
                    )

                    Text(
                        text = "Your property intelligence",
                        color = NgaruiyasText,
                        fontSize = 17.sp,
                        fontWeight = FontWeight.Bold
                    )
                }

                Box(
                    modifier = Modifier
                        .size(39.dp)
                        .clip(CircleShape)
                        .background(
                            NgaruiyasGreen
                        ),
                    contentAlignment = Alignment.Center
                ) {

                    Icon(
                        imageVector = Icons.Outlined.AutoAwesome,
                        contentDescription = "AI",
                        tint = NgaruiyasGold,
                        modifier = Modifier.size(22.dp)
                    )
                }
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
            // AI HERO
            // -----------------------------------------

            item {

                Column(
                    modifier = Modifier
                        .padding(
                            horizontal = 20.dp,
                            vertical = 7.dp
                        )
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(25.dp))
                        .background(NgaruiyasGreen)
                        .padding(22.dp)
                ) {

                    Box(
                        modifier = Modifier
                            .size(52.dp)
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
                            modifier = Modifier.size(28.dp)
                        )
                    }

                    Spacer(
                        modifier = Modifier.height(14.dp)
                    )

                    Text(
                        text = "MEET YOUR PROPERTY ASSISTANT",
                        color = NgaruiyasGold,
                        fontSize = 10.sp,
                        fontWeight = FontWeight.Bold,
                        letterSpacing = 1.3.sp
                    )

                    Spacer(
                        modifier = Modifier.height(6.dp)
                    )

                    Text(
                        text = "Ask. Explore. Understand.",
                        color = Color.White,
                        fontSize = 25.sp,
                        fontWeight = FontWeight.Bold
                    )

                    Spacer(
                        modifier = Modifier.height(7.dp)
                    )

                    Text(
                        text = "A future AI experience designed to help you make sense of property opportunities, locations and your next move.",
                        color = Color.White.copy(alpha = 0.80f),
                        fontSize = 11.sp,
                        lineHeight = 18.sp
                    )
                }
            }

            // -----------------------------------------
            // CHAT PREVIEW
            // -----------------------------------------

            item {

                Column(
                    modifier = Modifier
                        .padding(horizontal = 20.dp)
                        .fillMaxWidth()
                ) {

                    Text(
                        text = "TRY ASKING",
                        color = NgaruiyasGreen,
                        fontSize = 10.sp,
                        fontWeight = FontWeight.Bold,
                        letterSpacing = 1.2.sp
                    )

                    Spacer(
                        modifier = Modifier.height(10.dp)
                    )

                    AIQuestionCard(
                        icon = Icons.Outlined.Home,
                        question = "Help me find a family home in Nairobi",
                        selected = selectedQuestion ==
                                "Help me find a family home in Nairobi",
                        onClick = {
                            selectedQuestion =
                                "Help me find a family home in Nairobi"
                        }
                    )

                    Spacer(
                        modifier = Modifier.height(9.dp)
                    )

                    AIQuestionCard(
                        icon = Icons.Outlined.LocationOn,
                        question = "Which areas are good for land investment?",
                        selected = selectedQuestion ==
                                "Which areas are good for land investment?",
                        onClick = {
                            selectedQuestion =
                                "Which areas are good for land investment?"
                        }
                    )

                    Spacer(
                        modifier = Modifier.height(9.dp)
                    )

                    AIQuestionCard(
                        icon = Icons.Outlined.Security,
                        question = "What should I check before buying land?",
                        selected = selectedQuestion ==
                                "What should I check before buying land?",
                        onClick = {
                            selectedQuestion =
                                "What should I check before buying land?"
                        }
                    )
                }
            }

            // -----------------------------------------
            // AI RESPONSE
            // -----------------------------------------

            item {

                if (selectedQuestion.isNotEmpty()) {

                    Column(
                        modifier = Modifier
                            .padding(horizontal = 20.dp)
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(21.dp))
                            .background(Color.White)
                            .padding(18.dp)
                    ) {

                        Row(
                            verticalAlignment = Alignment.CenterVertically
                        ) {

                            Box(
                                modifier = Modifier
                                    .size(35.dp)
                                    .clip(CircleShape)
                                    .background(NgaruiyasGreen),
                                contentAlignment = Alignment.Center
                            ) {

                                Icon(
                                    imageVector =
                                        Icons.Outlined.AutoAwesome,
                                    contentDescription = null,
                                    tint = NgaruiyasGold,
                                    modifier = Modifier.size(18.dp)
                                )
                            }

                            Spacer(
                                modifier = Modifier.width(9.dp)
                            )

                            Text(
                                text = "NGA'RUIYA'S AI",
                                color = NgaruiyasGreen,
                                fontSize = 11.sp,
                                fontWeight = FontWeight.Bold
                            )
                        }

                        Spacer(
                            modifier = Modifier.height(13.dp)
                        )

                        Text(
                            text = selectedQuestion,
                            color = NgaruiyasTextSecondary,
                            fontSize = 10.sp
                        )

                        Spacer(
                            modifier = Modifier.height(11.dp)
                        )

                        Text(
                            text = "I can help you explore the factors that matter, compare opportunities and guide you toward the right information for your property journey.",
                            color = NgaruiyasText,
                            fontSize = 12.sp,
                            lineHeight = 18.sp
                        )
                    }
                }
            }

            // -----------------------------------------
            // AI CAPABILITIES
            // -----------------------------------------

            item {

                Column(
                    modifier = Modifier.padding(
                        horizontal = 20.dp
                    )
                ) {

                    Text(
                        text = "WHAT YOUR AI COULD HELP WITH",
                        color = NgaruiyasText,
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold
                    )

                    Spacer(
                        modifier = Modifier.height(11.dp)
                    )

                    AICapabilityCard(
                        icon = Icons.Outlined.Search,
                        title = "Property Discovery",
                        description = "Understand properties based on your needs."
                    )

                    Spacer(
                        modifier = Modifier.height(9.dp)
                    )

                    AICapabilityCard(
                        icon = Icons.AutoMirrored.Outlined.TrendingUp,
                        title = "Market Insights",
                        description = "Explore future market and location intelligence."
                    )

                    Spacer(
                        modifier = Modifier.height(9.dp)
                    )

                    AICapabilityCard(
                        icon = Icons.Outlined.Security,
                        title = "Risk Awareness",
                        description = "Understand important questions before making decisions."
                    )

                    Spacer(
                        modifier = Modifier.height(9.dp)
                    )

                    AICapabilityCard(
                        icon = Icons.AutoMirrored.Outlined.Chat,
                        title = "Property Guidance",
                        description = "Ask questions throughout your property journey."
                    )
                }
            }

            // -----------------------------------------
            // FUTURE AI NOTICE
            // -----------------------------------------

            item {

                Row(
                    modifier = Modifier
                        .padding(horizontal = 20.dp)
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(20.dp))
                        .background(
                            NgaruiyasGreen.copy(alpha = 0.07f)
                        )
                        .padding(17.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {

                    Icon(
                        imageVector = Icons.Outlined.AutoAwesome,
                        contentDescription = null,
                        tint = NgaruiyasGreen,
                        modifier = Modifier.size(24.dp)
                    )

                    Spacer(
                        modifier = Modifier.width(10.dp)
                    )

                    Column {

                        Text(
                            text = "Future intelligence",
                            color = NgaruiyasText,
                            fontSize = 13.sp,
                            fontWeight = FontWeight.Bold
                        )

                        Text(
                            text = "This presentation demonstrates the vision of the AI experience. Real AI services can be connected later.",
                            color = NgaruiyasTextSecondary,
                            fontSize = 9.sp,
                            lineHeight = 14.sp
                        )
                    }
                }
            }

            // -----------------------------------------
            // CTA
            // -----------------------------------------

            item {

                Box(
                    modifier = Modifier
                        .padding(horizontal = 20.dp)
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(17.dp))
                        .background(NgaruiyasGold)
                        .clickable {
                            // Future AI assistant
                        }
                        .padding(vertical = 16.dp),
                    contentAlignment = Alignment.Center
                ) {

                    Text(
                        text = "ASK NGA'RUIYA'S AI",
                        color = NgaruiyasGreen,
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold,
                        letterSpacing = 0.8.sp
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
// AI QUESTION CARD
// =====================================================

@Composable
private fun AIQuestionCard(
    icon: ImageVector,
    question: String,
    selected: Boolean,
    onClick: () -> Unit
) {

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(17.dp))
            .background(
                if (selected) {
                    NgaruiyasGreen.copy(alpha = 0.08f)
                } else {
                    Color.White
                }
            )
            .clickable {
                onClick()
            }
            .padding(14.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {

        Box(
            modifier = Modifier
                .size(39.dp)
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
            modifier = Modifier.width(10.dp)
        )

        Text(
            text = question,
            modifier = Modifier.weight(1f),
            color = NgaruiyasText,
            fontSize = 11.sp,
            fontWeight = FontWeight.Medium
        )
    }
}


// =====================================================
// AI CAPABILITY CARD
// =====================================================

@Composable
private fun AICapabilityCard(
    icon: ImageVector,
    title: String,
    description: String
) {

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(18.dp))
            .background(Color.White)
            .padding(14.dp),
        verticalAlignment = Alignment.CenterVertically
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
                modifier = Modifier.size(22.dp)
            )
        }

        Spacer(
            modifier = Modifier.width(11.dp)
        )

        Column {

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
