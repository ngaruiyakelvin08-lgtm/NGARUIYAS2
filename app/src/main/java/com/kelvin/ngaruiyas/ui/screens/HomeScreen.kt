package com.kelvin.ngaruiyas.ui.screens

import androidx.compose.foundation.Image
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
import androidx.compose.material.icons.automirrored.outlined.TrendingUp
import androidx.compose.material.icons.outlined.Apps
import androidx.compose.material.icons.outlined.Business
import androidx.compose.material.icons.outlined.Favorite
import androidx.compose.material.icons.outlined.FavoriteBorder
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.Landscape
import androidx.compose.material.icons.outlined.LocationOn
import androidx.compose.material.icons.outlined.NotificationsNone
import androidx.compose.material.icons.outlined.Search
import androidx.compose.material.icons.outlined.Security
import androidx.compose.material.icons.outlined.Tune
import androidx.compose.material.icons.outlined.Verified
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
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
import com.components.AiAssistantCard
import com.components.CategoryCard
import com.components.FeatureCard
import com.components.SectionHeader
import com.components.TrustCard
import com.google.firebase.auth.FirebaseAuth
import com.kelvin.ngaruiyas.R
import model.Property
import com.data.viewmodel.PropertyViewModel
import com.data.SavedPropertyViewModel
import com.kelvin.ngaruiyas.ui.theme.NgaruiyasGold
import com.kelvin.ngaruiyas.ui.theme.NgaruiyasGreen
import com.kelvin.ngaruiyas.ui.theme.NgaruiyasIvory
import com.kelvin.ngaruiyas.ui.theme.NgaruiyasText
import com.kelvin.ngaruiyas.ui.theme.NgaruiyasTextSecondary
import com.navigation.Routes

