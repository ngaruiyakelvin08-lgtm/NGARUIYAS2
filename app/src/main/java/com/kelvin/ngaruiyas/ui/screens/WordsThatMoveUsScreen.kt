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
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.ArrowBack
import androidx.compose.material.icons.outlined.AutoAwesome
import androidx.compose.material.icons.outlined.FavoriteBorder
import androidx.compose.material.icons.outlined.LocationOn
import androidx.compose.material.icons.outlined.MusicNote
import androidx.compose.material.icons.outlined.Public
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
fun WordsThatMoveUsScreen(
    navController: NavController
) {

    var selectedTheme by remember {
        mutableIntStateOf(0)
    }

    val themes = listOf(
        "PRAY",
        "MY LIFE",
        "5HRS TILL NAIROBI",
        "I ALONE",
        "LAYE MI"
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
                        text = "NGA'RUIYA'S JOURNEY",
                        color = NgaruiyasGreen,
                        fontSize = 10.sp,
                        fontWeight = FontWeight.Bold,
                        letterSpacing = 1.4.sp
                    )

                    Text(
                        text = "Words That Move Us",
                        color = NgaruiyasText,
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold
                    )
                }

                Icon(
                    imageVector = Icons.Outlined.MusicNote,
                    contentDescription = null,
                    tint = NgaruiyasGreen,
                    modifier = Modifier
                        .padding(end = 8.dp)
                        .size(23.dp)
                )
            }
        }
    ) { innerPadding ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(NgaruiyasIvory)
                .padding(innerPadding)
                .verticalScroll(
                    rememberScrollState()
                )
        ) {

            // =========================================
            // CINEMATIC HERO
            // =========================================

            Column(
                modifier = Modifier
                    .padding(
                        horizontal = 20.dp,
                        vertical = 8.dp
                    )
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(28.dp))
                    .background(NgaruiyasGreen)
                    .padding(24.dp)
            ) {

                Box(
                    modifier = Modifier
                        .size(55.dp)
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
                        modifier = Modifier.size(29.dp)
                    )
                }

                Spacer(
                    modifier = Modifier.height(18.dp)
                )

                Text(
                    text = "WORDS THAT MOVE US",
                    color = NgaruiyasGold,
                    fontSize = 10.sp,
                    fontWeight = FontWeight.Bold,
                    letterSpacing = 1.5.sp
                )

                Spacer(
                    modifier = Modifier.height(7.dp)
                )

                Text(
                    text = "Every destination\nstarts with a dream.",
                    color = Color.White,
                    fontSize = 27.sp,
                    fontWeight = FontWeight.Bold,
                    lineHeight = 33.sp
                )

                Spacer(
                    modifier = Modifier.height(11.dp)
                )

                Text(
                    text = "Sometimes the journey needs more than a map. It needs belief, patience, courage and a reason to keep moving.",
                    color = Color.White.copy(alpha = 0.80f),
                    fontSize = 11.sp,
                    lineHeight = 18.sp
                )

                Spacer(
                    modifier = Modifier.height(18.dp)
                )

                Row(
                    verticalAlignment = Alignment.CenterVertically
                ) {

                    Icon(
                        imageVector = Icons.Outlined.LocationOn,
                        contentDescription = null,
                        tint = NgaruiyasGold,
                        modifier = Modifier.size(16.dp)
                    )

                    Spacer(
                        modifier = Modifier.width(5.dp)
                    )

                    Text(
                        text = "FROM WHERE YOU ARE TO WHERE YOU BELONG",
                        color = Color.White.copy(alpha = 0.75f),
                        fontSize = 8.sp,
                        fontWeight = FontWeight.Bold,
                        letterSpacing = 0.7.sp
                    )
                }
            }

            Spacer(
                modifier = Modifier.height(18.dp)
            )

            // =========================================
            // THEMES
            // =========================================

            Text(
                text = "CHOOSE A THEME",
                modifier = Modifier.padding(
                    horizontal = 20.dp
                ),
                color = NgaruiyasGreen,
                fontSize = 10.sp,
                fontWeight = FontWeight.Bold,
                letterSpacing = 1.2.sp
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

                themes.forEachIndexed { index, theme ->

                    ThemeChip(
                        title = theme,
                        selected = selectedTheme == index,
                        onClick = {
                            selectedTheme = index
                        }
                    )
                }
            }

            Spacer(
                modifier = Modifier.height(17.dp)
            )

            // =========================================
            // MAIN QUOTE
            // =========================================

            InspirationQuoteCard(
                theme = themes[selectedTheme],
                quote = when (selectedTheme) {

                    0 -> "Keep faith in the journey. Some doors take time to open, some opportunities need patience, and some dreams become real only after we keep showing up for them."

                    1 -> "Your life is your story. You may not control every chapter, but you can decide what you build from the experiences, opportunities and choices placed in front of you."

                    2 -> "A destination can feel far away when you are standing at the beginning. Keep moving. Every hour, every decision and every small step can bring the future closer."

                    3 -> "There are moments when you have to believe in yourself before anyone else understands the vision. Independence begins with knowing what you want to build."

                    else -> "Dream beyond what is immediately visible. Build with courage, live with purpose and remember that a meaningful future is created one decision at a time."
                }
            )

            Spacer(
                modifier = Modifier.height(17.dp)
            )

            // =========================================
            // LONG INSPIRATION
            // =========================================

            Column(
                modifier = Modifier
                    .padding(horizontal = 20.dp)
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(23.dp))
                    .background(Color.White)
                    .padding(20.dp)
            ) {

                Row(
                    verticalAlignment = Alignment.CenterVertically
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
                            imageVector = Icons.Outlined.FavoriteBorder,
                            contentDescription = null,
                            tint = NgaruiyasGreen,
                            modifier = Modifier.size(21.dp)
                        )
                    }

                    Spacer(
                        modifier = Modifier.width(10.dp)
                    )

                    Column {

                        Text(
                            text = "THE JOURNEY",
                            color = NgaruiyasGreen,
                            fontSize = 9.sp,
                            fontWeight = FontWeight.Bold,
                            letterSpacing = 1.1.sp
                        )

                        Text(
                            text = "Keep moving forward",
                            color = NgaruiyasText,
                            fontSize = 16.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }

                Spacer(
                    modifier = Modifier.height(15.dp)
                )

                Text(
                    text = """
                        Every person has a journey. Some journeys begin in a small home, some begin with a dream of owning land, and others begin with a simple decision to create something better for the people they love.

                        The road is not always obvious. There can be uncertainty, waiting, unexpected changes and moments when the destination feels further away than it did yesterday. But progress does not always have to be dramatic. Sometimes progress is simply choosing to continue.

                        A home is more than walls. Land is more than a piece of ground. A property can represent security, opportunity, family, independence and the possibility of a different future.

                        That is why the NGA'RUIYA'S vision is built around the journey rather than just the transaction.

                        Discover something meaningful. Understand it. Ask questions. Connect with the right people. Take your time. Make informed decisions. Then keep building.

                        For someone living far from home, the journey may cross borders. A dream in Nairobi can begin thousands of kilometres away. Technology can shorten that distance by bringing information, opportunities and trusted connections closer.

                        For someone starting with very little, the journey may begin with knowledge. Learning about land. Understanding property. Discovering what is possible.

                        For someone who has already achieved success, the journey may become about building a legacy.

                        The important thing is that every journey is different.

                        Do not measure your beginning against somebody else's destination.

                        Build at your own pace. Learn from every step. Keep your vision clear.

                        The future belongs to people who are willing to imagine it before they can see it.

                        And sometimes, all it takes to begin is one decision:

                        Keep moving.
                    """.trimIndent(),
                    color = NgaruiyasTextSecondary,
                    fontSize = 11.sp,
                    lineHeight = 19.sp
                )
            }

            Spacer(
                modifier = Modifier.height(17.dp)
            )

            // =========================================
            // MUSIC INSPIRED MESSAGE
            // =========================================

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

                    Icon(
                        imageVector = Icons.Outlined.MusicNote,
                        contentDescription = null,
                        tint = NgaruiyasGold,
                        modifier = Modifier.size(23.dp)
                    )

                    Spacer(
                        modifier = Modifier.width(9.dp)
                    )

                    Text(
                        text = "MUSIC & THE JOURNEY",
                        color = NgaruiyasGold,
                        fontSize = 9.sp,
                        fontWeight = FontWeight.Bold,
                        letterSpacing = 1.1.sp
                    )
                }

                Spacer(
                    modifier = Modifier.height(10.dp)
                )

                Text(
                    text = "Music can remind us that ambition, struggle, hope and the search for something better are experiences shared by people everywhere.",
                    color = Color.White,
                    fontSize = 12.sp,
                    lineHeight = 18.sp
                )

                Spacer(
                    modifier = Modifier.height(9.dp)
                )

                Text(
                    text = "Inspired by themes found in contemporary African music.",
                    color = Color.White.copy(alpha = 0.60f),
                    fontSize = 9.sp
                )
            }

            Spacer(
                modifier = Modifier.height(17.dp)
            )

            // =========================================
            // NAIROBI MESSAGE
            // =========================================

            Row(
                modifier = Modifier
                    .padding(horizontal = 20.dp)
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(20.dp))
                    .background(Color.White)
                    .padding(18.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {

                Box(
                    modifier = Modifier
                        .size(47.dp)
                        .clip(CircleShape)
                        .background(
                            NgaruiyasGreen.copy(alpha = 0.09f)
                        ),
                    contentAlignment = Alignment.Center
                ) {

                    Icon(
                        imageVector = Icons.Outlined.Public,
                        contentDescription = null,
                        tint = NgaruiyasGreen,
                        modifier = Modifier.size(24.dp)
                    )
                }

                Spacer(
                    modifier = Modifier.width(11.dp)
                )

                Column {

                    Text(
                        text = "FROM THE WORLD TO NAIROBI",
                        color = NgaruiyasGreen,
                        fontSize = 9.sp,
                        fontWeight = FontWeight.Bold,
                        letterSpacing = 1.sp
                    )

                    Spacer(
                        modifier = Modifier.height(3.dp)
                    )

                    Text(
                        text = "Distance should never stop a dream.",
                        color = NgaruiyasText,
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Bold
                    )

                    Text(
                        text = "NGA'RUIYA'S connects the journey.",
                        color = NgaruiyasTextSecondary,
                        fontSize = 9.sp
                    )
                }
            }

            Spacer(
                modifier = Modifier.height(20.dp)
            )

            // =========================================
            // FOOTER
            // =========================================

            Text(
                text = "NGA'RUIYA'S • BUILDING THE FUTURE OF PROPERTY",
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp),
                color = NgaruiyasGreen,
                fontSize = 8.sp,
                fontWeight = FontWeight.Bold,
                letterSpacing = 0.8.sp
            )

            Spacer(
                modifier = Modifier.height(25.dp)
            )
        }
    }
}


