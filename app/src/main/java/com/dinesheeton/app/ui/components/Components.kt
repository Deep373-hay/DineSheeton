package com.dinesheeton.app.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.ListAlt
import androidx.compose.material.icons.outlined.LocalOffer
import androidx.compose.material.icons.outlined.PersonOutline
import androidx.compose.material.icons.outlined.Restaurant
import androidx.compose.material.icons.outlined.ShoppingBasket
import androidx.compose.material.icons.rounded.Home
import androidx.compose.material.icons.rounded.ListAlt
import androidx.compose.material.icons.rounded.LocalOffer
import androidx.compose.material.icons.rounded.Restaurant
import androidx.compose.material.icons.rounded.ShoppingBasket
import androidx.compose.material.icons.rounded.VerifiedUser
import androidx.compose.material.icons.rounded.WarningAmber
import androidx.compose.material3.Icon
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.dinesheeton.app.R
import com.dinesheeton.app.data.GroceryStore
import com.dinesheeton.app.data.MainTab
import com.dinesheeton.app.ui.theme.BrandColors

@Composable
fun BrandMark(
    size: Dp = 36.dp,
    useLightBackground: Boolean = false,
) {
    if (useLightBackground) {
        Box(
            modifier = Modifier
                .size(size)
                .clip(RoundedCornerShape(10.dp))
                .background(BrandColors.GreenSoftBg)
                .border(1.dp, BrandColors.GreenBorder, RoundedCornerShape(10.dp)),
            contentAlignment = Alignment.Center,
        ) {
            Icon(
                imageVector = Icons.Rounded.Restaurant,
                contentDescription = "DineSheeton Logo",
                tint = BrandColors.GreenPrimary,
                modifier = Modifier.size(size * 0.56f),
            )
        }
    } else {
        Image(
            painter = painterResource(id = R.drawable.app_icon_mark),
            contentDescription = "DineSheeton Logo",
            contentScale = ContentScale.Crop,
            modifier = Modifier
                .size(size)
                .clip(RoundedCornerShape(10.dp)),
        )
    }
}

@Composable
fun ProfileAvatarButton(onClick: () -> Unit) {
    Box(
        modifier = Modifier
            .size(38.dp)
            .clip(CircleShape)
            .background(BrandColors.AvatarBg)
            .clickable(onClick = onClick),
        contentAlignment = Alignment.Center,
    ) {
        Icon(
            imageVector = Icons.Outlined.PersonOutline,
            contentDescription = "Household Profiles",
            tint = BrandColors.TextSecondary,
            modifier = Modifier.size(22.dp),
        )
    }
}

@Composable
fun DineHeader(
    title: String,
    isHomeStyle: Boolean = false,
    onProfileClick: () -> Unit,
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(BrandColors.SurfaceWhite)
            .padding(horizontal = 16.dp, vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween,
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            BrandMark(size = if (isHomeStyle) 32.dp else 38.dp)
            Spacer(modifier = Modifier.width(10.dp))
            if (isHomeStyle) {
                Text(
                    text = "DineSheeton",
                    fontSize = 21.sp,
                    fontWeight = FontWeight.ExtraBold,
                    color = BrandColors.GreenPrimary,
                    letterSpacing = (-0.4).sp,
                )
            } else {
                Column {
                    Text(
                        text = "DineSheeton",
                        fontSize = 12.5.sp,
                        fontWeight = FontWeight.Medium,
                        color = BrandColors.TextSecondary,
                        lineHeight = 14.sp,
                    )
                    Text(
                        text = title,
                        fontSize = 20.sp,
                        fontWeight = FontWeight.ExtraBold,
                        color = BrandColors.GreenPrimary,
                        letterSpacing = (-0.3).sp,
                        lineHeight = 23.sp,
                    )
                }
            }
        }
        ProfileAvatarButton(onClick = onProfileClick)
    }
}

@Composable
fun DineCard(
    modifier: Modifier = Modifier,
    onClick: (() -> Unit)? = null,
    cornerRadius: Dp = 16.dp,
    borderColor: Color = BrandColors.CardBorder,
    contentPadding: PaddingValues = PaddingValues(16.dp),
    content: @Composable ColumnScope.() -> Unit,
) {
    val baseMod = modifier
        .fillMaxWidth()
        .then(if (onClick != null) Modifier.clickable(onClick = onClick) else Modifier)

    Surface(
        modifier = baseMod,
        shape = RoundedCornerShape(cornerRadius),
        color = BrandColors.SurfaceWhite,
        border = BorderStroke(1.dp, borderColor),
        shadowElevation = 1.5.dp,
    ) {
        Column(modifier = Modifier.padding(contentPadding), content = content)
    }
}