@Composable
fun HomeScreen(
    navController: NavController
) {

    // =====================================================
    // SEARCH
    // =====================================================

    var searchText by remember {
        mutableStateOf("")
    }

    // =====================================================
    // CURRENT USER
    // =====================================================

    val currentUser = remember {
        FirebaseAuth.getInstance().currentUser
    }

    val userEmail =
        currentUser?.email.orEmpty()

    val userName =
        remember(userEmail) {
            userEmail
                .substringBefore("@")
                .replaceFirstChar {
                    if (it.isLowerCase()) {
                        it.titlecase()
                    } else {
                        it.toString()
                    }
                }
        }

    // =====================================================
    // PROPERTY VIEW MODEL
    // =====================================================

    val propertyViewModel =
        remember {
            PropertyViewModel()
        }

    val properties by
    propertyViewModel.properties.collectAsState()

    val isLoading by
    propertyViewModel.isLoading.collectAsState()

    LaunchedEffect(Unit) {
        propertyViewModel.loadProperties()
    }

    // =====================================================
    // PROPERTY
    // =====================================================

    val firebaseProperty =
        properties.firstOrNull()

    /*
     * This keeps the presentation property visible while
     * Firebase is being completed.
     *
     * ID MUST match the Firebase node:
     *
     * properties
     * └── property_001
     */

    val featuredProperty =
        firebaseProperty ?: Property(
            id = "property_001",
            title = "Modern 4-Bedroom Villa",
            location = "Karen, Nairobi • 0.5 Acres",
            description =
                "A modern family villa in Karen, Nairobi.",
            price = "KES 48M",
            type = "House",
            imageUrl = "",
            verified = true,
            sellerId = "",
            createdAt = 0L
        )

    val recentProperties =
        if (properties.isNotEmpty()) {
            properties.take(5)
        } else {
            listOf(featuredProperty)
        }

    // =====================================================
    // SAVED PROPERTY
    // =====================================================

    val savedViewModel =
        remember {
            SavedPropertyViewModel()
        }

    var isFeaturedSaved by remember {
        mutableStateOf(false)
    }

    var isSavingFeatured by remember {
        mutableStateOf(false)
    }

    var saveMessage by remember {
        mutableStateOf("")
    }

    // =====================================================
    // CHECK SAVED STATE
    // =====================================================

    LaunchedEffect(featuredProperty.id) {

        if (featuredProperty.id.isNotBlank()) {

            savedViewModel.checkIfSaved(
                featuredProperty.id
            ) { saved ->

                isFeaturedSaved = saved
            }
        }
    }

    // =====================================================
    // SCREEN
    // =====================================================

    Scaffold(
        containerColor =
            NgaruiyasIvory,

        bottomBar = {
            HomeBottomBar(
                navController = navController
            )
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
                Arrangement.spacedBy(16.dp)
        ) {

            // =================================================
            // HEADER
            // =================================================

            item {

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(
                            start = 20.dp,
                            end = 12.dp,
                            top = 18.dp
                        ),

                    verticalAlignment =
                        Alignment.CenterVertically
                ) {

                    Row(
                        modifier =
                            Modifier.weight(1f),

                        verticalAlignment =
                            Alignment.CenterVertically
                    ) {

                        Box(
                            modifier = Modifier
                                .size(50.dp)
                                .clip(CircleShape)
                                .background(
                                    NgaruiyasGreen
                                ),

                            contentAlignment =
                                Alignment.Center
                        ) {

                            Text(
                                text =
                                    if (
                                        userName.isNotEmpty()
                                    ) {
                                        userName
                                            .first()
                                            .uppercase()
                                    } else {
                                        "N"
                                    },

                                color =
                                    NgaruiyasGold,

                                fontSize = 27.sp,

                                fontWeight =
                                    FontWeight.Bold
                            )
                        }

                        Spacer(
                            modifier =
                                Modifier.width(10.dp)
                        )

                        Column {

                            Text(
                                text =
                                    if (
                                        userName.isNotEmpty()
                                    ) {
                                        "Hello, $userName"
                                    } else {
                                        "NGA'RUIYA'S"
                                    },

                                color =
                                    NgaruiyasGreen,

                                fontSize = 18.sp,

                                fontWeight =
                                    FontWeight.Bold,

                                letterSpacing = 0.5.sp
                            )

                            Text(
                                text =
                                    "PROPERTY • LAND • TRUST",

                                color =
                                    NgaruiyasTextSecondary,

                                fontSize = 8.sp,

                                letterSpacing = 1.sp
                            )
                        }
                    }

                    IconButton(
                        onClick = {}
                    ) {

                        Icon(
                            imageVector =
                                Icons.Outlined.NotificationsNone,

                            contentDescription =
                                "Notifications",

                            tint =
                                NgaruiyasText
                        )
                    }
                }
            }

            // =================================================
            // HERO
            // =================================================

            item {

                Column(
                    modifier =
                        Modifier.padding(
                            horizontal = 20.dp
                        )
                ) {

                    Text(
                        text =
                            "WELCOME TO NGA'RUIYA'S",

                        color =
                            NgaruiyasGreen,

                        fontSize = 11.sp,

                        fontWeight =
                            FontWeight.Bold,

                        letterSpacing = 1.6.sp
                    )

                    Spacer(
                        modifier =
                            Modifier.height(6.dp)
                    )

                    Text(
                        text =
                            "Find a place.\nBuild your future.",

                        color =
                            NgaruiyasText,

                        fontSize = 31.sp,

                        fontWeight =
                            FontWeight.Bold,

                        lineHeight = 36.sp
                    )

                    Spacer(
                        modifier =
                            Modifier.height(7.dp)
                    )

                    Text(
                        text =
                            "Homes, land, commercial spaces, investment opportunities and trusted property services — all in one journey.",

                        color =
                            NgaruiyasTextSecondary,

                        fontSize = 13.sp,

                        lineHeight = 20.sp
                    )
                }
            }

            // =================================================
            // SEARCH
            // =================================================

            item {

                OutlinedTextField(
                    value =
                        searchText,

                    onValueChange = {
                        searchText = it
                    },

                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(
                            horizontal = 20.dp
                        ),

                    singleLine = true,

                    placeholder = {
                        Text(
                            text =
                                "Search homes, land, locations..."
                        )
                    },

                    leadingIcon = {

                        Icon(
                            imageVector =
                                Icons.Outlined.Search,

                            contentDescription =
                                "Search",

                            tint =
                                NgaruiyasGreen
                        )
                    },

                    trailingIcon = {

                        IconButton(
                            onClick = {

                                navController.navigate(
                                    Routes.Explore.route
                                )
                            }
                        ) {

                            Box(
                                modifier = Modifier
                                    .size(42.dp)
                                    .clip(CircleShape)
                                    .background(
                                        NgaruiyasGreen
                                    ),

                                contentAlignment =
                                    Alignment.Center
                            ) {

                                Icon(
                                    imageVector =
                                        Icons.Outlined.Tune,

                                    contentDescription =
                                        "Filters",

                                    tint =
                                        NgaruiyasGold
                                )
                            }
                        }
                    },

                    shape =
                        RoundedCornerShape(18.dp),

                    colors =
                        OutlinedTextFieldDefaults.colors(
                            focusedBorderColor =
                                NgaruiyasGreen,

                            unfocusedBorderColor =
                                Color.Black.copy(
                                    alpha = 0.12f
                                ),

                            focusedContainerColor =
                                Color.White,

                            unfocusedContainerColor =
                                Color.White
                        )
                )
            }

            // =================================================
            // QUICK ACTIONS
            // =================================================

            item {

                Column {

                    SectionHeader(
                        title =
                            "Quick actions"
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
                            Arrangement.spacedBy(10.dp)
                    ) {

                        QuickActionCard(
                            icon =
                                Icons.Outlined.Home,

                            title =
                                "Find Home",

                            subtitle =
                                "Homes",

                            onClick = {
                                navController.navigate(
                                    Routes.Explore.route
                                )
                            }
                        )

                        QuickActionCard(
                            icon =
                                Icons.Outlined.Landscape,

                            title =
                                "Explore Land",

                            subtitle =
                                "Land",

                            onClick = {
                                navController.navigate(
                                    Routes.LandExplorer.route
                                )
                            }
                        )

                        QuickActionCard(
                            icon =
                                Icons.AutoMirrored.Outlined.TrendingUp,

                            title =
                                "Invest",

                            subtitle =
                                "Opportunities",

                            onClick = {
                                navController.navigate(
                                    Routes.InvestmentCenter.route
                                )
                            }
                        )

                        QuickActionCard(
                            icon =
                                Icons.Outlined.Apps,

                            title =
                                "Services",

                            subtitle =
                                "Ecosystem",

                            onClick = {
                                navController.navigate(
                                    Routes.ServicesEcosystem.route
                                )
                            }
                        )
                    }
                }
            }

            // =================================================
            // FEATURED PROPERTY
            // =================================================

            item {

                if (isLoading) {

                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(230.dp)
                            .padding(
                                horizontal = 20.dp
                            )
                            .clip(
                                RoundedCornerShape(24.dp)
                            )
                            .background(
                                Color.White
                            ),

                        contentAlignment =
                            Alignment.Center
                    ) {

                        CircularProgressIndicator(
                            color =
                                NgaruiyasGreen
                        )
                    }

                } else {

                    FeaturedPropertyCard(
                        property =
                            featuredProperty,

                        isSaved =
                            isFeaturedSaved,

                        isSaving =
                            isSavingFeatured,

                        onOpen = {

                            navController.navigate(
                                Routes.PropertyDetails
                                    .createRoute(
                                        featuredProperty.id
                                    )
                            )
                        },

                        onSave = {

                            if (
                                featuredProperty.id
                                    .isBlank()
                            ) {
                                saveMessage =
                                    "Property ID is missing."

                                return@FeaturedPropertyCard
                            }

                            if (
                                isSavingFeatured
                            ) {
                                return@FeaturedPropertyCard
                            }

                            isSavingFeatured = true
                            saveMessage = ""

                            if (
                                isFeaturedSaved
                            ) {

                                savedViewModel
                                    .removeProperty(
                                        featuredProperty.id
                                    ) { result ->

                                        isSavingFeatured =
                                            false

                                        result
                                            .onSuccess {

                                                isFeaturedSaved =
                                                    false

                                                saveMessage =
                                                    "Removed from saved properties."
                                            }
                                            .onFailure {
                                                saveMessage =
                                                    it.localizedMessage
                                                        ?: "Unable to remove property."
                                            }
                                    }

                            } else {

                                savedViewModel
                                    .saveProperty(
                                        featuredProperty.id
                                    ) { result ->

                                        isSavingFeatured =
                                            false

                                        result
                                            .onSuccess {

                                                isFeaturedSaved =
                                                    true

                                                saveMessage =
                                                    "Saved successfully."
                                            }
                                            .onFailure {

                                                saveMessage =
                                                    it.localizedMessage
                                                        ?: "Unable to save property."
                                            }
                                    }
                            }
                        }
                    )
                }
            }

            // =================================================
            // SAVE MESSAGE
            // =================================================

            if (
                saveMessage.isNotEmpty()
            ) {

                item {

                    Text(
                        text =
                            saveMessage,

                        modifier =
                            Modifier.padding(
                                horizontal = 20.dp
                            ),

                        color =
                            if (
                                saveMessage ==
                                "Saved successfully."
                            ) {
                                NgaruiyasGreen
                            } else {
                                Color(0xFFD32F2F)
                            },

                        fontSize = 11.sp
                    )
                }
            }

            // =================================================
            // PROPERTY SNAPSHOT
            // =================================================

            item {

                Column {

                    SectionHeader(
                        title =
                            "Property snapshot"
                    )

                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(
                                horizontal = 20.dp
                            ),

                        horizontalArrangement =
                            Arrangement.spacedBy(10.dp)
                    ) {

                        SnapshotCard(
                            modifier =
                                Modifier.weight(1f),

                            value =
                                if (
                                    properties.isEmpty()
                                ) {
                                    "1"
                                } else {
                                    properties.size.toString()
                                },

                            label =
                                "Properties"
                        )

                        SnapshotCard(
                            modifier =
                                Modifier.weight(1f),

                            value =
                                properties
                                    .count {
                                        it.type.equals(
                                            "Land",
                                            ignoreCase = true
                                        )
                                    }
                                    .toString(),

                            label =
                                "Land listings"
                        )

                        SnapshotCard(
                            modifier =
                                Modifier.weight(1f),

                            value =
                                "25+",

                            label =
                                "Professionals"
                        )
                    }
                }
            }

            // =================================================
            // EXPLORE
            // =================================================

            item {

                Column {

                    SectionHeader(
                        title =
                            "Explore"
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
                            Arrangement.spacedBy(10.dp)
                    ) {

                        CategoryCard(
                            title =
                                "Homes",

                            subtitle =
                                "Find your perfect home",

                            icon =
                                Icons.Outlined.Home,

                            imageRes =
                                R.drawable.home_hero,

                            onClick = {
                                navController.navigate(
                                    Routes.Explore.route
                                )
                            }
                        )

                        CategoryCard(
                            title =
                                "Land",

                            subtitle =
                                "Land for today & tomorrow",

                            icon =
                                Icons.Outlined.Landscape,

                            imageRes =
                                R.drawable.land3,

                            onClick = {
                                navController.navigate(
                                    Routes.LandExplorer.route
                                )
                            }
                        )

                        CategoryCard(
                            title =
                                "Commercial",

                            subtitle =
                                "Spaces for growing businesses",

                            icon =
                                Icons.Outlined.Business,

                            imageRes =
                                R.drawable.home_hero3,

                            onClick = {
                                navController.navigate(
                                    Routes.Explore.route
                                )
                            }
                        )

                        CategoryCard(
                            title =
                                "Investment",

                            subtitle =
                                "Build wealth with real assets",

                            icon =
                                Icons.AutoMirrored.Outlined.TrendingUp,

                            imageRes =
                                R.drawable.home_hero4,

                            onClick = {
                                navController.navigate(
                                    Routes.InvestmentCenter.route
                                )
                            }
                        )
                    }
                }
            }

            // =================================================
            // POPULAR LOCATIONS
            // =================================================

            item {

                Column {

                    SectionHeader(
                        title =
                            "Popular locations"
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
                            Arrangement.spacedBy(10.dp)
                    ) {

                        LocationCard(
                            title = "Karen",
                            subtitle = "Nairobi",
                            icon =
                                Icons.Outlined.LocationOn
                        )

                        LocationCard(
                            title = "Westlands",
                            subtitle = "Nairobi",
                            icon =
                                Icons.Outlined.LocationOn
                        )

                        LocationCard(
                            title = "Kiambu",
                            subtitle = "Central Kenya",
                            icon =
                                Icons.Outlined.LocationOn
                        )

                        LocationCard(
                            title = "Ruiru",
                            subtitle = "Kiambu",
                            icon =
                                Icons.Outlined.LocationOn
                        )
                    }
                }
            }

            // =================================================
            // TRUST / FEATURE CARDS
            // =================================================

            item {

                Column(
                    modifier =
                        Modifier.padding(
                            horizontal = 20.dp
                        ),

                    verticalArrangement =
                        Arrangement.spacedBy(12.dp)
                ) {

                    Row(
                        modifier =
                            Modifier.fillMaxWidth(),

                        horizontalArrangement =
                            Arrangement.spacedBy(12.dp)
                    ) {

                        TrustCard(
                            modifier =
                                Modifier.weight(1f),

                            title =
                                "Property Passport",

                            description =
                                "Verified. Trusted. Secure.",

                            icon =
                                Icons.Outlined.Verified,

                            onClick = {
                                navController.navigate(
                                    Routes.Passport.route
                                )
                            }
                        )

                        TrustCard(
                            modifier =
                                Modifier.weight(1f),

                            title =
                                "Diaspora Center",

                            description =
                                "Your property journey, wherever you are",

                            icon =
                                Icons.Outlined.Apps,

                            dark = false,

                            onClick = {
                                navController.navigate(
                                    Routes.DiasporaCenter.route
                                )
                            }
                        )
                    }

                    Row(
                        modifier =
                            Modifier.fillMaxWidth(),

                        horizontalArrangement =
                            Arrangement.spacedBy(12.dp)
                    ) {

                        TrustCard(
                            modifier =
                                Modifier.weight(1f),

                            title =
                                "Professional Network",

                            description =
                                "Connect with professionals",

                            icon =
                                Icons.Outlined.Business,

                            onClick = {
                                navController.navigate(
                                    Routes.ProfessionalNetwork.route
                                )
                            }
                        )

                        TrustCard(
                            modifier =
                                Modifier.weight(1f),

                            title =
                                "Investment Center",

                            description =
                                "Discover opportunities",

                            icon =
                                Icons.AutoMirrored.Outlined.TrendingUp,

                            dark = false,

                            onClick = {
                                navController.navigate(
                                    Routes.InvestmentCenter.route
                                )
                            }
                        )
                    }

                    Row(
                        modifier =
                            Modifier.fillMaxWidth(),

                        horizontalArrangement =
                            Arrangement.spacedBy(12.dp)
                    ) {

                        TrustCard(
                            modifier =
                                Modifier.weight(1f),

                            title =
                                "Services Ecosystem",

                            description =
                                "Property ecosystem",

                            icon =
                                Icons.Outlined.Apps,

                            onClick = {
                                navController.navigate(
                                    Routes.ServicesEcosystem.route
                                )
                            }
                        )

                        TrustCard(
                            modifier =
                                Modifier.weight(1f),

                            title =
                                "Words That Move Us",

                            description =
                                "Inspiration journey",

                            icon =
                                Icons.AutoMirrored.Outlined.TrendingUp,

                            dark = false,

                            onClick = {
                                navController.navigate(
                                    Routes.WordsThatMoveUs.route
                                )
                            }
                        )
                    }

                    // MY VISION

                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(
                                RoundedCornerShape(16.dp)
                            )
                            .background(
                                NgaruiyasGreen
                            )
                            .clickable {
                                navController.navigate(
                                    Routes.MyVision.route
                                )
                            }
                            .padding(
                                vertical = 16.dp
                            ),

                        contentAlignment =
                            Alignment.Center
                    ) {

                        Text(
                            text =
                                "DISCOVER MY VISION",

                            color =
                                NgaruiyasGold,

                            fontSize = 10.sp,

                            fontWeight =
                                FontWeight.Bold,

                            letterSpacing = 1.sp
                        )
                    }
                }
            }

            // =================================================
            // AI PROPERTY ASSISTANT
            // =================================================

            item {

                Column(
                    modifier =
                        Modifier.padding(
                            horizontal = 20.dp
                        )
                ) {

                    Text(
                        text =
                            "Your property companion",

                        color =
                            NgaruiyasTextSecondary,

                        fontSize = 11.sp,

                        fontWeight =
                            FontWeight.Medium
                    )

                    Spacer(
                        modifier =
                            Modifier.height(6.dp)
                    )

                    AiAssistantCard(
                        onClick = {
                            navController.navigate(
                                Routes.AIAssistant.route
                            )
                        }
                    )
                }
            }

            // =================================================
            // RECENT OPPORTUNITIES
            // =================================================

            item {

                Column {

                    SectionHeader(
                        title =
                            "Recent Opportunities"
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
                            Arrangement.spacedBy(12.dp)
                    ) {

                        recentProperties.forEach { property ->

                            OpportunityCard(
                                property =
                                    property,

                                onClick = {

                                    navController.navigate(
                                        Routes.PropertyDetails
                                            .createRoute(
                                                property.id
                                            )
                                    )
                                }
                            )
                        }
                    }
                }
            }

            // =================================================
            // FINAL TRUST CTA
            // =================================================

            item {

                Column(
                    modifier = Modifier
                        .padding(
                            horizontal = 20.dp
                        )
                        .fillMaxWidth()
                        .clip(
                            RoundedCornerShape(24.dp)
                        )
                        .background(
                            NgaruiyasGreen
                        )
                        .padding(22.dp)
                ) {

                    Row(
                        verticalAlignment =
                            Alignment.CenterVertically
                    ) {

                        Box(
                            modifier = Modifier
                                .size(48.dp)
                                .clip(
                                    CircleShape
                                )
                                .background(
                                    Color.White.copy(
                                        alpha = 0.12f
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
                                    NgaruiyasGold,

                                modifier =
                                    Modifier.size(25.dp)
                            )
                        }

                        Spacer(
                            modifier =
                                Modifier.width(12.dp)
                        )

                        Column {

                            Text(
                                text =
                                    "PROPERTY WITH PURPOSE",

                                color =
                                    NgaruiyasGold,

                                fontSize = 10.sp,

                                fontWeight =
                                    FontWeight.Bold,

                                letterSpacing = 1.sp
                            )

                            Text(
                                text =
                                    "Your journey starts here.",

                                color =
                                    Color.White,

                                fontSize = 19.sp,

                                fontWeight =
                                    FontWeight.Bold
                            )
                        }
                    }

                    Spacer(
                        modifier =
                            Modifier.height(14.dp)
                    )

                    Text(
                        text =
                            "Discover property opportunities, connect with trusted professionals and build your future with confidence.",

                        color =
                            Color.White.copy(
                                alpha = 0.85f
                            ),

                        fontSize = 11.sp,

                        lineHeight = 18.sp
                    )

                    Spacer(
                        modifier =
                            Modifier.height(15.dp)
                    )

                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(
                                RoundedCornerShape(14.dp)
                            )
                            .background(
                                NgaruiyasGold
                            )
                            .clickable {
                                navController.navigate(
                                    Routes.Explore.route
                                )
                            }
                            .padding(
                                vertical = 14.dp
                            ),

                        contentAlignment =
                            Alignment.Center
                    ) {

                        Text(
                            text =
                                "START EXPLORING",

                            color =
                                NgaruiyasGreen,

                            fontSize = 11.sp,

                            fontWeight =
                                FontWeight.Bold,

                            letterSpacing = 1.sp
                        )
                    }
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
// FEATURED PROPERTY CARD
// =====================================================

@Composable
private fun FeaturedPropertyCard(
    property: Property,
    isSaved: Boolean,
    isSaving: Boolean,
    onOpen: () -> Unit,
    onSave: () -> Unit
) {

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 20.dp)
            .clip(
                RoundedCornerShape(24.dp)
            )
            .background(Color.White)
    ) {

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(230.dp)
                .clickable {
                    onOpen()
                }
        ) {

            Image(
                painter =
                    painterResource(
                        id =
                            R.drawable.home_hero2
                    ),

                contentDescription =
                    property.title,

                modifier =
                    Modifier.fillMaxSize(),

                contentScale =
                    ContentScale.Crop
            )

            Box(
                modifier = Modifier
                    .align(
                        Alignment.TopEnd
                    )
                    .padding(14.dp)
                    .size(48.dp)
                    .clip(CircleShape)
                    .background(
                        Color.White
                    ),

                contentAlignment =
                    Alignment.Center
            ) {

                IconButton(
                    onClick = onSave,
                    enabled = !isSaving
                ) {

                    if (isSaving) {

                        CircularProgressIndicator(
                            modifier =
                                Modifier.size(20.dp),

                            color =
                                NgaruiyasGreen,

                            strokeWidth = 2.dp
                        )

                    } else {

                        Icon(
                            imageVector =
                                if (isSaved) {
                                    Icons.Outlined.Favorite
                                } else {
                                    Icons.Outlined.FavoriteBorder
                                },

                            contentDescription =
                                if (isSaved) {
                                    "Remove from saved"
                                } else {
                                    "Save property"
                                },

                            tint =
                                NgaruiyasGreen,

                            modifier =
                                Modifier.size(23.dp)
                        )
                    }
                }
            }

            if (
                property.verified
            ) {

                Text(
                    text =
                        "VERIFIED",

                    modifier = Modifier
                        .align(
                            Alignment.BottomStart
                        )
                        .padding(14.dp)
                        .clip(
                            RoundedCornerShape(50.dp)
                        )
                        .background(
                            NgaruiyasGreen
                        )
                        .padding(
                            horizontal = 10.dp,
                            vertical = 6.dp
                        ),

                    color =
                        Color.White,

                    fontSize = 8.sp,

                    fontWeight =
                        FontWeight.Bold
                )
            }
        }

        Column(
            modifier =
                Modifier
                    .fillMaxWidth()
                    .clickable {
                        onOpen()
                    }
                    .padding(16.dp)
        ) {

            Text(
                text =
                    property.title.ifBlank {
                        "Modern 4-Bedroom Villa"
                    },

                color =
                    NgaruiyasText,

                fontSize = 19.sp,

                fontWeight =
                    FontWeight.Bold
            )

            Spacer(
                modifier =
                    Modifier.height(5.dp)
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
                        NgaruiyasGreen,

                    modifier =
                        Modifier.size(15.dp)
                )

                Spacer(
                    modifier =
                        Modifier.width(4.dp)
                )

                Text(
                    text =
                        property.location.ifBlank {
                            "Karen, Nairobi • 0.5 Acres"
                        },

                    color =
                        NgaruiyasTextSecondary,

                    fontSize = 11.sp
                )
            }

            Spacer(
                modifier =
                    Modifier.height(8.dp)
            )

            Text(
                text =
                    property.price.ifBlank {
                        "KES 48M"
                    },

                color =
                    NgaruiyasGreen,

                fontSize = 18.sp,

                fontWeight =
                    FontWeight.Bold
            )
        }
    }
}


