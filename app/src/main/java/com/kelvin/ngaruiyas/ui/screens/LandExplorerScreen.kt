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
import androidx.compose.material.icons.automirrored.outlined.ArrowBack
import androidx.compose.material.icons.outlined.Agriculture
import androidx.compose.material.icons.outlined.Business
import androidx.compose.material.icons.outlined.CheckCircle
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.LocationOn
import androidx.compose.material.icons.outlined.Map
import androidx.compose.material.icons.outlined.Search
import androidx.compose.material.icons.outlined.Security
import androidx.compose.material.icons.outlined.Verified
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.data.viewmodel.PropertyViewModel
import com.kelvin.ngaruiyas.R
import com.kelvin.ngaruiyas.ui.theme.NgaruiyasGold
import com.kelvin.ngaruiyas.ui.theme.NgaruiyasGreen
import com.kelvin.ngaruiyas.ui.theme.NgaruiyasIvory
import com.kelvin.ngaruiyas.ui.theme.NgaruiyasText
import com.kelvin.ngaruiyas.ui.theme.NgaruiyasTextSecondary
import com.navigation.Routes

@Composable
fun LandExplorerScreen(
    navController: NavController
) {

    var searchText by remember {
        mutableStateOf("")
    }

    var selectedType by remember {
        mutableIntStateOf(0)
    }

    val propertyViewModel = remember {
        PropertyViewModel()
    }

    val properties by propertyViewModel.properties.collectAsState()
    val isLoading by propertyViewModel.isLoading.collectAsState()

    val landTypes = listOf(
        "All",
        "Residential",
        "Agricultural",
        "Commercial"
    )

    val filteredLand = properties.filter { property ->
        val isLand = property.type.equals("Land", ignoreCase = true)
        val searchMatch = property.title.contains(searchText, ignoreCase = true) ||
                property.location.contains(searchText, ignoreCase = true)
        
        isLand && searchMatch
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
                        text = "LAND EXPLORER",
                        color = NgaruiyasGreen,
                        fontSize = 10.sp,
                        fontWeight = FontWeight.Bold,
                        letterSpacing = 1.4.sp
                    )

                    Text(
                        text = "Discover land with confidence",
                        color = NgaruiyasText,
                        fontSize = 17.sp,
                        fontWeight = FontWeight.Bold
                    )
                }

                Icon(
                    imageVector = Icons.Outlined.Map,
                    contentDescription = "Map",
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
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {

            // -----------------------------------------
            // INTRO
            // -----------------------------------------

            item {

                Column(
                    modifier = Modifier.padding(
                        horizontal = 20.dp,
                        vertical = 8.dp
                    )
                ) {

                    Text(
                        text = "LAND, REIMAGINED.",
                        color = NgaruiyasGold,
                        fontSize = 10.sp,
                        fontWeight = FontWeight.Bold,
                        letterSpacing = 1.5.sp
                    )

                    Spacer(
                        modifier = Modifier.height(5.dp)
                    )

                    Text(
                        text = "Find land for what comes next.",
                        color = NgaruiyasText,
                        fontSize = 25.sp,
                        fontWeight = FontWeight.Bold,
                        lineHeight = 31.sp
                    )

                    Spacer(
                        modifier = Modifier.height(6.dp)
                    )

                    Text(
                        text = "Explore land opportunities with location, intended use and future verification information brought together in one place.",
                        color = NgaruiyasTextSecondary,
                        fontSize = 12.sp,
                        lineHeight = 18.sp
                    )
                }
            }

            // -----------------------------------------
            // SEARCH
            // -----------------------------------------

            item {

                OutlinedTextField(
                    value = searchText,
                    onValueChange = {
                        searchText = it
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 20.dp),
                    singleLine = true,
                    placeholder = {
                        Text(
                            text = "Search Kiambu, Nairobi, Nakuru..."
                        )
                    },
                    leadingIcon = {
                        Icon(
                            imageVector = Icons.Outlined.Search,
                            contentDescription = "Search"
                        )
                    },
                    shape = RoundedCornerShape(17.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = NgaruiyasGreen,
                        unfocusedBorderColor = Color.Black.copy(
                            alpha = 0.10f
                        ),
                        focusedContainerColor = Color.White,
                        unfocusedContainerColor = Color.White
                    )
                )
            }

            // -----------------------------------------
            // LAND TYPES
            // -----------------------------------------

            item {

                Column {

                    Text(
                        text = "What are you looking for?",
                        modifier = Modifier.padding(
                            horizontal = 20.dp
                        ),
                        color = NgaruiyasText,
                        fontSize = 18.sp,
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

                        landTypes.forEachIndexed { index, type ->

                            LandTypeChip(
                                title = type,
                                selected = selectedType == index,
                                onClick = {
                                    selectedType = index
                                }
                            )
                        }
                    }
                }
            }

            // -----------------------------------------
            // FEATURED LAND
            // -----------------------------------------

            item {

                FeaturedLandCard(
                    imageRes = R.drawable.home_hero3
                )
            }

            // -----------------------------------------
            // LAND OPPORTUNITIES
            // -----------------------------------------

            if (isLoading) {
                item {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(200.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        androidx.compose.material3.CircularProgressIndicator(
                            color = NgaruiyasGreen
                        )
                    }
                }
            } else if (filteredLand.isEmpty()) {
                item {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 40.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = "No land opportunities found.",
                            color = NgaruiyasTextSecondary,
                            fontSize = 14.sp
                        )
                    }
                }
            } else {
                item {
                    Column {
                        Text(
                            text = "Featured land opportunities",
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
                    }
                }

                items(filteredLand.size) { index ->
                    val property = filteredLand[index]
                    LandOpportunityCard(
                        imageRes = R.drawable.land1,
                        title = property.title,
                        location = property.location,
                        size = "1/2 Acre", // Placeholder size
                        price = property.price,
                        onClick = {
                            if (property.id.isNotBlank()) {
                                navController.navigate(
                                    Routes.PropertyDetails.createRoute(property.id)
                                )
                            }
                        }
                    )
                    Spacer(modifier = Modifier.height(10.dp))
                }
            }

            // -----------------------------------------
            // SMART VERIFICATION
            // -----------------------------------------

            item {

                Column(
                    modifier = Modifier
                        .padding(horizontal = 20.dp)
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(23.dp))
                        .background(NgaruiyasGreen)
                        .padding(20.dp)
                ) {

                    Row(
                        verticalAlignment = Alignment.CenterVertically
                    ) {

                        Box(
                            modifier = Modifier
                                .size(46.dp)
                                .clip(CircleShape)
                                .background(
                                    Color.White.copy(alpha = 0.12f)
                                ),
                            contentAlignment = Alignment.Center
                        ) {

                            Icon(
                                imageVector = Icons.Outlined.Security,
                                contentDescription = null,
                                tint = NgaruiyasGold,
                                modifier = Modifier.size(25.dp)
                            )
                        }

                        Spacer(
                            modifier = Modifier.width(11.dp)
                        )

                        Column {

                            Text(
                                text = "SMART LAND VERIFICATION",
                                color = NgaruiyasGold,
                                fontSize = 10.sp,
                                fontWeight = FontWeight.Bold,
                                letterSpacing = 1.sp
                            )

                            Text(
                                text = "A future built around trust",
                                color = Color.White,
                                fontSize = 17.sp,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }

                    Spacer(
                        modifier = Modifier.height(15.dp)
                    )

                    Text(
                        text = "NGA'RUIYA'S is designed to bring land information and professional verification pathways together before a buyer moves forward.",
                        color = Color.White.copy(alpha = 0.80f),
                        fontSize = 11.sp,
                        lineHeight = 18.sp
                    )

                    Spacer(
                        modifier = Modifier.height(14.dp)
                    )

                    VerificationMiniItem(
                        title = "Location",
                        subtitle = "Property mapping"
                    )

                    VerificationMiniItem(
                        title = "Documents",
                        subtitle = "Structured document review"
                    )

                    VerificationMiniItem(
                        title = "Professionals",
                        subtitle = "Future lawyer & surveyor pathways"
                    )
                }
            }

            // -----------------------------------------
            // LAND USE
            // -----------------------------------------

            item {

                Column {

                    Text(
                        text = "Imagine what you could build",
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
                        horizontalArrangement = Arrangement.spacedBy(11.dp)
                    ) {

                        LandUseCard(
                            icon = Icons.Outlined.Home,
                            title = "Home",
                            subtitle = "Build & live"
                        )

                        LandUseCard(
                            icon = Icons.Outlined.Agriculture,
                            title = "Agriculture",
                            subtitle = "Grow & produce"
                        )

                        LandUseCard(
                            icon = Icons.Outlined.Business,
                            title = "Business",
                            subtitle = "Develop & grow"
                        )
                    }
                }
            }

            // -----------------------------------------
            // FINAL MESSAGE
            // -----------------------------------------

            item {

                Column(
                    modifier = Modifier
                        .padding(horizontal = 20.dp)
                        .clip(RoundedCornerShape(21.dp))
                        .background(Color.White)
                        .padding(20.dp)
                ) {

                    Text(
                        text = "FROM LAND TO POSSIBILITY",
                        modifier = Modifier.clickable {
                            navController.navigate(
                                Routes.DiasporaCenter.route
                            )
                        },
                        color = NgaruiyasGreen,
                        fontSize = 10.sp,
                        fontWeight = FontWeight.Bold,
                        letterSpacing = 1.3.sp
                    )

                    Spacer(
                        modifier = Modifier.height(7.dp)
                    )

                    Text(
                        text = "The land is only the beginning.",
                        color = NgaruiyasText,
                        fontSize = 19.sp,
                        fontWeight = FontWeight.Bold
                    )

                    Spacer(
                        modifier = Modifier.height(6.dp)
                    )

                    Text(
                        text = "The future NGA'RUIYA'S ecosystem can connect land discovery with verification, professionals, investment and development.",
                        color = NgaruiyasTextSecondary,
                        fontSize = 11.sp,
                        lineHeight = 18.sp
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
// LAND TYPE CHIP
// =====================================================

@Composable
private fun LandTypeChip(
    title: String,
    selected: Boolean,
    onClick: () -> Unit
) {

    Box(
        modifier = Modifier
            .clip(RoundedCornerShape(50.dp))
            .background(
                if (selected)
                    NgaruiyasGreen
                else
                    Color.White
            )
            .clickable {
                onClick()
            }
            .padding(
                horizontal = 16.dp,
                vertical = 10.dp
            )
    ) {

        Text(
            text = title,
            color = if (selected)
                Color.White
            else
                NgaruiyasText,
            fontSize = 11.sp,
            fontWeight = FontWeight.SemiBold
        )
    }
}


// =====================================================
// FEATURED LAND
// =====================================================

@Composable
private fun FeaturedLandCard(
    imageRes: Int
) {

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(235.dp)
            .padding(horizontal = 20.dp)
            .clip(RoundedCornerShape(24.dp))
    ) {

        Image(
            painter = painterResource(
                id = imageRes
            ),
            contentDescription = "Featured land",
            modifier = Modifier.fillMaxSize(),
            contentScale = ContentScale.Crop
        )

        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    Color.Black.copy(alpha = 0.35f)
                )
        )

        Row(
            modifier = Modifier
                .padding(15.dp)
                .clip(RoundedCornerShape(50.dp))
                .background(NgaruiyasGold)
                .padding(
                    horizontal = 10.dp,
                    vertical = 6.dp
                ),
            verticalAlignment = Alignment.CenterVertically
        ) {

            Icon(
                imageVector = Icons.Outlined.Map,
                contentDescription = null,
                tint = NgaruiyasGreen,
                modifier = Modifier.size(15.dp)
            )

            Spacer(
                modifier = Modifier.width(5.dp)
            )

            Text(
                text = "LAND OPPORTUNITY",
                color = NgaruiyasGreen,
                fontSize = 8.sp,
                fontWeight = FontWeight.Bold
            )
        }

        Column(
            modifier = Modifier
                .align(Alignment.BottomStart)
                .padding(18.dp)
        ) {

            Text(
                text = "Prime Development Land",
                color = Color.White,
                fontSize = 21.sp,
                fontWeight = FontWeight.Bold
            )

            Spacer(
                modifier = Modifier.height(4.dp)
            )

            Text(
                text = "Kiambu County • 1/2 Acre",
                color = Color.White.copy(alpha = 0.85f),
                fontSize = 11.sp
            )

            Spacer(
                modifier = Modifier.height(7.dp)
            )

            Text(
                text = "KES 18M",
                color = NgaruiyasGold,
                fontSize = 15.sp,
                fontWeight = FontWeight.Bold
            )
        }
    }
}


// =====================================================
// LAND OPPORTUNITY CARD
// =====================================================

@Composable
private fun LandOpportunityCard(
    imageRes: Int,
    title: String,
    location: String,
    size: String,
    price: String,
    onClick: () -> Unit
) {

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 20.dp)
            .clip(RoundedCornerShape(20.dp))
            .background(Color.White)
            .clickable {
                onClick()
            }
            .padding(10.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {

        Image(
            painter = painterResource(
                id = imageRes
            ),
            contentDescription = title,
            modifier = Modifier
                .size(105.dp)
                .clip(RoundedCornerShape(15.dp)),
            contentScale = ContentScale.Crop
        )

        Spacer(
            modifier = Modifier.width(12.dp)
        )

        Column(
            modifier = Modifier.weight(1f)
        ) {

            Text(
                text = "LAND",
                color = NgaruiyasGreen,
                fontSize = 8.sp,
                fontWeight = FontWeight.Bold,
                letterSpacing = 1.sp
            )

            Spacer(
                modifier = Modifier.height(4.dp)
            )

            Text(
                text = title,
                color = NgaruiyasText,
                fontSize = 14.sp,
                fontWeight = FontWeight.Bold
            )

            Spacer(
                modifier = Modifier.height(3.dp)
            )

            Text(
                text = location,
                color = NgaruiyasTextSecondary,
                fontSize = 10.sp
            )

            Spacer(
                modifier = Modifier.height(3.dp)
            )

            Text(
                text = size,
                color = NgaruiyasTextSecondary,
                fontSize = 10.sp
            )

            Spacer(
                modifier = Modifier.height(4.dp)
            )

            Text(
                text = price,
                color = NgaruiyasGreen,
                fontSize = 13.sp,
                fontWeight = FontWeight.Bold
            )
        }
    }
}


// =====================================================
// VERIFICATION MINI ITEM
// =====================================================

@Composable
private fun VerificationMiniItem(
    title: String,
    subtitle: String
) {

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 5.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {

        Icon(
            imageVector = Icons.Outlined.CheckCircle,
            contentDescription = null,
            tint = NgaruiyasGold,
            modifier = Modifier.size(17.dp)
        )

        Spacer(
            modifier = Modifier.width(8.dp)
        )

        Column {

            Text(
                text = title,
                color = Color.White,
                fontSize = 11.sp,
                fontWeight = FontWeight.Bold
            )

            Text(
                text = subtitle,
                color = Color.White.copy(alpha = 0.68f),
                fontSize = 9.sp
            )
        }
    }
}


// =====================================================
// LAND USE CARD
// =====================================================

@Composable
private fun LandUseCard(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    title: String,
    subtitle: String
) {

    Column(
        modifier = Modifier
            .width(145.dp)
            .clip(RoundedCornerShape(18.dp))
            .background(Color.White)
            .padding(15.dp)
    ) {

        Box(
            modifier = Modifier
                .size(42.dp)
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
            modifier = Modifier.height(9.dp)
        )

        Text(
            text = title,
            color = NgaruiyasText,
            fontSize = 14.sp,
            fontWeight = FontWeight.Bold
        )

        Text(
            text = subtitle,
            color = NgaruiyasTextSecondary,
            fontSize = 10.sp
        )
    }
}

