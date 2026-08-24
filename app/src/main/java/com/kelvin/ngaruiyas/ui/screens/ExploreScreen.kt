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
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.ArrowBack
import androidx.compose.material.icons.outlined.Apps
import androidx.compose.material.icons.outlined.Business
import androidx.compose.material.icons.outlined.FilterList
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.Landscape
import androidx.compose.material.icons.outlined.LocationOn
import androidx.compose.material.icons.outlined.Search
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
import com.data.viewmodel.PropertyViewModel
import com.kelvin.ngaruiyas.R
import com.kelvin.ngaruiyas.ui.theme.NgaruiyasGreen
import com.kelvin.ngaruiyas.ui.theme.NgaruiyasGold
import com.kelvin.ngaruiyas.ui.theme.NgaruiyasIvory
import com.kelvin.ngaruiyas.ui.theme.NgaruiyasText
import com.kelvin.ngaruiyas.ui.theme.NgaruiyasTextSecondary
import com.navigation.Routes
import model.Property

@Composable
fun ExploreScreen(
    navController: NavController
) {

    // =====================================================
    // PROPERTY DATA
    // =====================================================

    val viewModel = remember {
        PropertyViewModel()
    }

    val properties by
    viewModel.properties.collectAsState()

    val isLoading by
    viewModel.isLoading.collectAsState()

    val error by
    viewModel.error.collectAsState()

    // =====================================================
    // SEARCH / FILTER STATE
    // =====================================================

    var searchText by remember {
        mutableStateOf("")
    }

    var selectedType by remember {
        mutableStateOf("All")
    }

    LaunchedEffect(Unit) {
        viewModel.loadProperties()
    }

    // =====================================================
    // FILTERED PROPERTIES
    // =====================================================

    val filteredProperties =
        properties.filter { property ->

            val matchesSearch =
                searchText.isBlank() ||
                        property.title.contains(
                            searchText,
                            ignoreCase = true
                        ) ||
                        property.location.contains(
                            searchText,
                            ignoreCase = true
                        ) ||
                        property.type.contains(
                            searchText,
                            ignoreCase = true
                        )

            val matchesType =
                selectedType == "All" ||
                        property.type.equals(
                            selectedType,
                            ignoreCase = true
                        )

            matchesSearch && matchesType
        }

    // =====================================================
    // SCREEN
    // =====================================================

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
                            "EXPLORE",

                        color =
                            NgaruiyasGreen,

                        fontSize = 13.sp,

                        fontWeight =
                            FontWeight.Bold,

                        letterSpacing = 1.3.sp
                    )

                    Text(
                        text =
                            "Discover property opportunities",

                        color =
                            NgaruiyasTextSecondary,

                        fontSize = 10.sp
                    )
                }

                Icon(
                    imageVector =
                        Icons.Outlined.FilterList,

                    contentDescription =
                        "Filters",

                    tint =
                        NgaruiyasGreen,

                    modifier =
                        Modifier.size(22.dp)
                )
            }
        }

    ) { innerPadding ->

        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),

            verticalArrangement =
                Arrangement.spacedBy(14.dp)
        ) {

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
                            horizontal = 20.dp,
                            vertical = 4.dp
                        ),

                    singleLine = true,

                    placeholder = {
                        Text(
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

                    shape =
                        RoundedCornerShape(17.dp),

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
            // FILTERS
            // =================================================

            item {

                Row(
                    modifier = Modifier
                        .horizontalScroll(
                            rememberScrollState()
                        )
                        .padding(
                            horizontal = 20.dp
                        ),

                    horizontalArrangement =
                        Arrangement.spacedBy(8.dp)
                ) {

                    PropertyFilterChip(
                        title = "All",
                        icon = Icons.Outlined.Apps,
                        selected =
                            selectedType == "All"
                    ) {
                        selectedType = "All"
                    }

                    PropertyFilterChip(
                        title = "House",
                        icon = Icons.Outlined.Home,
                        selected =
                            selectedType == "House"
                    ) {
                        selectedType = "House"
                    }

                    PropertyFilterChip(
                        title = "Land",
                        icon = Icons.Outlined.Landscape,
                        selected =
                            selectedType == "Land"
                    ) {
                        selectedType = "Land"
                    }

                    PropertyFilterChip(
                        title = "Commercial",
                        icon = Icons.Outlined.Business,
                        selected =
                            selectedType == "Commercial"
                    ) {
                        selectedType = "Commercial"
                    }

                    PropertyFilterChip(
                        title = "Investment",
                        icon = Icons.Outlined.Apps,
                        selected =
                            selectedType == "Investment"
                    ) {
                        selectedType = "Investment"
                    }
                }
            }

            // =================================================
            // RESULT COUNT
            // =================================================

            item {

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(
                            horizontal = 20.dp
                        ),

                    verticalAlignment =
                        Alignment.CenterVertically
                ) {

                    Text(
                        text =
                            if (filteredProperties.size == 1) {
                                "1 property found"
                            } else {
                                "${filteredProperties.size} properties found"
                            },

                        color =
                            NgaruiyasText,

                        fontSize = 17.sp,

                        fontWeight =
                            FontWeight.Bold
                    )
                }
            }

            // =================================================
            // LOADING
            // =================================================

            if (isLoading) {

                item {

                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(250.dp),

                        contentAlignment =
                            Alignment.Center
                    ) {

                        CircularProgressIndicator(
                            color =
                                NgaruiyasGreen
                        )
                    }
                }
            }

            // =================================================
            // ERROR
            // =================================================

            else if (
                error != null &&
                properties.isEmpty()
            ) {

                item {

                    EmptyExploreState(
                        title =
                            "Unable to load properties",

                        description =
                            error
                                ?: "Please check your connection."
                    )
                }
            }

            // =================================================
            // EMPTY SEARCH RESULT
            // =================================================

            else if (
                filteredProperties.isEmpty()
            ) {

                item {

                    EmptyExploreState(
                        title =
                            "No properties found",

                        description =
                            "Try another search or choose a different property type."
                    )
                }
            }

            // =================================================
            // PROPERTY LIST
            // =================================================

            else {

                items(
                    items =
                        filteredProperties,

                    key = {
                        it.id
                    }
                ) { property ->

                    ExplorePropertyCard(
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
// PROPERTY FILTER CHIP
// =====================================================

@Composable
private fun PropertyFilterChip(
    title: String,
    icon: ImageVector,
    selected: Boolean,
    onClick: () -> Unit
) {

    Row(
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
                horizontal = 14.dp,
                vertical = 9.dp
            ),

        verticalAlignment =
            Alignment.CenterVertically
    ) {

        Icon(
            imageVector =
                icon,

            contentDescription =
                title,

            tint =
                if (selected) {
                    NgaruiyasGold
                } else {
                    NgaruiyasGreen
                },

            modifier =
                Modifier.size(17.dp)
        )

        Spacer(
            modifier =
                Modifier.width(6.dp)
        )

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
                FontWeight.Bold
        )
    }
}


// =====================================================
// PROPERTY CARD
// =====================================================

@Composable
private fun ExplorePropertyCard(
    property: Property,
    onClick: () -> Unit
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

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(
                horizontal = 20.dp
            )
            .clip(
                RoundedCornerShape(22.dp)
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
                .height(210.dp)
        ) {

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
                    .padding(12.dp)
                    .clip(
                        RoundedCornerShape(50.dp)
                    )
                    .background(
                        NgaruiyasGold
                    )
                    .padding(
                        horizontal = 10.dp,
                        vertical = 6.dp
                    ),

                color =
                    NgaruiyasGreen,

                fontSize = 8.sp,

                fontWeight =
                    FontWeight.Bold
            )
        }

        Column(
            modifier =
                Modifier.padding(16.dp)
        ) {

            Text(
                text =
                    property.title.ifBlank {
                        "Property Opportunity"
                    },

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
                            "Kenya"
                        },

                    color =
                        NgaruiyasTextSecondary,

                    fontSize = 11.sp
                )
            }

            Spacer(
                modifier =
                    Modifier.height(9.dp)
            )

            Row(
                verticalAlignment =
                    Alignment.CenterVertically
            ) {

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
                        Modifier.width(8.dp)
                )

                Text(
                    text =
                        property.type.ifBlank {
                            "Property"
                        },

                    modifier = Modifier
                        .clip(
                            RoundedCornerShape(
                                50.dp
                            )
                        )
                        .background(
                            NgaruiyasGreen.copy(
                                alpha = 0.08f
                            )
                        )
                        .padding(
                            horizontal = 8.dp,
                            vertical = 4.dp
                        ),

                    color =
                        NgaruiyasGreen,

                    fontSize = 8.sp,

                    fontWeight =
                        FontWeight.Bold
                )
            }
        }
    }
}


// =====================================================
// EMPTY STATE
// =====================================================

@Composable
private fun EmptyExploreState(
    title: String,
    description: String
) {

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .padding(
                horizontal = 20.dp,
                vertical = 40.dp
            )
            .clip(
                RoundedCornerShape(22.dp)
            )
            .background(
                Color.White
            )
            .padding(28.dp),

        contentAlignment =
            Alignment.Center
    ) {

        Column(
            horizontalAlignment =
                Alignment.CenterHorizontally
        ) {

            Box(
                modifier = Modifier
                    .size(64.dp)
                    .clip(CircleShape)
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
                        Icons.Outlined.Search,

                    contentDescription =
                        null,

                    tint =
                        NgaruiyasGreen,

                    modifier =
                        Modifier.size(30.dp)
                )
            }

            Spacer(
                modifier =
                    Modifier.height(14.dp)
            )

            Text(
                text =
                    title,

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
                    description,

                color =
                    NgaruiyasTextSecondary,

                fontSize = 11.sp,

                lineHeight = 17.sp
            )
        }
    }
}