@Composable
fun DineProgressBar(
    progress: Float,
    color: Color = BrandColors.GreenPrimary,
    trackColor: Color = BrandColors.TrackGray,
    height: Dp = 8.dp,
    modifier: Modifier = Modifier,
) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .height(height)
            .clip(RoundedCornerShape(height / 2))
            .background(trackColor),
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth(progress.coerceIn(0f, 1f))
                .fillMaxHeight()
                .clip(RoundedCornerShape(height / 2))
                .background(color),
        )
    }
}

@Composable
fun AmberAlertBanner(
    text: String,
    modifier: Modifier = Modifier,
    onClick: (() -> Unit)? = null,
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(10.dp))
            .background(BrandColors.AmberBg)
            .border(1.dp, BrandColors.AmberBorder, RoundedCornerShape(10.dp))
            .then(if (onClick != null) Modifier.clickable(onClick = onClick) else Modifier)
            .padding(horizontal = 11.dp, vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Icon(
            imageVector = Icons.Rounded.WarningAmber,
            contentDescription = null,
            tint = BrandColors.AmberIcon,
            modifier = Modifier.size(16.dp),
        )
        Spacer(modifier = Modifier.width(7.dp))
        Text(
            text = text,
            fontSize = 12.5.sp,
            fontWeight = FontWeight.Medium,
            color = BrandColors.AmberText,
            maxLines = 2,
            overflow = TextOverflow.Ellipsis,
        )
    }
}

@Composable
fun VerifiedGreenPill(
    text: String,
    modifier: Modifier = Modifier,
) {
    Row(
        modifier = modifier
            .clip(RoundedCornerShape(20.dp))
            .background(BrandColors.GreenSoftBg)
            .border(1.dp, BrandColors.GreenBorder, RoundedCornerShape(20.dp))
            .padding(horizontal = 9.dp, vertical = 3.5.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Icon(
            imageVector = Icons.Rounded.VerifiedUser,
            contentDescription = null,
            tint = BrandColors.GreenPrimary,
            modifier = Modifier.size(13.dp),
        )
        Spacer(modifier = Modifier.width(4.dp))
        Text(
            text = text,
            fontSize = 11.sp,
            fontWeight = FontWeight.SemiBold,
            color = BrandColors.GreenDark,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
        )
    }
}

@Composable
fun NutritionRingStat(
    label: String,
    value: String,
    progress: Float,
    color: Color,
) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Canvas(modifier = Modifier.size(18.dp)) {
            val stroke = 3.dp.toPx()
            drawArc(
                color = BrandColors.TrackGray,
                startAngle = 0f,
                sweepAngle = 360f,
                useCenter = false,
                style = Stroke(width = stroke, cap = StrokeCap.Round),
            )
            drawArc(
                color = color,
                startAngle = -90f,
                sweepAngle = 360f * progress.coerceIn(0.08f, 1f),
                useCenter = false,
                style = Stroke(width = stroke, cap = StrokeCap.Round),
            )
        }
        Spacer(modifier = Modifier.width(6.dp))
        Text(
            text = "$label: ",
            fontSize = 12.sp,
            color = BrandColors.TextSecondary,
        )
        Text(
            text = value,
            fontSize = 12.sp,
            fontWeight = FontWeight.SemiBold,
            color = BrandColors.TextPrimary,
        )
    }
}