// =====================================================
// THEME CHIP
// =====================================================

@Composable
private fun ThemeChip(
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
            fontSize = 9.sp,
            fontWeight = FontWeight.Bold
        )
    }
}


// =====================================================
// QUOTE CARD
// =====================================================

@Composable
private fun InspirationQuoteCard(
    theme: String,
    quote: String
) {

    Column(
        modifier = Modifier
            .padding(horizontal = 20.dp)
            .fillMaxWidth()
            .clip(RoundedCornerShape(23.dp))
            .background(
                NgaruiyasGreen.copy(alpha = 0.08f)
            )
            .padding(21.dp)
    ) {

        Text(
            text = theme,
            color = NgaruiyasGold,
            fontSize = 10.sp,
            fontWeight = FontWeight.Bold,
            letterSpacing = 1.3.sp
        )

        Spacer(
            modifier = Modifier.height(9.dp)
        )

        Text(
            text = "“",
            color = NgaruiyasGreen,
            fontSize = 38.sp,
            fontWeight = FontWeight.Bold
        )

        Text(
            text = quote,
            color = NgaruiyasText,
            fontSize = 16.sp,
            fontWeight = FontWeight.SemiBold,
            lineHeight = 24.sp
        )

        Spacer(
            modifier = Modifier.height(10.dp)
        )

        Text(
            text = "— NGA'RUIYA'S ORIGINAL INSPIRATION",
            color = NgaruiyasGreen,
            fontSize = 8.sp,
            fontWeight = FontWeight.Bold,
            letterSpacing = 0.7.sp
        )
    }
}