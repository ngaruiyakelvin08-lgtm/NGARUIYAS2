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
import androidx.compose.material.icons.outlined.Favorite
import androidx.compose.material.icons.outlined.FavoriteBorder
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.LocationOn
import androidx.compose.material.icons.outlined.Verified
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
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
import com.kelvin.ngaruiyas.R
import model.Property
import com.data.PropertyRepository
import com.data.SavedPropertyViewModel
import com.kelvin.ngaruiyas.ui.theme.NgaruiyasGold
import com.kelvin.ngaruiyas.ui.theme.NgaruiyasGreen
import com.kelvin.ngaruiyas.ui.theme.NgaruiyasIvory
import com.kelvin.ngaruiyas.ui.theme.NgaruiyasText
import com.kelvin.ngaruiyas.ui.theme.NgaruiyasTextSecondary
import com.navigation.Routes

@Composable
fun PropertyDetailsScreen(
    navController: NavController,
    propertyId: String
) {

    // =====================================================
    // REPOSITORY / VIEWMODEL
    // =====================================================

    val propertyRepository = remember {
        PropertyRepository()
    }

    val savedViewModel = remember {
        SavedPropertyViewModel()
    }

    // =====================================================
    // STATE
    // =====================================================

    var property by remember {
        mutableStateOf<Property?>(null)
    }

    var isLoading by remember {
        mutableStateOf(true)
    }

    var isSaved by remember {
        mutableStateOf(false)
    }

    var isSaving by remember {
        mutableStateOf(false)
    }

    var errorMessage by remember {
        mutableStateOf("")
    }

    var saveMessage by remember {
        mutableStateOf("")
    }

    // =====================================================
    // LOAD PROPERTY
    // =====================================================

    LaunchedEffect(propertyId) {

        if (propertyId.isBlank()) {

            property = null
            isLoading = false

            errorMessage =
                "This property could not be identified."

            return@LaunchedEffect
        }

        isLoading = true
        errorMessage = ""

        propertyRepository
            .getProperty(propertyId)

            .onSuccess { loadedProperty ->

                if (loadedProperty != null) {

                    property = loadedProperty

                } else if (propertyId == "property_001") {

                    // Fallback property for the presentation build.
                    property = Property(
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

                } else {

                    property = null

                    errorMessage =
                        "Property not found."
                }

                isLoading = false
            }

            .onFailure { exception ->

                if (propertyId == "property_001") {

                    property = Property(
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

                    isLoading = false

                } else {

                    property = null
                    isLoading = false

                    errorMessage =
                        exception.localizedMessage
                            ?: "Unable to load this property."
                }
            }
    }

    // =====================================================
    // CHECK SAVED STATE
    // =====================================================

    LaunchedEffect(propertyId) {

        if (propertyId.isNotBlank()) {

            savedViewModel.checkIfSaved(
                propertyId = propertyId
            ) { saved ->

                isSaved = saved
            }
        }
    }

    // =====================================================
    // SCREEN
    // =====================================================

    Scaffold(
        containerColor = NgaruiyasIvory
    ) { innerPadding ->

        when {

            // =================================================
            // LOADING
            // =================================================

            isLoading -> {

                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(innerPadding),

                    contentAlignment =
                        Alignment.Center
                ) {

                    CircularProgressIndicator(
                        color = NgaruiyasGreen
                    )
                }
            }

            // =================================================
            // ERROR
            // =================================================

            property == null -> {

                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(innerPadding)
                        .padding(24.dp),

                    horizontalAlignment =
                        Alignment.CenterHorizontally,

                    verticalArrangement =
                        Arrangement.Center
                ) {

                    Icon(
                        imageVector =
                            Icons.Outlined.Home,

                        contentDescription =
                            null,

                        tint =
                            NgaruiyasGreen,

                        modifier =
                            Modifier.size(46.dp)
                    )

                    Spacer(
                        modifier =
                            Modifier.height(14.dp)
                    )

                    Text(
                        text =
                            errorMessage.ifBlank {
                                "Property not found."
                            },

                        color =
                            NgaruiyasText,

                        fontSize = 17.sp,

                        fontWeight =
                            FontWeight.Bold
                    )

                    Spacer(
                        modifier =
                            Modifier.height(18.dp)
                    )

                    Box(
                        modifier = Modifier
                            .clip(
                                RoundedCornerShape(15.dp)
                            )
                            .background(
                                NgaruiyasGreen
                            )
                            .clickable {
                                navController.popBackStack()
                            }
                            .padding(
                                horizontal = 25.dp,
                                vertical = 13.dp
                            ),

                        contentAlignment =
                            Alignment.Center
                    ) {

                        Text(
                            text =
                                "GO BACK",

                            color =
                                Color.White,

                            fontSize = 11.sp,

                            fontWeight =
                                FontWeight.Bold
                        )
                    }
                }
            }

            // =================================================
            // PROPERTY
            // =================================================

            else -> {

                val currentProperty =
                    property!!

                LazyColumn(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(
                            NgaruiyasIvory
                        )
                        .padding(innerPadding),

                    verticalArrangement =
                        Arrangement.spacedBy(4.dp)
                ) {

                    // =================================================
                    // PROPERTY IMAGE + ACTIONS
                    // =================================================

                    item {

                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(330.dp)
                        ) {

                            Image(
                                painter =
                                    painterResource(
                                        id =
                                            R.drawable.home_hero
                                    ),

                                contentDescription =
                                    currentProperty.title,

                                modifier =
                                    Modifier.fillMaxSize(),

                                contentScale =
                                    ContentScale.Crop
                            )

                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(
                                        horizontal = 16.dp,
                                        vertical = 14.dp
                                    ),

                                horizontalArrangement =
                                    Arrangement.SpaceBetween
                            ) {

                                // -----------------------------------------
                                // BACK
                                // -----------------------------------------

                                IconButton(
                                    onClick = {
                                        navController.popBackStack()
                                    },

                                    modifier = Modifier
                                        .size(46.dp)
                                        .clip(
                                            CircleShape
                                        )
                                        .background(
                                            Color.White
                                        )
                                ) {

                                    Icon(
                                        imageVector =
                                            Icons.AutoMirrored.Outlined.ArrowBack,

                                        contentDescription =
                                            "Back",

                                        tint =
                                            NgaruiyasGreen
                                    )
                                }

                                // -----------------------------------------
                                // SAVE / HEART
                                // -----------------------------------------

                                IconButton(
                                    onClick = {

                                        if (isSaving) {
                                            return@IconButton
                                        }

                                        if (propertyId.isBlank()) {

                                            saveMessage =
                                                "Property ID is missing."

                                            return@IconButton
                                        }

                                        isSaving = true
                                        saveMessage = ""

                                        if (isSaved) {

                                            savedViewModel
                                                .removeProperty(
                                                    propertyId
                                                ) { result ->

                                                    isSaving = false

                                                    result
                                                        .onSuccess {

                                                            isSaved =
                                                                false

                                                            saveMessage =
                                                                "Removed from saved properties."
                                                        }

                                                        .onFailure { exception ->

                                                            saveMessage =
                                                                exception.localizedMessage
                                                                    ?: "Unable to remove property."
                                                        }
                                                }

                                        } else {

                                            savedViewModel
                                                .saveProperty(
                                                    propertyId
                                                ) { result ->

                                                    isSaving = false

                                                    result
                                                        .onSuccess {

                                                            isSaved =
                                                                true

                                                            saveMessage =
                                                                "Saved successfully."
                                                        }

                                                        .onFailure { exception ->

                                                            saveMessage =
                                                                exception.localizedMessage
                                                                    ?: "Unable to save property."
                                                        }
                                                }
                                        }
                                    },

                                    enabled =
                                        !isSaving,

                                    modifier = Modifier
                                        .size(46.dp)
                                        .clip(
                                            CircleShape
                                        )
                                        .background(
                                            Color.White
                                        )
                                ) {

                                    if (isSaving) {

                                        CircularProgressIndicator(
                                            modifier =
                                                Modifier.size(20.dp),

                                            color =
                                                NgaruiyasGreen,

                                            strokeWidth =
                                                2.dp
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

                            // -----------------------------------------
                            // VERIFIED BADGE
                            // -----------------------------------------

                            if (
                                currentProperty.verified
                            ) {

                                Row(
                                    modifier = Modifier
                                        .align(
                                            Alignment.BottomStart
                                        )
                                        .padding(18.dp)
                                        .clip(
                                            RoundedCornerShape(
                                                50.dp
                                            )
                                        )
                                        .background(
                                            NgaruiyasGreen
                                        )
                                        .padding(
                                            horizontal = 12.dp,
                                            vertical = 7.dp
                                        ),

                                    verticalAlignment =
                                        Alignment.CenterVertically
                                ) {

                                    Icon(
                                        imageVector =
                                            Icons.Outlined.Verified,

                                        contentDescription =
                                            null,

                                        tint =
                                            NgaruiyasGold,

                                        modifier =
                                            Modifier.size(16.dp)
                                    )

                                    Spacer(
                                        modifier =
                                            Modifier.width(5.dp)
                                    )

                                    Text(
                                        text =
                                            "VERIFIED PROPERTY",

                                        color =
                                            Color.White,

                                        fontSize = 9.sp,

                                        fontWeight =
                                            FontWeight.Bold
                                    )
                                }
                            }
                        }
                    }

                    // =================================================
                    // SAVE MESSAGE
                    // =================================================

                    if (saveMessage.isNotEmpty()) {

                        item {

                            Text(
                                text =
                                    saveMessage,

                                modifier =
                                    Modifier.padding(
                                        start = 20.dp,
                                        end = 20.dp,
                                        top = 10.dp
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
                    // TITLE / LOCATION / PRICE
                    // =================================================

                    item {

                        Column(
                            modifier =
                                Modifier.padding(
                                    horizontal = 20.dp,
                                    vertical = 20.dp
                                )
                        ) {

                            Text(
                                text =
                                    currentProperty.title.ifBlank {
                                        "Modern 4-Bedroom Villa"
                                    },

                                color =
                                    NgaruiyasText,

                                fontSize = 26.sp,

                                fontWeight =
                                    FontWeight.Bold
                            )

                            Spacer(
                                modifier =
                                    Modifier.height(7.dp)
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
                                        Modifier.size(18.dp)
                                )

                                Spacer(
                                    modifier =
                                        Modifier.width(4.dp)
                                )

                                Text(
                                    text =
                                        currentProperty.location
                                            .ifBlank {
                                                "Karen, Nairobi • 0.5 Acres"
                                            },

                                    color =
                                        NgaruiyasTextSecondary,

                                    fontSize = 12.sp
                                )
                            }

                            Spacer(
                                modifier =
                                    Modifier.height(14.dp)
                            )

                            Text(
                                text =
                                    currentProperty.price.ifBlank {
                                        "KES 48M"
                                    },

                                color =
                                    NgaruiyasGreen,

                                fontSize = 24.sp,

                                fontWeight =
                                    FontWeight.Bold
                            )
                        }
                    }

                    // =================================================
                    // PROPERTY FEATURES
                    // =================================================

                    item {

                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(
                                    horizontal = 20.dp
                                ),

                            horizontalArrangement =
                                Arrangement.spacedBy(9.dp)
                        ) {

                            PropertyFeature(
                                modifier =
                                    Modifier.weight(1f),

                                icon =
                                    Icons.Outlined.Home,

                                value =
                                    currentProperty.type.ifBlank {
                                        "House"
                                    },

                                label =
                                    "Type"
                            )

                            PropertyFeature(
                                modifier =
                                    Modifier.weight(1f),

                                icon =
                                    Icons.Outlined.Verified,

                                value =
                                    if (
                                        currentProperty.verified
                                    ) {
                                        "Yes"
                                    } else {
                                        "Pending"
                                    },

                                label =
                                    "Verified"
                            )

                            PropertyFeature(
                                modifier =
                                    Modifier.weight(1f),

                                icon =
                                    Icons.Outlined.CheckCircle,

                                value =
                                    "Available",

                                label =
                                    "Status"
                            )

                            PropertyFeature(
                                modifier =
                                    Modifier.weight(1f),

                                icon =
                                    Icons.Outlined.LocationOn,

                                value =
                                    currentProperty.location
                                        .substringBefore(",")
                                        .ifBlank {
                                            "Kenya"
                                        },

                                label =
                                    "Area"
                            )
                        }
                    }

                    // =================================================
                    // PROPERTY PASSPORT
                    // =================================================

                    item {

                        Column(
                            modifier = Modifier
                                .padding(
                                    horizontal = 20.dp,
                                    vertical = 20.dp
                                )
                                .clip(
                                    RoundedCornerShape(
                                        22.dp
                                    )
                                )
                                .background(
                                    Color.White
                                )
                                .padding(18.dp)
                        ) {

                            Row(
                                verticalAlignment =
                                    Alignment.CenterVertically
                            ) {

                                Box(
                                    modifier = Modifier
                                        .size(44.dp)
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
                                            Icons.Outlined.Verified,

                                        contentDescription =
                                            null,

                                        tint =
                                            NgaruiyasGreen,

                                        modifier =
                                            Modifier.size(24.dp)
                                    )
                                }

                                Spacer(
                                    modifier =
                                        Modifier.width(12.dp)
                                )

                                Column {

                                    Row(
                                        verticalAlignment =
                                            Alignment.CenterVertically
                                    ) {

                                        Text(
                                            text =
                                                "Property Passport",

                                            color =
                                                NgaruiyasText,

                                            fontSize = 18.sp,

                                            fontWeight =
                                                FontWeight.Bold
                                        )

                                        if (
                                            currentProperty.verified
                                        ) {

                                            Spacer(
                                                modifier =
                                                    Modifier.width(6.dp)
                                            )

                                            Text(
                                                text =
                                                    "VERIFIED",

                                                color =
                                                    NgaruiyasGreen,

                                                fontSize = 9.sp,

                                                fontWeight =
                                                    FontWeight.ExtraBold,

                                                letterSpacing =
                                                    0.5.sp
                                            )
                                        }
                                    }

                                    Text(
                                        text =
                                            "A future-ready trust profile",

                                        color =
                                            NgaruiyasTextSecondary,

                                        fontSize = 11.sp
                                    )
                                }
                            }

                            Spacer(
                                modifier =
                                    Modifier.height(16.dp)
                            )

                            PassportItem(
                                title =
                                    "Ownership information",

                                subtitle =
                                    "Designed for future verification",

                                verified =
                                    currentProperty.verified
                            )

                            PassportItem(
                                title =
                                    "Location information",

                                subtitle =
                                    currentProperty.location
                                        .ifBlank {
                                            "Property location profile"
                                        },

                                verified =
                                    true
                            )

                            PassportItem(
                                title =
                                    "Property information",

                                subtitle =
                                    currentProperty.type
                                        .ifBlank {
                                            "Structured property records"
                                        },

                                verified =
                                    true
                            )

                            Spacer(
                                modifier =
                                    Modifier.height(12.dp)
                            )

                            Box(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clip(
                                        RoundedCornerShape(
                                            15.dp
                                        )
                                    )
                                    .background(
                                        NgaruiyasGreen
                                    )
                                    .clickable {

                                        navController.navigate(
                                            Routes.Passport.route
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
                                        "EXPLORE PROPERTY PASSPORT",

                                    color =
                                        Color.White,

                                    fontSize = 11.sp,

                                    fontWeight =
                                        FontWeight.Bold,

                                    letterSpacing =
                                        0.7.sp
                                )
                            }
                        }
                    }

                    // =================================================
                    // ABOUT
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
                                    "About this opportunity",

                                color =
                                    NgaruiyasText,

                                fontSize = 19.sp,

                                fontWeight =
                                    FontWeight.Bold
                            )

                            Spacer(
                                modifier =
                                    Modifier.height(8.dp)
                            )

                            Text(
                                text =
                                    currentProperty.description
                                        .ifBlank {
                                            "A modern family villa in Karen, Nairobi."
                                        },

                                color =
                                    NgaruiyasTextSecondary,

                                fontSize = 12.sp,

                                lineHeight = 19.sp
                            )
                        }
                    }

                    // =================================================
                    // ACTIONS
                    // =================================================

                    item {

                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(
                                    horizontal = 20.dp,
                                    vertical = 20.dp
                                ),

                            horizontalArrangement =
                                Arrangement.spacedBy(10.dp)
                        ) {

                            Box(
                                modifier = Modifier
                                    .weight(1f)
                                    .clip(
                                        RoundedCornerShape(
                                            16.dp
                                        )
                                    )
                                    .background(
                                        Color.White
                                    )
                                    .clickable {
                                        // Contact/inquiry later.
                                    }
                                    .padding(
                                        vertical = 14.dp
                                    ),

                                contentAlignment =
                                    Alignment.Center
                            ) {

                                Text(
                                    text =
                                        "CONTACT",

                                    color =
                                        NgaruiyasGreen,

                                    fontSize = 11.sp,

                                    fontWeight =
                                        FontWeight.Bold
                                )
                            }

                            Box(
                                modifier = Modifier
                                    .weight(1f)
                                    .clip(
                                        RoundedCornerShape(
                                            16.dp
                                        )
                                    )
                                    .background(
                                        NgaruiyasGreen
                                    )
                                    .clickable {
                                        // Property journey later.
                                    }
                                    .padding(
                                        vertical = 14.dp
                                    ),

                                contentAlignment =
                                    Alignment.Center
                            ) {

                                Text(
                                    text =
                                        "START JOURNEY",

                                    color =
                                        Color.White,

                                    fontSize = 11.sp,

                                    fontWeight =
                                        FontWeight.Bold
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
    }
}


// =====================================================
// PROPERTY FEATURE
// =====================================================

@Composable
private fun PropertyFeature(
    modifier: Modifier,
    icon: ImageVector,
    value: String,
    label: String
) {

    Column(
        modifier = modifier
            .clip(
                RoundedCornerShape(16.dp)
            )
            .background(
                Color.White
            )
            .padding(
                vertical = 12.dp
            ),

        horizontalAlignment =
            Alignment.CenterHorizontally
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

        Spacer(
            modifier =
                Modifier.height(5.dp)
        )

        Text(
            text =
                value,

            color =
                NgaruiyasText,

            fontSize = 12.sp,

            fontWeight =
                FontWeight.Bold
        )

        Text(
            text =
                label,

            color =
                NgaruiyasTextSecondary,

            fontSize = 8.sp
        )
    }
}


// =====================================================
// PASSPORT ITEM
// =====================================================

@Composable
private fun PassportItem(
    title: String,
    subtitle: String,
    verified: Boolean
) {

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(
                vertical = 7.dp
            ),

        verticalAlignment =
            Alignment.CenterVertically
    ) {

        Icon(
            imageVector =
                if (verified) {
                    Icons.Outlined.CheckCircle
                } else {
                    Icons.Outlined.Verified
                },

            contentDescription =
                null,

            tint =
                NgaruiyasGreen,

            modifier =
                Modifier.size(19.dp)
        )

        Spacer(
            modifier =
                Modifier.width(10.dp)
        )

        Column {

            Text(
                text =
                    title,

                color =
                    NgaruiyasText,

                fontSize = 12.sp,

                fontWeight =
                    FontWeight.SemiBold
            )

            Text(
                text =
                    subtitle,

                color =
                    NgaruiyasTextSecondary,

                fontSize = 10.sp
            )
        }
    }
}