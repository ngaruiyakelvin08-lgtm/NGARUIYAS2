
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
import androidx.compose.material.icons.outlined.Build
import androidx.compose.material.icons.outlined.DirectionsCar
import androidx.compose.material.icons.outlined.ElectricBolt
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.LocalShipping
import androidx.compose.material.icons.outlined.Security
import androidx.compose.material.icons.outlined.Spa
import androidx.compose.material.icons.outlined.WaterDrop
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
fun ServicesEcosystemScreen(
    navController: NavController
) {

    var selectedCategory by remember {
        mutableIntStateOf(0)
    }

    val categories = listOf(
        "All",
        "Build",
        "Move",
        "Protect",
        "Smart Home"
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
                            "SERVICES ECOSYSTEM",

                        color =
                            NgaruiyasGreen,

                        fontSize = 10.sp,

                        fontWeight =
                            FontWeight.Bold,

                        letterSpacing = 1.4.sp
                    )

                    Text(
                        text =
                            "Everything around your property",

                        color =
                            NgaruiyasText,

                        fontSize = 17.sp,

                        fontWeight =
                            FontWeight.Bold
                    )
                }

                Icon(
                    imageVector =
                        Icons.Outlined.Home,

                    contentDescription =
                        null,

                    tint =
                        NgaruiyasGreen,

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
                            vertical = 7.dp
                        )
                        .fillMaxWidth()
                        .clip(
                            RoundedCornerShape(25.dp)
                        )
                        .background(
                            NgaruiyasGreen
                        )
                        .padding(22.dp)
                ) {

                    Box(
                        modifier = Modifier
                            .size(52.dp)
                            .clip(CircleShape)
                            .background(
                                Color.White.copy(
                                    alpha = 0.10f
                                )
                            ),

                        contentAlignment =
                            Alignment.Center
                    ) {

                        Icon(
                            imageVector =
                                Icons.Outlined.Build,

                            contentDescription =
                                null,

                            tint =
                                NgaruiyasGold,

                            modifier =
                                Modifier.size(28.dp)
                        )
                    }

                    Spacer(
                        modifier =
                            Modifier.height(13.dp)
                    )

                    Text(
                        text =
                            "THE PROPERTY ECOSYSTEM",

                        color =
                            NgaruiyasGold,

                        fontSize = 10.sp,

                        fontWeight =
                            FontWeight.Bold,

                        letterSpacing = 1.3.sp
                    )

                    Spacer(
                        modifier =
                            Modifier.height(6.dp)
                    )

                    Text(
                        text =
                            "More than finding a property.",

                        color =
                            Color.White,

                        fontSize = 24.sp,

                        fontWeight =
                            FontWeight.Bold
                    )

                    Spacer(
                        modifier =
                            Modifier.height(7.dp)
                    )

                    Text(
                        text =
                            "A future where NGA'RUIYA'S connects the entire property journey — from building and moving to protection, smart living and property care.",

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
                            "Explore services",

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

                            ServiceCategoryChip(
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
            // SERVICES
            // =================================================

            item {

                Column {

                    // -----------------------------------------
                    // ALL / BUILD
                    // -----------------------------------------

                    if (
                        selectedCategory == 0 ||
                        selectedCategory == 1
                    ) {

                        ServiceCard(
                            icon =
                                Icons.Outlined.Architecture,

                            title =
                                "Construction Center",

                            description =
                                "Future access to building professionals, materials and construction services.",

                            category =
                                "BUILD",

                            action =
                                "EXPLORE"
                        )

                        Spacer(
                            modifier =
                                Modifier.height(10.dp)
                        )
                    }

                    // -----------------------------------------
                    // ALL / MOVE
                    // -----------------------------------------

                    if (
                        selectedCategory == 0 ||
                        selectedCategory == 2
                    ) {

                        ServiceCard(
                            icon =
                                Icons.Outlined.LocalShipping,

                            title =
                                "Moving Services",

                            description =
                                "Future support for moving into your new home or property.",

                            category =
                                "MOVE",

                            action =
                                "DISCOVER"
                        )

                        Spacer(
                            modifier =
                                Modifier.height(10.dp)
                        )
                    }

                    // -----------------------------------------
                    // ALL / PROTECT
                    // -----------------------------------------

                    if (
                        selectedCategory == 0 ||
                        selectedCategory == 3
                    ) {

                        ServiceCard(
                            icon =
                                Icons.Outlined.Security,

                            title =
                                "Property Protection",

                            description =
                                "Future insurance and property-protection solutions in one ecosystem.",

                            category =
                                "PROTECT",

                            action =
                                "LEARN MORE"
                        )

                        Spacer(
                            modifier =
                                Modifier.height(10.dp)
                        )
                    }

                    // -----------------------------------------
                    // ALL / SMART HOME
                    // -----------------------------------------

                    if (
                        selectedCategory == 0 ||
                        selectedCategory == 4
                    ) {

                        ServiceCard(
                            icon =
                                Icons.Outlined.ElectricBolt,

                            title =
                                "Smart Home",

                            description =
                                "Future smart-home technology, energy solutions and connected living.",

                            category =
                                "SMART",

                            action =
                                "EXPLORE"
                        )
                    }
                }
            }

            // =================================================
            // LIFESTYLE
            // =================================================

            item {

                Column(
                    modifier = Modifier
                        .padding(
                            horizontal = 20.dp
                        )
                        .fillMaxWidth()
                ) {

                    Text(
                        text =
                            "LIFESTYLE AROUND YOUR PROPERTY",

                        color =
                            NgaruiyasGreen,

                        fontSize = 10.sp,

                        fontWeight =
                            FontWeight.Bold,

                        letterSpacing = 1.2.sp
                    )

                    Spacer(
                        modifier =
                            Modifier.height(10.dp)
                    )

                    Row(
                        modifier =
                            Modifier.fillMaxWidth(),

                        horizontalArrangement =
                            Arrangement.spacedBy(9.dp)
                    ) {

                        LifestyleCard(
                            modifier =
                                Modifier.weight(1f),

                            icon =
                                Icons.Outlined.Spa,

                            title =
                                "Home Care"
                        )

                        LifestyleCard(
                            modifier =
                                Modifier.weight(1f),

                            icon =
                                Icons.Outlined.WaterDrop,

                            title =
                                "Utilities"
                        )

                        LifestyleCard(
                            modifier =
                                Modifier.weight(1f),

                            icon =
                                Icons.Outlined.DirectionsCar,

                            title =
                                "Mobility"
                        )
                    }
                }
            }

            // =================================================
            // CONNECTED JOURNEY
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
                            "ONE CONNECTED JOURNEY",

                        color =
                            NgaruiyasGreen,

                        fontSize = 10.sp,

                        fontWeight =
                            FontWeight.Bold,

                        letterSpacing = 1.1.sp
                    )

                    Spacer(
                        modifier =
                            Modifier.height(8.dp)
                    )

                    Text(
                        text =
                            "From land to lifestyle.",

                        color =
                            NgaruiyasText,

                        fontSize = 18.sp,

                        fontWeight =
                            FontWeight.Bold
                    )

                    Spacer(
                        modifier =
                            Modifier.height(7.dp)
                    )

                    Text(
                        text =
                            "Imagine finding land, building a home, protecting it, moving in and managing your property through one connected experience.",

                        color =
                            NgaruiyasTextSecondary,

                        fontSize = 10.sp,

                        lineHeight = 16.sp
                    )

                    Spacer(
                        modifier =
                            Modifier.height(15.dp)
                    )

                    ConnectedStep(
                        number =
                            "01",

                        title =
                            "Find",

                        description =
                            "Discover property or land."
                    )

                    ConnectedStep(
                        number =
                            "02",

                        title =
                            "Build",

                        description =
                            "Connect with construction services."
                    )

                    ConnectedStep(
                        number =
                            "03",

                        title =
                            "Protect",

                        description =
                            "Explore future protection solutions."
                    )

                    ConnectedStep(
                        number =
                            "04",

                        title =
                            "Live",

                        description =
                            "Manage your property lifestyle."
                    )
                }
            }

            // =================================================
            // FUTURE MARKETPLACE
            // =================================================

            item {

                Column(
                    modifier = Modifier
                        .padding(
                            horizontal = 20.dp
                        )
                        .fillMaxWidth()
                        .clip(
                            RoundedCornerShape(23.dp)
                        )
                        .background(
                            NgaruiyasGreen
                        )
                        .padding(20.dp)
                ) {

                    Row(
                        verticalAlignment =
                            Alignment.CenterVertically
                    ) {

                        Icon(
                            imageVector =
                                Icons.Outlined.Build,

                            contentDescription =
                                null,

                            tint =
                                NgaruiyasGold,

                            modifier =
                                Modifier.size(24.dp)
                        )

                        Spacer(
                            modifier =
                                Modifier.width(9.dp)
                        )

                        Text(
                            text =
                                "FUTURE SERVICES MARKETPLACE",

                            color =
                                NgaruiyasGold,

                            fontSize = 9.sp,

                            fontWeight =
                                FontWeight.Bold,

                            letterSpacing = 1.sp
                        )
                    }

                    Spacer(
                        modifier =
                            Modifier.height(10.dp)
                    )

                    Text(
                        text =
                            "A marketplace built around property.",

                        color =
                            Color.White,

                        fontSize = 18.sp,

                        fontWeight =
                            FontWeight.Bold
                    )

                    Spacer(
                        modifier =
                            Modifier.height(6.dp)
                    )

                    Text(
                        text =
                            "Companies and service providers could eventually showcase their solutions to people already looking for property-related services.",

                        color =
                            Color.White.copy(
                                alpha = 0.78f
                            ),

                        fontSize = 10.sp,

                        lineHeight = 16.sp
                    )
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
                            NgaruiyasGold
                        )
                        .clickable {
                            // Future service marketplace.
                        }
                        .padding(
                            vertical = 16.dp
                        ),

                    contentAlignment =
                        Alignment.Center
                ) {

                    Text(
                        text =
                            "EXPLORE THE ECOSYSTEM",

                        color =
                            NgaruiyasGreen,

                        fontSize = 11.sp,

                        fontWeight =
                            FontWeight.Bold,

                        letterSpacing = 0.8.sp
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
private fun ServiceCategoryChip(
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
// SERVICE CARD
// =====================================================

@Composable
private fun ServiceCard(
    icon: ImageVector,
    title: String,
    description: String,
    category: String,
    action: String
) {

    Column(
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
            .padding(15.dp)
    ) {

        Row(
            verticalAlignment =
                Alignment.CenterVertically
        ) {

            Box(
                modifier = Modifier
                    .size(52.dp)
                    .clip(
                        RoundedCornerShape(15.dp)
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
                        Modifier.size(27.dp)
                )
            }

            Spacer(
                modifier =
                    Modifier.width(11.dp)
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

                Text(
                    text =
                        title,

                    color =
                        NgaruiyasText,

                    fontSize = 14.sp,

                    fontWeight =
                        FontWeight.Bold
                )
            }

            Box(
                modifier = Modifier
                    .clip(
                        RoundedCornerShape(9.dp)
                    )
                    .background(
                        NgaruiyasGreen.copy(
                            alpha = 0.08f
                        )
                    )
                    .padding(
                        horizontal = 8.dp,
                        vertical = 6.dp
                    )
            ) {

                Text(
                    text =
                        action,

                    color =
                        NgaruiyasGreen,

                    fontSize = 7.sp,

                    fontWeight =
                        FontWeight.Bold
                )
            }
        }

        Spacer(
            modifier =
                Modifier.height(11.dp)
        )

        Text(
            text =
                description,

            color =
                NgaruiyasTextSecondary,

            fontSize = 10.sp,

            lineHeight = 15.sp
        )
    }
}


// =====================================================
// LIFESTYLE CARD
// =====================================================

@Composable
private fun LifestyleCard(
    modifier: Modifier,
    icon: ImageVector,
    title: String
) {

    Column(
        modifier = modifier
            .clip(
                RoundedCornerShape(17.dp)
            )
            .background(
                Color.White
            )
            .padding(
                vertical = 14.dp,
                horizontal = 8.dp
            ),

        horizontalAlignment =
            Alignment.CenterHorizontally
    ) {

        Box(
            modifier = Modifier
                .size(39.dp)
                .clip(
                    CircleShape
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
                    Modifier.size(20.dp)
            )
        }

        Spacer(
            modifier =
                Modifier.height(7.dp)
        )

        Text(
            text =
                title,

            color =
                NgaruiyasText,

            fontSize = 9.sp,

            fontWeight =
                FontWeight.Bold
        )
    }
}


// =====================================================
// CONNECTED STEP
// =====================================================

@Composable
private fun ConnectedStep(
    number: String,
    title: String,
    description: String
) {

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(
                vertical = 6.dp
            ),

        verticalAlignment =
            Alignment.Top
    ) {

        Box(
            modifier = Modifier
                .size(34.dp)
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
