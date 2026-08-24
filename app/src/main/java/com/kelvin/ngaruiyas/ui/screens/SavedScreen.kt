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
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.ArrowBack
import androidx.compose.material.icons.outlined.Favorite
import androidx.compose.material.icons.outlined.LocationOn
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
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
import androidx.compose.ui.platform.LocalLifecycleOwner
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.LifecycleEventObserver
import androidx.navigation.NavController
import com.data.PropertyRepository
import com.data.SavedPropertyViewModel
import com.kelvin.ngaruiyas.ui.theme.NgaruiyasGreen
import com.kelvin.ngaruiyas.ui.theme.NgaruiyasIvory
import com.kelvin.ngaruiyas.ui.theme.NgaruiyasText
import com.kelvin.ngaruiyas.ui.theme.NgaruiyasTextSecondary
import com.navigation.Routes
import model.Property

@Composable
fun SavedScreen(
    navController: NavController
) {

    val lifecycleOwner =
        LocalLifecycleOwner.current

    val savedViewModel = remember {
        SavedPropertyViewModel()
    }

    val propertyRepository = remember {
        PropertyRepository()
    }

    val savedPropertyIds by
    savedViewModel.savedPropertyIds.collectAsState()

    val isLoading by
    savedViewModel.isLoading.collectAsState()

    val error by
    savedViewModel.error.collectAsState()

    // =====================================================
    // ACTUAL PROPERTY DATA
    // =====================================================

    var savedProperties by remember {
        mutableStateOf<List<Property>>(emptyList())
    }

    // =====================================================
    // RELOAD EVERY TIME SCREEN BECOMES VISIBLE
    // =====================================================

    DisposableEffect(
        lifecycleOwner
    ) {

        val observer =
            LifecycleEventObserver { _, event ->

                if (
                    event ==
                    Lifecycle.Event.ON_RESUME
                ) {

                    savedViewModel
                        .loadSavedProperties()
                }
            }

        lifecycleOwner.lifecycle.addObserver(
            observer
        )

        savedViewModel
            .loadSavedProperties()

        onDispose {
            lifecycleOwner.lifecycle
                .removeObserver(observer)
        }
    }

    // =====================================================
    // LOAD ACTUAL PROPERTIES FROM THEIR IDS
    // =====================================================

    LaunchedEffect(
        savedPropertyIds
    ) {

        val loaded = mutableListOf<Property>()

        savedPropertyIds.forEach { propertyId ->

            propertyRepository
                .getProperty(
                    propertyId
                )
                .onSuccess { property ->

                    if (property != null) {
                        loaded.add(property)
                    }
                }
        }

        savedProperties = loaded
    }

    Scaffold(
        containerColor =
            NgaruiyasIvory,

        topBar = {

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(
                        NgaruiyasIvory
                    )
                    .padding(
                        horizontal = 10.dp,
                        vertical = 8.dp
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
                            Icons.AutoMirrored.Outlined.ArrowBack,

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
                            "SAVED PROPERTIES",

                        color =
                            NgaruiyasGreen,

                        fontSize = 12.sp,

                        fontWeight =
                            FontWeight.Bold,

                        letterSpacing = 1.2.sp
                    )

                    Text(
                        text =
                            "Your property shortlist",

                        color =
                            NgaruiyasTextSecondary,

                        fontSize = 10.sp
                    )
                }

                Icon(
                    imageVector =
                        Icons.Outlined.Favorite,

                    contentDescription =
                        null,

                    tint =
                        NgaruiyasGreen,

                    modifier =
                        Modifier.size(22.dp)
                )
            }
        }

    ) { innerPadding ->

        when {

            // =================================================
            // LOADING
            // =================================================

            isLoading -> {

                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(
                            innerPadding
                        ),

                    contentAlignment =
                        Alignment.Center
                ) {

                    CircularProgressIndicator(
                        color =
                            NgaruiyasGreen
                    )
                }
            }

            // =================================================
            // ERROR
            // =================================================

            error != null &&
                    savedPropertyIds.isEmpty() -> {

                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(
                            innerPadding
                        ),

                    contentAlignment =
                        Alignment.Center
                ) {

                    Column(
                        horizontalAlignment =
                            Alignment.CenterHorizontally
                    ) {

                        Icon(
                            imageVector =
                                Icons.Outlined.Favorite,

                            contentDescription =
                                null,

                            tint =
                                NgaruiyasGreen,

                            modifier =
                                Modifier.size(48.dp)
                        )

                        Spacer(
                            modifier =
                                Modifier.height(12.dp)
                        )

                        Text(
                            text =
                                "Unable to load saved properties",

                            color =
                                NgaruiyasText,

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
                                error ?: "",

                            color =
                                Color(0xFFD32F2F),

                            fontSize = 11.sp
                        )
                    }
                }
            }

            // =================================================
            // EMPTY
            // =================================================

            savedPropertyIds.isEmpty() -> {

                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(
                            innerPadding
                        ),

                    contentAlignment =
                        Alignment.Center
                ) {

                    Column(
                        horizontalAlignment =
                            Alignment.CenterHorizontally
                    ) {

                        Box(
                            modifier = Modifier
                                .size(72.dp)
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
                                    Icons.Outlined.Favorite,

                                contentDescription =
                                    null,

                                tint =
                                    NgaruiyasGreen,

                                modifier =
                                    Modifier.size(34.dp)
                            )
                        }

                        Spacer(
                            modifier =
                                Modifier.height(16.dp)
                        )

                        Text(
                            text =
                                "No saved properties yet",

                            color =
                                NgaruiyasText,

                            fontSize = 19.sp,

                            fontWeight =
                                FontWeight.Bold
                        )

                        Spacer(
                            modifier =
                                Modifier.height(7.dp)
                        )

                        Text(
                            text =
                                "Tap the heart on a property to save it here.",

                            color =
                                NgaruiyasTextSecondary,

                            fontSize = 11.sp
                        )
                    }
                }
            }

            // =================================================
            // SAVED PROPERTIES
            // =================================================

            else -> {

                LazyColumn(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(
                            innerPadding
                        )
                        .padding(
                            horizontal = 20.dp,
                            vertical = 16.dp
                        ),

                    verticalArrangement =
                        Arrangement.spacedBy(12.dp)
                ) {

                    item {

                        Text(
                            text =
                                "${savedPropertyIds.size} saved " +
                                        if (
                                            savedPropertyIds.size == 1
                                        ) {
                                            "property"
                                        } else {
                                            "properties"
                                        },

                            color =
                                NgaruiyasText,

                            fontSize = 19.sp,

                            fontWeight =
                                FontWeight.Bold
                        )
                    }

                    items(
                        items =
                            savedProperties,

                        key = {
                            it.id
                        }
                    ) { property ->

                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clip(
                                    RoundedCornerShape(
                                        20.dp
                                    )
                                )
                                .background(
                                    Color.White
                                )
                                .clickable {

                                    if (
                                        property.id
                                            .isNotBlank()
                                    ) {

                                        navController.navigate(
                                            Routes.PropertyDetails
                                                .createRoute(
                                                    property.id
                                                )
                                        )
                                    }
                                }
                                .padding(16.dp)
                        ) {

                            Row(
                                verticalAlignment =
                                    Alignment.CenterVertically
                            ) {

                                Box(
                                    modifier = Modifier
                                        .size(56.dp)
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
                                            Icons.Outlined.Favorite,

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
                                        Modifier.width(13.dp)
                                )

                                Column {

                                    Text(
                                        text =
                                            property.title
                                                .ifBlank {
                                                    "Property Opportunity"
                                                },

                                        color =
                                            NgaruiyasText,

                                        fontSize = 15.sp,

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
                                                Modifier.size(14.dp)
                                        )

                                        Spacer(
                                            modifier =
                                                Modifier.width(3.dp)
                                        )

                                        Text(
                                            text =
                                                property.location
                                                    .ifBlank {
                                                        "Kenya"
                                                    },

                                            color =
                                                NgaruiyasTextSecondary,

                                            fontSize = 10.sp
                                        )
                                    }
                                }
                            }

                            Spacer(
                                modifier =
                                    Modifier.height(12.dp)
                            )

                            Text(
                                text =
                                    property.price.ifBlank {
                                        "Price on request"
                                    },

                                color =
                                    NgaruiyasGreen,

                                fontSize = 17.sp,

                                fontWeight =
                                    FontWeight.Bold
                            )

                            Spacer(
                                modifier =
                                    Modifier.height(4.dp)
                            )

                            Text(
                                text =
                                    property.type.ifBlank {
                                        "Property"
                                    },

                                color =
                                    NgaruiyasTextSecondary,

                                fontSize = 9.sp
                            )
                        }
                    }
                }
            }
        }
    }
}
