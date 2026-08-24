package com.kelvin.ngaruiyas.ui.screens


import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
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
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.ArrowBack
import androidx.compose.material.icons.outlined.AutoGraph
import androidx.compose.material.icons.outlined.Business
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.LocationOn
import androidx.compose.material.icons.outlined.RealEstateAgent
import androidx.compose.material.icons.outlined.ShowChart
import androidx.compose.material.icons.outlined.Smartphone
import androidx.compose.material.icons.outlined.TrendingUp
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.getValue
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
fun InvestmentCenterScreen(
    navController: NavController
) {

    var selectedCategory by remember {
        mutableIntStateOf(0)
    }

    val categories = listOf(
        "All",
        "Land",
        "Residential",
        "Commercial"
    )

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
                        text = "INVESTMENT CENTER",
                        color = NgaruiyasGreen,
                        fontSize = 10.sp,
                        fontWeight = FontWeight.Bold,
                        letterSpacing = 1.4.sp
                    )

                    Text(
                        text = "See the bigger opportunity",
                        color = NgaruiyasText,
                        fontSize = 17.sp,
                        fontWeight = FontWeight.Bold
                    )
                }

                Icon(
                    imageVector = Icons.Outlined.AutoGraph,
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
                            imageVector = Icons.Outlined.TrendingUp,
                            contentDescription = null,
                            tint = NgaruiyasGold,
                            modifier = Modifier.size(28.dp)
                        )
                    }

                    Spacer(
                        modifier = Modifier.height(13.dp)
                    )

                    Text(
                        text = "PROPERTY INVESTMENT",
                        color = NgaruiyasGold,
                        fontSize = 10.sp,
                        fontWeight = FontWeight.Bold,
                        letterSpacing = 1.3.sp
                    )

                    Spacer(
                        modifier = Modifier.height(6.dp)
                    )

                    Text(
                        text = "Turn property into possibility.",
                        color = Color.White,
                        fontSize = 24.sp,
                        fontWeight = FontWeight.Bold,
                        lineHeight = 30.sp
                    )

                    Spacer(
                        modifier = Modifier.height(7.dp)
                    )

                    Text(
                        text = "A future investment experience designed to help people discover opportunities, understand markets and make more informed property decisions.",
                        color = Color.White.copy(alpha = 0.80f),
                        fontSize = 11.sp,
                        lineHeight = 18.sp
                    )
                }
            }

            // -----------------------------------------
            // SNAPSHOT
            // -----------------------------------------

            item {

                Row(
                    modifier = Modifier
                        .padding(horizontal = 20.dp)
                        .fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(9.dp)
                ) {

                    InvestmentMetric(
                        modifier = Modifier.weight(1f),
                        value = "04",
                        label = "Property Types"
                    )

                    InvestmentMetric(
                        modifier = Modifier.weight(1f),
                        value = "12",
                        label = "Market Areas"
                    )

                    InvestmentMetric(
                        modifier = Modifier.weight(1f),
                        value = "24/7",
                        label = "Insights"
                    )
                }
            }

            // -----------------------------------------
            // CATEGORIES
            // -----------------------------------------

            item {

                Column {

                    Text(
                        text = "Explore opportunities",
                        modifier = Modifier.padding(
                            horizontal = 20.dp
                        ),
                        color = NgaruiyasText,
                        fontSize = 19.sp,
                        fontWeight = FontWeight.Bold
                    )

                    Spacer(
                        modifier = Modifier.height(10.dp)
                    )

                    Row(
                        modifier = Modifier
                            .horizontalScroll(
                                rememberScrollState()
                            )
                            .padding(horizontal = 20.dp),
                        horizontalArrangement = Arrangement.spacedBy(9.dp)
                    ) {

                        categories.forEachIndexed { index, category ->

                            InvestmentChip(
                                title = category,
                                selected = selectedCategory == index,
                                onClick = {
                                    selectedCategory = index
                                }
                            )
                        }
                    }
                }
            }

            // -----------------------------------------
            // OPPORTUNITY CARDS
            // -----------------------------------------

            item {

                InvestmentOpportunityCard(
                    icon = Icons.Outlined.Home,
                    title = "Residential Growth",
                    location = "Nairobi • Kenya",
                    description = "Future residential opportunities for families and long-term property seekers.",
                    tag = "RESIDENTIAL"
                )

                Spacer(
                    modifier = Modifier.height(10.dp)
                )

                InvestmentOpportunityCard(
                    icon = Icons.Outlined.LocationOn,
                    title = "Land Opportunities",
                    location = "Kiambu • Kenya",
                    description = "Explore the future potential of land across growing development corridors.",
                    tag = "LAND"
                )

                Spacer(
                    modifier = Modifier.height(10.dp)
                )

                InvestmentOpportunityCard(
                    icon = Icons.Outlined.Business,
                    title = "Commercial Spaces",
                    location = "Nairobi • Kenya",
                    description = "Discover future commercial property and business-location opportunities.",
                    tag = "COMMERCIAL"
                )
            }

            // -----------------------------------------
            // INSIGHTS
            // -----------------------------------------

            item {

                Column(
                    modifier = Modifier
                        .padding(horizontal = 20.dp)
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(22.dp))
                        .background(Color.White)
                        .padding(19.dp)
                ) {

                    Row(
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
                                imageVector = Icons.Outlined.ShowChart,
                                contentDescription = null,
                                tint = NgaruiyasGreen,
                                modifier = Modifier.size(23.dp)
                            )
                        }

                        Spacer(
                            modifier = Modifier.width(10.dp)
                        )

                        Column {

                            Text(
                                text = "MARKET INSIGHTS",
                                color = NgaruiyasGreen,
                                fontSize = 9.sp,
                                fontWeight = FontWeight.Bold,
                                letterSpacing = 1.1.sp
                            )

                            Text(
                                text = "Understand before you invest",
                                color = NgaruiyasText,
                                fontSize = 16.sp,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }

                    Spacer(
                        modifier = Modifier.height(13.dp)
                    )

                    Text(
                        text = "The future NGA'RUIYA'S experience could bring together location intelligence, property information and market trends to help users understand an opportunity before taking the next step.",
                        color = NgaruiyasTextSecondary,
                        fontSize = 10.sp,
                        lineHeight = 16.sp
                    )

                    Spacer(
                        modifier = Modifier.height(13.dp)
                    )

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {

                        InsightItem(
                            value = "LOCATION",
                            label = "Growth areas"
                        )

                        InsightItem(
                            value = "PROPERTY",
                            label = "Opportunity type"
                        )

                        InsightItem(
                            value = "MARKET",
                            label = "Future trends"
                        )
                    }
                }
            }

            // -----------------------------------------
            // INVESTMENT JOURNEY
            // -----------------------------------------

            item {

                Column(
                    modifier = Modifier.padding(
                        horizontal = 20.dp
                    )
                ) {

                    Text(
                        text = "YOUR INVESTMENT JOURNEY",
                        color = NgaruiyasText,
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold
                    )

                    Spacer(
                        modifier = Modifier.height(10.dp)
                    )

                    InvestmentJourneyStep(
                        number = "01",
                        title = "Discover",
                        description = "Find an opportunity that matches your goals."
                    )

                    InvestmentJourneyStep(
                        number = "02",
                        title = "Understand",
                        description = "Explore location, property and market information."
                    )

                    InvestmentJourneyStep(
                        number = "03",
                        title = "Evaluate",
                        description = "Compare opportunities and consider important factors."
                    )

                    InvestmentJourneyStep(
                        number = "04",
                        title = "Connect",
                        description = "Move forward with the right professionals and services."
                    )
                }
            }

            // -----------------------------------------
            // FUTURE DASHBOARD
            // -----------------------------------------

            item {

                Column(
                    modifier = Modifier
                        .padding(horizontal = 20.dp)
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(22.dp))
                        .background(NgaruiyasGreen)
                        .padding(19.dp)
                ) {

                    Row(
                        verticalAlignment = Alignment.CenterVertically
                    ) {

                        Icon(
                            imageVector = Icons.Outlined.RealEstateAgent,
                            contentDescription = null,
                            tint = NgaruiyasGold,
                            modifier = Modifier.size(25.dp)
                        )

                        Spacer(
                            modifier = Modifier.width(9.dp)
                        )

                        Text(
                            text = "MY FUTURE PORTFOLIO",
                            color = NgaruiyasGold,
                            fontSize = 10.sp,
                            fontWeight = FontWeight.Bold,
                            letterSpacing = 1.1.sp
                        )
                    }

                    Spacer(
                        modifier = Modifier.height(10.dp)
                    )

                    Text(
                        text = "One place for your property journey.",
                        color = Color.White,
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold
                    )

                    Spacer(
                        modifier = Modifier.height(6.dp)
                    )

                    Text(
                        text = "Imagine tracking properties, land interests and investment opportunities from one beautifully connected experience.",
                        color = Color.White.copy(alpha = 0.80f),
                        fontSize = 10.sp,
                        lineHeight = 16.sp
                    )

                    Spacer(
                        modifier = Modifier.height(14.dp)
                    )

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {

                        PortfolioMiniCard(
                            modifier = Modifier.weight(1f),
                            title = "Properties",
                            value = "—"
                        )

                        PortfolioMiniCard(
                            modifier = Modifier.weight(1f),
                            title = "Land",
                            value = "—"
                        )

                        PortfolioMiniCard(
                            modifier = Modifier.weight(1f),
                            title = "Insights",
                            value = "—"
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
                            // Future investment experience
                        }
                        .padding(vertical = 16.dp),
                    contentAlignment = Alignment.Center
                ) {

                    Text(
                        text = "EXPLORE INVESTMENT OPPORTUNITIES",
                        color = NgaruiyasGreen,
                        fontSize = 10.sp,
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
// INVESTMENT METRIC
// =====================================================

@Composable
private fun InvestmentMetric(
    modifier: Modifier,
    value: String,
    label: String
) {

    Column(
        modifier = modifier
            .clip(RoundedCornerShape(17.dp))
            .background(Color.White)
            .padding(12.dp)
    ) {

        Text(
            text = value,
            color = NgaruiyasGreen,
            fontSize = 17.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(
            modifier = Modifier.height(3.dp)
        )

        Text(
            text = label,
            color = NgaruiyasTextSecondary,
            fontSize = 8.sp
        )
    }
}


// =====================================================
// CATEGORY CHIP
// =====================================================

@Composable
private fun InvestmentChip(
    title: String,
    selected: Boolean,
    onClick: () -> Unit
) {

    Box(
        modifier = Modifier
            .clip(RoundedCornerShape(50.dp))
            .background(
                if (selected) {
                    NgaruiyasGreen
                } else {
                    Color.White
                }
            )
            .clickable {
                onClick()
            }
            .padding(
                horizontal = 15.dp,
                vertical = 10.dp
            )
    ) {

        Text(
            text = title,
            color = if (selected) {
                Color.White
            } else {
                NgaruiyasText
            },
            fontSize = 10.sp,
            fontWeight = FontWeight.SemiBold
        )
    }
}


// =====================================================
// OPPORTUNITY CARD
// =====================================================

@Composable
private fun InvestmentOpportunityCard(
    icon: ImageVector,
    title: String,
    location: String,
    description: String,
    tag: String
) {

    Column(
        modifier = Modifier
            .padding(horizontal = 20.dp)
            .fillMaxWidth()
            .clip(RoundedCornerShape(21.dp))
            .background(Color.White)
            .padding(15.dp)
    ) {

        Row(
            verticalAlignment = Alignment.CenterVertically
        ) {

            Box(
                modifier = Modifier
                    .size(50.dp)
                    .clip(RoundedCornerShape(15.dp))
                    .background(
                        NgaruiyasGreen.copy(alpha = 0.09f)
                    ),
                contentAlignment = Alignment.Center
            ) {

                Icon(
                    imageVector = icon,
                    contentDescription = null,
                    tint = NgaruiyasGreen,
                    modifier = Modifier.size(26.dp)
                )
            }

            Spacer(
                modifier = Modifier.width(11.dp)
            )

            Column(
                modifier = Modifier.weight(1f)
            ) {

                Text(
                    text = tag,
                    color = NgaruiyasGreen,
                    fontSize = 8.sp,
                    fontWeight = FontWeight.Bold,
                    letterSpacing = 1.sp
                )

                Spacer(
                    modifier = Modifier.height(3.dp)
                )

                Text(
                    text = title,
                    color = NgaruiyasText,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Bold
                )

                Row(
                    verticalAlignment = Alignment.CenterVertically
                ) {

                    Icon(
                        imageVector = Icons.Outlined.LocationOn,
                        contentDescription = null,
                        tint = NgaruiyasTextSecondary,
                        modifier = Modifier.size(12.dp)
                    )

                    Spacer(
                        modifier = Modifier.width(3.dp)
                    )

                    Text(
                        text = location,
                        color = NgaruiyasTextSecondary,
                        fontSize = 8.sp
                    )
                }
            }
        }

        Spacer(
            modifier = Modifier.height(11.dp)
        )

        Text(
            text = description,
            color = NgaruiyasTextSecondary,
            fontSize = 10.sp,
            lineHeight = 15.sp
        )
    }
}


// =====================================================
// INSIGHT ITEM
// =====================================================

@Composable
private fun InsightItem(
    value: String,
    label: String
) {

    Column {

        Text(
            text = value,
            color = NgaruiyasGreen,
            fontSize = 8.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(
            modifier = Modifier.height(2.dp)
        )

        Text(
            text = label,
            color = NgaruiyasTextSecondary,
            fontSize = 8.sp
        )
    }
}


// =====================================================
// JOURNEY STEP
// =====================================================

@Composable
private fun InvestmentJourneyStep(
    number: String,
    title: String,
    description: String
) {

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 6.dp),
        verticalAlignment = Alignment.Top
    ) {

        Box(
            modifier = Modifier
                .size(34.dp)
                .clip(CircleShape)
                .background(NgaruiyasGreen),
            contentAlignment = Alignment.Center
        ) {

            Text(
                text = number,
                color = Color.White,
                fontSize = 8.sp,
                fontWeight = FontWeight.Bold
            )
        }

        Spacer(
            modifier = Modifier.width(10.dp)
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

            Text(
                text = description,
                color = NgaruiyasTextSecondary,
                fontSize = 9.sp,
                lineHeight = 14.sp
            )
        }
    }
}


// =====================================================
// PORTFOLIO MINI CARD
// =====================================================

@Composable
private fun PortfolioMiniCard(
    modifier: Modifier,
    title: String,
    value: String
) {

    Column(
        modifier = modifier
            .clip(RoundedCornerShape(13.dp))
            .background(
                Color.White.copy(alpha = 0.10f)
            )
            .padding(10.dp)
    ) {

        Text(
            text = value,
            color = NgaruiyasGold,
            fontSize = 16.sp,
            fontWeight = FontWeight.Bold
        )

        Text(
            text = title,
            color = Color.White.copy(alpha = 0.75f),
            fontSize = 8.sp
        )
    }
}