// =====================================================
// QUICK ACTION CARD
// =====================================================

@Composable
private fun QuickActionCard(
    icon: ImageVector,
    title: String,
    subtitle: String,
    onClick: () -> Unit
) {

    Column(
        modifier = Modifier
            .width(120.dp)
            .clip(
                RoundedCornerShape(18.dp)
            )
            .background(
                Color.White
            )
            .clickable {
                onClick()
            }
            .padding(14.dp)
    ) {

        Box(
            modifier = Modifier
                .size(38.dp)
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
                    title,

                tint =
                    NgaruiyasGreen,

                modifier =
                    Modifier.size(20.dp)
            )
        }

        Spacer(
            modifier =
                Modifier.height(10.dp)
        )

        Text(
            text =
                title,

            color =
                NgaruiyasText,

            fontSize = 12.sp,

            fontWeight =
                FontWeight.Bold
        )

        Spacer(
            modifier =
                Modifier.height(2.dp)
        )

        Text(
            text =
                subtitle,

            color =
                NgaruiyasTextSecondary,

            fontSize = 9.sp
        )
    }
}


// =====================================================
// SNAPSHOT CARD
// =====================================================

@Composable
private fun SnapshotCard(
    modifier: Modifier,
    value: String,
    label: String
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
                vertical = 15.dp,
                horizontal = 8.dp
            ),

        horizontalAlignment =
            Alignment.CenterHorizontally
    ) {

        Text(
            text =
                value,

            color =
                NgaruiyasGreen,

            fontSize = 19.sp,

            fontWeight =
                FontWeight.Bold
        )

        Spacer(
            modifier =
                Modifier.height(3.dp)
        )

        Text(
            text =
                label,

            color =
                NgaruiyasTextSecondary,

            fontSize = 9.sp
        )
    }
}


