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
import androidx.compose.material.icons.outlined.Architecture
import androidx.compose.material.icons.outlined.ArrowBack
import androidx.compose.material.icons.outlined.Business
import androidx.compose.material.icons.outlined.CheckCircle
import androidx.compose.material.icons.outlined.Gavel
import androidx.compose.material.icons.outlined.LocationOn
import androidx.compose.material.icons.outlined.Security
import androidx.compose.material.icons.outlined.Straighten
import androidx.compose.material.icons.outlined.SupportAgent
import androidx.compose.material.icons.outlined.Verified
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.kelvin.ngaruiyas.ui.theme.NgaruiyasGold
import com.kelvin.ngaruiyas.ui.theme.NgaruiyasGreen
import com.kelvin.ngaruiyas.ui.theme.NgaruiyasIvory
import com.kelvin.ngaruiyas.ui.theme.NgaruiyasText
import com.kelvin.ngaruiyas.ui.theme.NgaruiyasTextSecondary

@Composable
fun ProfessionalNetworkScreen(
    navController: NavController
) {

    var selectedCategory by remember {
        mutableIntStateOf(0)
    }

    val categories = listOf(
        "All",
        "Lawyers",
        "Surveyors",
        "Valuers",
        "Architects"
    )

    Scaffold(
        containerColor = NgaruiyasIvory,

        topBar = {

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(
                        NgaruiyasIvory
                    )
                    .padding(
                        horizontal = 14.dp,
                        vertical = 10.dp
                    ),

                verticalAlignment =
                    Alignment.CenterVertically
            ) {

                IconButton(
                    onClick = {
                        navController.popBackStack()
                    }
                ) {

                    Icon(
                        imageVector =
                            Icons.Outlined.ArrowBack,

                        contentDescription =
                            "Back",

                        tint =
                            NgaruiyasGreen
                    )
                }

                Column(
                    modifier =
                        Modifier.weight(1f)
                ) {

                    Text(
                        text =
                            "PROFESSIONAL NETWORK",

                        color =
                            NgaruiyasGreen,

                        fontSize = 10.sp,

                        fontWeight =
                            FontWeight.Bold,

                        letterSpacing = 1.3.sp
                    )

                    Text(
                        text =
                            "The right expert for every journey",

                        color =
                            NgaruiyasText,

                        fontSize = 17.sp,

                        fontWeight =
                            FontWeight.Bold
                    )
                }

                Icon(
                    imageVector =
                        Icons.Outlined.SupportAgent,

                    contentDescription =
                        null,

                    tint =
                        NgaruiyasGreen,

                    modifier =
                        Modifier
                            .padding(end = 8.dp)
                            .size(23.dp)
                )
            }
        }

    ) { innerPadding ->

        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    NgaruiyasIvory
                )
                .padding(innerPadding),

            verticalArrangement =
                Arrangement.spacedBy(17.dp)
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
                        .clip(
                            RoundedCornerShape(24.dp)
                        )
                        .background(
                            NgaruiyasGreen
                        )
                        .padding(21.dp)
                ) {

                    Text(
                        text =
                            "PROPERTY EXPERTISE",

                        color =
                            NgaruiyasGold,

                        fontSize = 10.sp,

                        fontWeight =
                            FontWeight.Bold,

                        letterSpacing = 1.4.sp
                    )

                    Spacer(
                        modifier =
                            Modifier.height(7.dp)
                    )

                    Text(
                        text =
                            "Don't navigate the journey alone.",

                        color =
                            Color.White,

                        fontSize = 24.sp,

                        fontWeight =
                            FontWeight.Bold,

                        lineHeight = 30.sp
                    )

                    Spacer(
                        modifier =
                            Modifier.height(7.dp)
                    )

                    Text(
                        text =
                            "A future network designed to connect property seekers with the right professionals at the right stage of their journey.",

                        color =
                            Color.White.copy(
                                alpha = 0.80f
                            ),

                        fontSize = 11.sp,

                        lineHeight = 18.sp
                    )
                }
            }

            // =================================================
            // CATEGORIES
            // =================================================

            item {

                Column {

                    Text(
                        text =
                            "Find an expert",

                        modifier =
                            Modifier.padding(
                                horizontal = 20.dp
                            ),

                        color =
                            NgaruiyasText,

                        fontSize = 19.sp,

                        fontWeight =
                            FontWeight.Bold
                    )

                    Spacer(
                        modifier =
                            Modifier.height(10.dp)
                    )

                    Row(
                        modifier = Modifier
                            .horizontalScroll(
                                rememberScrollState()
                            )
                            .padding(
                                horizontal = 20.dp
                            ),

                        horizontalArrangement =
                            Arrangement.spacedBy(9.dp)
                    ) {

                        categories.forEachIndexed {
                                index,
                                category ->

                            ProfessionalCategoryChip(
                                title =
                                    category,

                                selected =
                                    selectedCategory ==
                                            index,

                                onClick = {
                                    selectedCategory =
                                        index
                                }
                            )
                        }
                    }
                }
            }

            // =================================================
            // PROFESSIONAL CARDS
            // =================================================

            item {

                Column {

                    // ALL / LAWYERS

                    if (
                        selectedCategory == 0 ||
                        selectedCategory == 1
                    ) {

                        ProfessionalCard(
                            icon =
                                Icons.Outlined.Gavel,

                            category =
                                "LEGAL",

                            title =
                                "Property Lawyers",

                            description =
                                "Future legal support for property and land journeys.",

                            location =
                                "Kenya • Property Law",

                            verified = true
                        )

                        Spacer(
                            modifier =
                                Modifier.height(10.dp)
                        )
                    }

                    // ALL / SURVEYORS

                    if (
                        selectedCategory == 0 ||
                        selectedCategory == 2
                    ) {

                        ProfessionalCard(
                            icon =
                                Icons.Outlined.Straighten,

                            category =
                                "LAND",

                            title =
                                "Surveyors",

                            description =
                                "Future land and boundary expertise for property decisions.",

                            location =
                                "Kenya • Land Surveying",

                            verified = true
                        )

                        Spacer(
                            modifier =
                                Modifier.height(10.dp)
                        )
                    }

                    // ALL / VALUERS

                    if (
                        selectedCategory == 0 ||
                        selectedCategory == 3
                    ) {

                        ProfessionalCard(
                            icon =
                                Icons.Outlined.Business,

                            category =
                                "VALUATION",

                            title =
                                "Property Valuers",

                            description =
                                "Future property valuation and market insight.",

                            location =
                                "Kenya • Property Valuation",

                            verified = true
                        )

                        Spacer(
                            modifier =
                                Modifier.height(10.dp)
                        )
                    }

                    // ALL / ARCHITECTS

                    if (
                        selectedCategory == 0 ||
                        selectedCategory == 4
                    ) {

                        ProfessionalCard(
                            icon =
                                Icons.Outlined.Architecture,

                            category =
                                "DESIGN",

                            title =
                                "Architects",

                            description =
                                "Future development and building design support.",

                            location =
                                "Kenya • Architecture",

                            verified = true
                        )
                    }
                }
            }

            // =================================================
            // HOW IT WORKS
            // =================================================

            item {

                Column(
                    modifier = Modifier
                        .padding(
                            horizontal = 20.dp
                        )
                        .fillMaxWidth()
                        .clip(
                            RoundedCornerShape(22.dp)
                        )
                        .background(
                            Color.White
                        )
                        .padding(19.dp)
                ) {

                    Text(
                        text =
                            "HOW IT COULD WORK",

                        color =
                            NgaruiyasGreen,

                        fontSize = 10.sp,

                        fontWeight =
                            FontWeight.Bold,

                        letterSpacing = 1.2.sp
                    )

                    Spacer(
                        modifier =
                            Modifier.height(13.dp)
                    )

                    NetworkStep(
                        number =
                            "01",

                        title =
                            "Choose your need",

                        description =
                            "Tell NGA'RUIYA'S what type of expertise you need."
                    )

                    NetworkStep(
                        number =
                            "02",

                        title =
                            "Discover professionals",

                        description =
                            "Explore professionals based on your property journey."
                    )

                    NetworkStep(
                        number =
                            "03",

                        title =
                            "Connect",

                        description =
                            "Move into a future consultation or professional service."
                    )
                }
            }

            // =================================================
            // TRUST
            // =================================================

            item {

                Row(
                    modifier = Modifier
                        .padding(
                            horizontal = 20.dp
                        )
                        .fillMaxWidth()
                        .clip(
                            RoundedCornerShape(21.dp)
                        )
                        .background(
                            NgaruiyasGreen.copy(
                                alpha = 0.07f
                            )
                        )
                        .padding(18.dp),

                    verticalAlignment =
                        Alignment.CenterVertically
                ) {

                    Box(
                        modifier = Modifier
                            .size(45.dp)
                            .clip(
                                CircleShape
                            )
                            .background(
                                NgaruiyasGreen.copy(
                                    alpha = 0.10f
                                )
                            ),

                        contentAlignment =
                            Alignment.Center
                    ) {

                        Icon(
                            imageVector =
                                Icons.Outlined.Security,

                            contentDescription =
                                null,

                            tint =
                                NgaruiyasGreen,

                            modifier =
                                Modifier.size(23.dp)
                        )
                    }

                    Spacer(
                        modifier =
                            Modifier.width(11.dp)
                    )

                    Column {

                        Text(
                            text =
                                "Built around trust",

                            color =
                                NgaruiyasText,

                            fontSize = 14.sp,

                            fontWeight =
                                FontWeight.Bold
                        )

                        Text(
                            text =
                                "Future professional verification can help users make more informed decisions.",

                            color =
                                NgaruiyasTextSecondary,

                            fontSize = 10.sp,

                            lineHeight = 15.sp
                        )
                    }
                }
            }

            // =================================================
            // CTA
            // =================================================

            item {

                Box(
                    modifier = Modifier
                        .padding(
                            horizontal = 20.dp
                        )
                        .fillMaxWidth()
                        .clip(
                            RoundedCornerShape(17.dp)
                        )
                        .background(
                            NgaruiyasGreen
                        )
                        .clickable {
                            // Future professional matching.
                        }
                        .padding(
                            vertical = 16.dp
                        ),

                    contentAlignment =
                        Alignment.Center
                ) {

                    Text(
                        text =
                            "FIND THE RIGHT PROFESSIONAL",

                        color =
                            Color.White,

                        fontSize = 11.sp,

                        fontWeight =
                            FontWeight.Bold,

                        letterSpacing = 0.7.sp
                    )
                }
            }

            item {

                Spacer(
                    modifier =
                        Modifier.height(20.dp)
                )
            }
        }
    }
}


