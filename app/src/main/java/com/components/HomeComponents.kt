package com.components



import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Apartment
import androidx.compose.material.icons.outlined.ArrowForward
import androidx.compose.material.icons.outlined.Business
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.Landscape
import androidx.compose.material.icons.outlined.TrendingUp
import androidx.compose.material.icons.outlined.Verified
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.kelvin.ngaruiyas.R
import com.kelvin.ngaruiyas.ui.theme.NgaruiyasGold
import com.kelvin.ngaruiyas.ui.theme.NgaruiyasGreen
import com.kelvin.ngaruiyas.ui.theme.NgaruiyasIvory
import com.kelvin.ngaruiyas.ui.theme.NgaruiyasText
import com.kelvin.ngaruiyas.ui.theme.NgaruiyasTextSecondary

@Composable
fun SectionHeader(
    title: String,
    action: String = "View all",
    onActionClick: () -> Unit = {}
) {

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {

        Text(
            text = title,
            color = NgaruiyasText,
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold
        )

        Text(
            text = action,
            color = NgaruiyasGreen,
            fontSize = 13.sp,
            fontWeight = FontWeight.SemiBold,
            modifier = Modifier.clickable {
                onActionClick()
            }
        )
    }
}


@Composable
fun CategoryCard(
    title: String,
    subtitle: String,
    icon: ImageVector,
    imageRes: Int,
    onClick: () -> Unit = {}
) {

    Column(
        modifier = Modifier
            .size(width = 132.dp, height = 178.dp)
            .clip(RoundedCornerShape(18.dp))
            .background(Color.White)
            .clickable {
                onClick()
            }
    ) {

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(112.dp)
        ) {

            Image(
                painter = painterResource(id = imageRes),
                contentDescription = title,
                modifier = Modifier.fillMaxWidth(),
                contentScale = ContentScale.Crop
            )

            Box(
                modifier = Modifier
                    .align(Alignment.BottomStart)
                    .padding(10.dp)
                    .size(34.dp)
                    .clip(CircleShape)
                    .background(NgaruiyasIvory),
                contentAlignment = Alignment.Center
            ) {

                Icon(
                    imageVector = icon,
                    contentDescription = null,
                    tint = NgaruiyasGreen,
                    modifier = Modifier.size(20.dp)
                )
            }
        }

        Column(
            modifier = Modifier.padding(
                horizontal = 12.dp,
                vertical = 9.dp
            )
        ) {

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
                text = subtitle,
                color = NgaruiyasTextSecondary,
                fontSize = 11.sp,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis
            )
        }
    }
}


@Composable
fun FeatureCard(
    modifier: Modifier = Modifier,
    imageRes: Int,
    title: String,
    location: String,
    price: String,
    onClick: () -> Unit = {}
) {

    Box(
        modifier = modifier
            .fillMaxWidth()
            .height(230.dp)
            .clip(RoundedCornerShape(22.dp))
            .clickable {
                onClick()
            }
    ) {

        Image(
            painter = painterResource(id = imageRes),
            contentDescription = title,
            modifier = Modifier.fillMaxWidth(),
            contentScale = ContentScale.Crop
        )

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(230.dp)
                .background(
                    Brush.verticalGradient(
                        colors = listOf(
                            Color.Transparent,
                            Color.Black.copy(alpha = 0.82f)
                        )
                    )
                )
        )

        // Verified badge
        Row(
            modifier = Modifier
                .padding(14.dp)
                .clip(RoundedCornerShape(50.dp))
                .background(NgaruiyasGold)
                .padding(
                    horizontal = 11.dp,
                    vertical = 7.dp
                ),
            verticalAlignment = Alignment.CenterVertically
        ) {

            Icon(
                imageVector = Icons.Outlined.Verified,
                contentDescription = null,
                tint = NgaruiyasGreen,
                modifier = Modifier.size(15.dp)
            )

            Spacer(
                modifier = Modifier.size(5.dp)
            )

            Text(
                text = "FEATURED PROPERTY",
                color = NgaruiyasGreen,
                fontSize = 9.sp,
                fontWeight = FontWeight.Bold
            )
        }

        Column(
            modifier = Modifier
                .align(Alignment.BottomStart)
                .padding(18.dp)
        ) {

            Text(
                text = title,
                color = Color.White,
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold
            )

            Spacer(
                modifier = Modifier.height(5.dp)
            )

            Text(
                text = location,
                color = Color.White.copy(alpha = 0.85f),
                fontSize = 12.sp
            )

            Spacer(
                modifier = Modifier.height(9.dp)
            )

            Text(
                text = price,
                color = NgaruiyasGold,
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold
            )
        }

        Box(
            modifier = Modifier
                .align(Alignment.BottomEnd)
                .padding(18.dp)
                .size(44.dp)
                .clip(CircleShape)
                .background(NgaruiyasGold),
            contentAlignment = Alignment.Center
        ) {

            Icon(
                imageVector = Icons.Outlined.ArrowForward,
                contentDescription = "Open",
                tint = NgaruiyasGreen
            )
        }
    }
}