// =====================================================
// LOCATION CARD
// =====================================================

@Composable
private fun LocationCard(
    title: String,
    subtitle: String,
    icon: ImageVector
) {

    Row(
        modifier = Modifier
            .width(150.dp)
            .clip(
                RoundedCornerShape(17.dp)
            )
            .background(
                Color.White
            )
            .padding(13.dp),

        verticalAlignment =
            Alignment.CenterVertically
    ) {

        Box(
            modifier = Modifier
                .size(36.dp)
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
                    title,

                tint =
                    NgaruiyasGreen,

                modifier =
                    Modifier.size(19.dp)
            )
        }

        Spacer(
            modifier =
                Modifier.width(8.dp)
        )

        Column {

            Text(
                text =
                    title,

                color =
                    NgaruiyasText,

                fontSize = 11.sp,

                fontWeight =
                    FontWeight.Bold
            )

            Text(
                text =
                    subtitle,

                color =
                    NgaruiyasTextSecondary,

                fontSize = 8.sp
            )
        }
    }
}


// =====================================================
// OPPORTUNITY CARD
// =====================================================

@Composable
private fun OpportunityCard(
    property: Property,
    onClick: () -> Unit
) {

    Column(
        modifier = Modifier
            .width(190.dp)
            .clip(
                RoundedCornerShape(18.dp)
            )
            .background(
                Color.White
            )
            .clickable {
                onClick()
            }
    ) {

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(125.dp)
        ) {

            val imageRes =
                when {

                    property.type.equals(
                        "Land",
                        ignoreCase = true
                    ) -> R.drawable.land1

                    property.type.equals(
                        "Commercial",
                        ignoreCase = true
                    ) -> R.drawable.land2

                    else ->
                        R.drawable.home_hero6
                }

            Image(
                painter =
                    painterResource(
                        id = imageRes
                    ),

                contentDescription =
                    property.title,

                modifier =
                    Modifier.fillMaxSize(),

                contentScale =
                    ContentScale.Crop
            )

            Text(
                text =
                    if (property.verified) {
                        "VERIFIED"
                    } else {
                        "NEW"
                    },

                modifier = Modifier
                    .padding(10.dp)
                    .clip(
                        RoundedCornerShape(50.dp)
                    )
                    .background(
                        NgaruiyasGold
                    )
                    .padding(
                        horizontal = 9.dp,
                        vertical = 5.dp
                    ),

                color =
                    NgaruiyasGreen,

                fontSize = 8.sp,

                fontWeight =
                    FontWeight.Bold
            )
        }

        Spacer(
            modifier =
                Modifier.height(7.dp)
        )

        Text(
            text =
                property.title.ifBlank {
                    "Property Opportunity"
                },

            modifier =
                Modifier.padding(
                    horizontal = 12.dp
                ),

            color =
                NgaruiyasText,

            fontSize = 14.sp,

            fontWeight =
                FontWeight.Bold
        )

        Row(
            modifier =
                Modifier.padding(
                    horizontal = 12.dp,
                    vertical = 4.dp
                ),

            verticalAlignment =
                Alignment.CenterVertically
        ) {

            Icon(
                imageVector =
                    Icons.Outlined.LocationOn,

                contentDescription =
                    null,

                tint =
                    NgaruiyasGreen,

                modifier =
                    Modifier.size(13.dp)
            )

            Spacer(
                modifier =
                    Modifier.width(3.dp)
            )

            Text(
                text =
                    property.location.ifBlank {
                        "Kenya"
                    },

                color =
                    NgaruiyasTextSecondary,

                fontSize = 10.sp
            )
        }

        Spacer(
            modifier =
                Modifier.height(8.dp)
        )
    }
}