// =====================================================
// CATEGORY CHIP
// =====================================================

@Composable
private fun ProfessionalCategoryChip(
    title: String,
    selected: Boolean,
    onClick: () -> Unit
) {

    Box(
        modifier = Modifier
            .clip(
                RoundedCornerShape(50.dp)
            )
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
            text =
                title,

            color =
                if (selected) {
                    Color.White
                } else {
                    NgaruiyasText
                },

            fontSize = 10.sp,

            fontWeight =
                FontWeight.SemiBold
        )
    }
}


// =====================================================
// PROFESSIONAL CARD
// =====================================================

@Composable
private fun ProfessionalCard(
    icon: ImageVector,
    category: String,
    title: String,
    description: String,
    location: String,
    verified: Boolean
) {

    Row(
        modifier = Modifier
            .padding(
                horizontal = 20.dp
            )
            .fillMaxWidth()
            .clip(
                RoundedCornerShape(21.dp)
            )
            .background(
                Color.White
            )
            .padding(14.dp),

        verticalAlignment =
            Alignment.CenterVertically
    ) {

        Box(
            modifier = Modifier
                .size(58.dp)
                .clip(
                    RoundedCornerShape(17.dp)
                )
                .background(
                    NgaruiyasGreen.copy(
                        alpha = 0.09f
                    )
                ),

            contentAlignment =
                Alignment.Center
        ) {

            Icon(
                imageVector =
                    icon,

                contentDescription =
                    null,

                tint =
                    NgaruiyasGreen,

                modifier =
                    Modifier.size(29.dp)
            )
        }

        Spacer(
            modifier =
                Modifier.width(12.dp)
        )

        Column(
            modifier =
                Modifier.weight(1f)
        ) {

            Text(
                text =
                    category,

                color =
                    NgaruiyasGreen,

                fontSize = 8.sp,

                fontWeight =
                    FontWeight.Bold,

                letterSpacing = 1.sp
            )

            Spacer(
                modifier =
                    Modifier.height(3.dp)
            )

            Row(
                verticalAlignment =
                    Alignment.CenterVertically
            ) {

                Text(
                    text =
                        title,

                    color =
                        NgaruiyasText,

                    fontSize = 14.sp,

                    fontWeight =
                        FontWeight.Bold
                )

                if (verified) {

                    Spacer(
                        modifier =
                            Modifier.width(5.dp)
                    )

                    Icon(
                        imageVector =
                            Icons.Outlined.Verified,

                        contentDescription =
                            "Verified",

                        tint =
                            NgaruiyasGreen,

                        modifier =
                            Modifier.size(15.dp)
                    )
                }
            }

            Spacer(
                modifier =
                    Modifier.height(3.dp)
            )

            Text(
                text =
                    description,

                color =
                    NgaruiyasTextSecondary,

                fontSize = 9.sp,

                lineHeight = 14.sp
            )

            Spacer(
                modifier =
                    Modifier.height(3.dp)
            )

            Row(
                verticalAlignment =
                    Alignment.CenterVertically
            ) {

                Icon(
                    imageVector =
                        Icons.Outlined.LocationOn,

                    contentDescription =
                        null,

                    tint =
                        NgaruiyasTextSecondary,

                    modifier =
                        Modifier.size(12.dp)
                )

                Spacer(
                    modifier =
                        Modifier.width(3.dp)
                )

                Text(
                    text =
                        location,

                    color =
                        NgaruiyasTextSecondary,

                    fontSize = 8.sp
                )
            }
        }

        Icon(
            imageVector =
                Icons.Outlined.CheckCircle,

            contentDescription =
                null,

            tint =
                NgaruiyasGreen,

            modifier =
                Modifier.size(19.dp)
        )
    }
}


// =====================================================
// NETWORK STEP
// =====================================================

@Composable
private fun NetworkStep(
    number: String,
    title: String,
    description: String
) {

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(
                vertical = 7.dp
            ),

        verticalAlignment =
            Alignment.Top
    ) {

        Box(
            modifier = Modifier
                .size(35.dp)
                .clip(
                    CircleShape
                )
                .background(
                    NgaruiyasGreen
                ),

            contentAlignment =
                Alignment.Center
        ) {

            Text(
                text =
                    number,

                color =
                    Color.White,

                fontSize = 8.sp,

                fontWeight =
                    FontWeight.Bold
            )
        }

        Spacer(
            modifier =
                Modifier.width(10.dp)
        )

        Column(
            modifier =
                Modifier.weight(1f)
        ) {

            Text(
                text =
                    title,

                color =
                    NgaruiyasText,

                fontSize = 12.sp,

                fontWeight =
                    FontWeight.Bold
            )

            Text(
                text =
                    description,

                color =
                    NgaruiyasTextSecondary,

                fontSize = 9.sp,

                lineHeight = 14.sp
            )
        }
    }
}