@Composable
fun TrustCard(
    modifier: Modifier = Modifier,
    title: String,
    description: String,
    icon: ImageVector,
    dark: Boolean = true,
    onClick: () -> Unit = {}
) {

    val background = if (dark) {
        NgaruiyasGreen
    } else {
        NgaruiyasGold.copy(alpha = 0.18f)
    }

    val titleColor = if (dark) {
        Color.White
    } else {
        NgaruiyasText
    }

    val descriptionColor = if (dark) {
        Color.White.copy(alpha = 0.78f)
    } else {
        NgaruiyasTextSecondary
    }

    Column(
        modifier = modifier
            .clip(RoundedCornerShape(20.dp))
            .background(background)
            .clickable {
                onClick()
            }
            .padding(18.dp)
    ) {

        Icon(
            imageVector = icon,
            contentDescription = null,
            tint = if (dark) NgaruiyasGold else NgaruiyasGreen,
            modifier = Modifier.size(30.dp)
        )

        Spacer(
            modifier = Modifier.height(12.dp)
        )

        Text(
            text = title,
            color = titleColor,
            fontSize = 15.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(
            modifier = Modifier.height(5.dp)
        )

        Text(
            text = description,
            color = descriptionColor,
            fontSize = 11.sp,
            lineHeight = 16.sp
        )

        Spacer(
            modifier = Modifier.height(10.dp)
        )

        Text(
            text = "Explore →",
            color = if (dark) NgaruiyasGold else NgaruiyasGreen,
            fontSize = 12.sp,
            fontWeight = FontWeight.Bold
        )
    }
}


@Composable
fun AiAssistantCard(
    onClick: () -> Unit = {}
) {

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(22.dp))
            .background(Color.White)
            .clickable {
                onClick()
            }
            .padding(18.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {

        Box(
            modifier = Modifier
                .size(58.dp)
                .clip(CircleShape)
                .background(
                    NgaruiyasGreen.copy(alpha = 0.10f)
                ),
            contentAlignment = Alignment.Center
        ) {

            Text(
                text = "AI",
                color = NgaruiyasGreen,
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold
            )
        }

        Spacer(
            modifier = Modifier.size(14.dp)
        )

        Column(
            modifier = Modifier.weight(1f)
        ) {

            Text(
                text = "NGA'RUIYA'S AI ASSISTANT",
                color = NgaruiyasGreen,
                fontSize = 11.sp,
                fontWeight = FontWeight.Bold
            )

            Spacer(
                modifier = Modifier.height(4.dp)
            )

            Text(
                text = "Ask anything about property, land or investment.",
                color = NgaruiyasText,
                fontSize = 14.sp,
                fontWeight = FontWeight.SemiBold
            )

            Spacer(
                modifier = Modifier.height(3.dp)
            )

            Text(
                text = "Get instant guidance and insights.",
                color = NgaruiyasTextSecondary,
                fontSize = 11.sp
            )
        }

        Box(
            modifier = Modifier
                .size(40.dp)
                .clip(CircleShape)
                .background(NgaruiyasGreen),
            contentAlignment = Alignment.Center
        ) {

            Icon(
                imageVector = Icons.Outlined.ArrowForward,
                contentDescription = "Open AI assistant",
                tint = NgaruiyasGold
            )
        }
    }
}