@Composable
fun DineBottomBar(
    activeTab: MainTab,
    onSelect: (MainTab) -> Unit,
) {
    Surface(
        color = BrandColors.SurfaceWhite,
        shadowElevation = 8.dp,
        border = BorderStroke(0.8.dp, BrandColors.CardBorder),
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .navigationBarsPadding()
                .height(64.dp),
            horizontalArrangement = Arrangement.SpaceEvenly,
            verticalAlignment = Alignment.CenterVertically,
        ) {
            MainTab.entries.forEach { tab ->
                val selected = tab == activeTab
                val icon: ImageVector = when (tab) {
                    MainTab.HOME -> if (selected) Icons.Rounded.Home else Icons.Outlined.Home
                    MainTab.MEALS -> if (selected) Icons.Rounded.Restaurant else Icons.Outlined.Restaurant
                    MainTab.PANTRY -> if (selected) Icons.Rounded.ShoppingBasket else Icons.Outlined.ShoppingBasket
                    MainTab.LIST -> if (selected) Icons.Rounded.ListAlt else Icons.Outlined.ListAlt
                    MainTab.DEALS -> if (selected) Icons.Rounded.LocalOffer else Icons.Outlined.LocalOffer
                }
                Column(
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxHeight()
                        .clickable { onSelect(tab) },
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Top,
                ) {
                    Box(
                        modifier = Modifier
                            .width(42.dp)
                            .height(2.5.dp)
                            .clip(RoundedCornerShape(bottomStart = 3.dp, bottomEnd = 3.dp))
                            .background(if (selected) BrandColors.GreenPrimary else Color.Transparent),
                    )
                    Spacer(modifier = Modifier.height(9.dp))
                    Icon(
                        imageVector = icon,
                        contentDescription = tab.label,
                        tint = if (selected) BrandColors.GreenPrimary else BrandColors.TextSecondary,
                        modifier = Modifier.size(22.dp),
                    )
                    Spacer(modifier = Modifier.height(2.dp))
                    Text(
                        text = tab.label,
                        fontSize = 11.sp,
                        fontWeight = if (selected) FontWeight.Bold else FontWeight.Medium,
                        color = if (selected) BrandColors.GreenPrimary else BrandColors.TextSecondary,
                    )
                }
            }
        }
    }
}

@Composable
fun StylizedStoreMapCanvas(
    stores: List<GroceryStore>,
    selectedStoreId: String? = null,
    modifier: Modifier = Modifier,
) {
    Canvas(
        modifier = modifier
            .clip(RoundedCornerShape(14.dp))
            .background(Color(0xFFEEF2EE)),
    ) {
        val w = size.width
        val h = size.height

        // Park blocks
        drawRoundRect(
            color = Color(0xFFD9F0DC),
            topLeft = Offset(w * 0.05f, h * 0.08f),
            size = Size(w * 0.24f, h * 0.28f),
            cornerRadius = CornerRadius(12f, 12f),
        )
        drawRoundRect(
            color = Color(0xFFD9F0DC),
            topLeft = Offset(w * 0.62f, h * 0.56f),
            size = Size(w * 0.32f, h * 0.32f),
            cornerRadius = CornerRadius(14f, 14f),
        )
        // Building footprints
        drawRoundRect(
            color = Color(0xFFE2E6E2),
            topLeft = Offset(w * 0.36f, h * 0.12f),
            size = Size(w * 0.20f, h * 0.18f),
            cornerRadius = CornerRadius(8f, 8f),
        )
        drawRoundRect(
            color = Color(0xFFE2E6E2),
            topLeft = Offset(w * 0.08f, h * 0.52f),
            size = Size(w * 0.20f, h * 0.30f),
            cornerRadius = CornerRadius(8f, 8f),
        )

        // Roads
        val roadPath = Path().apply {
            moveTo(0f, h * 0.42f)
            lineTo(w, h * 0.38f)
        }
        drawPath(roadPath, color = Color.White, style = Stroke(width = 18f))

        val roadPath2 = Path().apply {
            moveTo(w * 0.34f, 0f)
            lineTo(w * 0.42f, h)
        }
        drawPath(roadPath2, color = Color.White, style = Stroke(width = 16f))

        val roadPath3 = Path().apply {
            moveTo(w * 0.66f, 0f)
            lineTo(w * 0.58f, h)
        }
        drawPath(roadPath3, color = Color(0xFFFDE68A).copy(alpha = 0.7f), style = Stroke(width = 12f))

        // User location pulsing dot
        val userOffset = Offset(w * 0.44f, h * 0.78f)
        drawCircle(color = Color(0xFF2563EB).copy(alpha = 0.18f), radius = 26f, center = userOffset)
        drawCircle(color = Color.White, radius = 11f, center = userOffset)
        drawCircle(color = Color(0xFF2563EB), radius = 7.5f, center = userOffset)

        // Store pins
        stores.forEach { store ->
            val center = Offset(w * store.mapX, h * store.mapY)
            val isSelected = store.id == selectedStoreId
            val pinColor = if (isSelected) BrandColors.OrangeAccent else BrandColors.GreenPrimary
            drawCircle(color = pinColor.copy(alpha = 0.22f), radius = if (isSelected) 24f else 18f, center = center)
            drawCircle(color = Color.White, radius = if (isSelected) 13f else 10.5f, center = center)
            drawCircle(color = pinColor, radius = if (isSelected) 9f else 7.2f, center = center)
        }
    }
}