// =====================================================
// HOME BOTTOM BAR
// =====================================================

@Composable
private fun HomeBottomBar(
    navController: NavController
) {

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(
                Color.White
            )
            .padding(
                horizontal = 16.dp,
                vertical = 10.dp
            ),

        horizontalArrangement =
            Arrangement.SpaceAround,

        verticalAlignment =
            Alignment.CenterVertically
    ) {

        BottomItem(
            icon =
                Icons.Outlined.Home,

            label =
                "Home",

            selected =
                true
        )

        BottomItem(
            icon =
                Icons.Outlined.Search,

            label =
                "Explore",

            onClick = {

                navController.navigate(
                    Routes.Explore.route
                )
            }
        )

        BottomItem(
            icon =
                Icons.Outlined.FavoriteBorder,

            label =
                "Saved",

            onClick = {

                navController.navigate(
                    Routes.Saved.route
                )
            }
        )

        BottomItem(
            icon =
                Icons.Outlined.Apps,

            label =
                "Services",

            onClick = {

                navController.navigate(
                    Routes.ServicesEcosystem.route
                )
            }
        )

        BottomItem(
            icon =
                Icons.Outlined.Tune,

            label =
                "More",

            onClick = {

                navController.navigate(
                    Routes.MyVision.route
                )
            }
        )
    }
}


// =====================================================
// BOTTOM ITEM
// =====================================================

@Composable
private fun BottomItem(
    icon: ImageVector,
    label: String,
    selected: Boolean = false,
    onClick: () -> Unit = {}
) {

    Column(
        modifier = Modifier
            .clip(
                RoundedCornerShape(8.dp)
            )
            .clickable {
                onClick()
            }
            .padding(4.dp),

        horizontalAlignment =
            Alignment.CenterHorizontally
    ) {

        Icon(
            imageVector =
                icon,

            contentDescription =
                label,

            tint =
                if (selected) {
                    NgaruiyasGreen
                } else {
                    NgaruiyasTextSecondary
                },

            modifier =
                Modifier.size(22.dp)
        )

        Spacer(
            modifier =
                Modifier.height(3.dp)
        )

        Text(
            text =
                label,

            color =
                if (selected) {
                    NgaruiyasGreen
                } else {
                    NgaruiyasTextSecondary
                },

            fontSize = 9.sp,

            fontWeight =
                if (selected) {
                    FontWeight.Bold
                } else {
                    FontWeight.Normal
                }
        )
    }
}