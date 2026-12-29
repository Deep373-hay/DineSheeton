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
import androidx.compose.material.icons.automirrored.outlined.ListAlt
import androidx.compose.material.icons.automirrored.rounded.ListAlt
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.LocalOffer
import androidx.compose.material.icons.outlined.PersonOutline
import androidx.compose.material.icons.outlined.Restaurant
import androidx.compose.material.icons.outlined.ShoppingBasket
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.Groups
import androidx.compose.material.icons.rounded.Home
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
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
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

/**
 * Soft ambient mesh background with subtle emerald/mint/amber radial orbs
 * so frosted translucent glass cards shimmer with realistic depth.
 */
@Composable
fun GlassAmbientBackground(
    modifier: Modifier = Modifier,
    content: @Composable BoxScope.() -> Unit,
) {
    Box(
        modifier = modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    colors = listOf(
                        Color(0xFFF3FCF6),
                        Color(0xFFE9F7EF),
                        Color(0xFFF5FBF8),
                        Color(0xFFEFF5F9),
                    ),
                ),
            ),
    ) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            val w = size.width
            val h = size.height
            drawCircle(
                brush = Brush.radialGradient(
                    colors = listOf(BrandColors.MintOrb.copy(alpha = 0.55f), Color.Transparent),
                    center = Offset(w * 0.12f, h * 0.08f),
                    radius = w * 0.65f,
                ),
                radius = w * 0.65f,
                center = Offset(w * 0.12f, h * 0.08f),
            )
            drawCircle(
                brush = Brush.radialGradient(
                    colors = listOf(BrandColors.TealOrb.copy(alpha = 0.40f), Color.Transparent),
                    center = Offset(w * 0.92f, h * 0.24f),
                    radius = w * 0.58f,
                ),
                radius = w * 0.58f,
                center = Offset(w * 0.92f, h * 0.24f),
            )
            drawCircle(
                brush = Brush.radialGradient(
                    colors = listOf(BrandColors.AmberOrb.copy(alpha = 0.28f), Color.Transparent),
                    center = Offset(w * 0.18f, h * 0.72f),
                    radius = w * 0.52f,
                ),
                radius = w * 0.52f,
                center = Offset(w * 0.18f, h * 0.72f),
            )
            drawCircle(
                brush = Brush.radialGradient(
                    colors = listOf(BrandColors.GreenBright.copy(alpha = 0.16f), Color.Transparent),
                    center = Offset(w * 0.85f, h * 0.88f),
                    radius = w * 0.62f,
                ),
                radius = w * 0.62f,
                center = Offset(w * 0.85f, h * 0.88f),
            )
        }
        content()
    }
}

@Composable
fun BrandMark(size: Dp = 36.dp) {
    Image(
        painter = painterResource(id = R.drawable.app_icon_mark),
        contentDescription = "Dinecision Logo",
        contentScale = ContentScale.Crop,
        modifier = Modifier
            .size(size)
            .shadow(elevation = 4.dp, shape = RoundedCornerShape(size * 0.26f), spotColor = BrandColors.GreenPrimary.copy(alpha = 0.28f))
            .clip(RoundedCornerShape(size * 0.26f))
            .border(1.dp, Color.White.copy(alpha = 0.9f), RoundedCornerShape(size * 0.26f)),
    )
}

@Composable
fun ProfileAvatarButton(onClick: () -> Unit) {
    Box(
        modifier = Modifier
            .size(38.dp)
            .shadow(3.dp, CircleShape, spotColor = BrandColors.GreenPrimary.copy(alpha = 0.15f))
            .clip(CircleShape)
            .background(
                Brush.linearGradient(
                    listOf(Color.White.copy(alpha = 0.92f), Color(0xFFEAF7EF).copy(alpha = 0.85f)),
                ),
            )
            .border(1.dp, Color.White, CircleShape)
            .clickable(onClick = onClick),
        contentAlignment = Alignment.Center,
    ) {
        Icon(
            imageVector = Icons.Outlined.PersonOutline,
            contentDescription = "Household Profiles",
            tint = BrandColors.GreenDeep,
            modifier = Modifier.size(21.dp),
        )
    }
}

@Composable
fun DineHeader(
    title: String,
    isHomeStyle: Boolean = false,
    hasUpdateBadge: Boolean = false,
    onTeamClick: () -> Unit = {},
    onProfileClick: () -> Unit,
) {
    Surface(
        color = Color.White.copy(alpha = 0.72f),
        border = BorderStroke(0.8.dp, Color.White.copy(alpha = 0.85f)),
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 11.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween,
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                BrandMark(size = if (isHomeStyle) 36.dp else 40.dp)
                Spacer(modifier = Modifier.width(10.dp))
                if (isHomeStyle) {
                    Text(
                        text = "Dinecision",
                        fontSize = 21.sp,
                        fontWeight = FontWeight.ExtraBold,
                        color = BrandColors.GreenDeep,
                        letterSpacing = (-0.5).sp,
                    )
                } else {
                    Column {
                        Text(
                            text = "Dinecision",
                            fontSize = 11.5.sp,
                            fontWeight = FontWeight.SemiBold,
                            color = BrandColors.TextSecondary,
                            lineHeight = 13.sp,
                        )
                        Text(
                            text = title,
                            fontSize = 20.sp,
                            fontWeight = FontWeight.ExtraBold,
                            color = BrandColors.GreenDeep,
                            letterSpacing = (-0.3).sp,
                            lineHeight = 23.sp,
                        )
                    }
                }
            }
            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                // Quick Team Credits & In-App Update Glass Pill
                Box(
                    modifier = Modifier
                        .size(38.dp)
                        .shadow(2.dp, CircleShape, spotColor = BrandColors.GreenPrimary.copy(alpha = 0.14f))
                        .clip(CircleShape)
                        .background(Color.White.copy(alpha = 0.84f))
                        .border(1.dp, Color.White, CircleShape)
                        .clickable(onClick = onTeamClick),
                    contentAlignment = Alignment.Center,
                ) {
                    Icon(
                        imageVector = Icons.Rounded.Groups,
                        contentDescription = "Team & App Update",
                        tint = BrandColors.GreenPrimary,
                        modifier = Modifier.size(20.dp),
                    )
                    if (hasUpdateBadge) {
                        Box(
                            modifier = Modifier
                                .size(9.dp)
                                .align(Alignment.TopEnd)
                                .offset(x = (-5).dp, y = 5.dp)
                                .clip(CircleShape)
                                .background(BrandColors.OrangeAccent)
                                .border(1.5.dp, Color.White, CircleShape),
                        )
                    }
                }
                ProfileAvatarButton(onClick = onProfileClick)
            }
        }
    }
}

/**
 * Premium frosted glass card with specular gradient border & soft emerald-tinted shadow.
 */
@Composable
fun DineCard(
    modifier: Modifier = Modifier,
    onClick: (() -> Unit)? = null,
    cornerRadius: Dp = 18.dp,
    borderColor: Color? = null,
    contentPadding: PaddingValues = PaddingValues(16.dp),
    content: @Composable ColumnScope.() -> Unit,
) {
    val shape = RoundedCornerShape(cornerRadius)
    val glassBorder = if (borderColor != null) {
        BorderStroke(1.2.dp, borderColor)
    } else {
        BorderStroke(
            width = 1.15.dp,
            brush = Brush.linearGradient(
                colors = listOf(
                    Color.White.copy(alpha = 0.96f),
                    BrandColors.GreenBorder.copy(alpha = 0.55f),
                    Color.White.copy(alpha = 0.72f),
                ),
            ),
        )
    }

    Box(
        modifier = modifier
            .fillMaxWidth()
            .shadow(
                elevation = 7.dp,
                shape = shape,
                ambientColor = BrandColors.GreenDeep.copy(alpha = 0.08f),
                spotColor = BrandColors.GreenPrimary.copy(alpha = 0.12f),
            )
            .clip(shape)
            .background(
                Brush.verticalGradient(
                    colors = listOf(
                        Color.White.copy(alpha = 0.86f),
                        Color.White.copy(alpha = 0.74f),
                    ),
                ),
            )
            .border(glassBorder, shape)
            .then(if (onClick != null) Modifier.clickable(onClick = onClick) else Modifier),
    ) {
        Column(modifier = Modifier.padding(contentPadding), content = content)
    }
}

@Composable
fun GlossyGreenButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    height: Dp = 52.dp,
    leadingIcon: ImageVector? = null,
    trailingIcon: ImageVector? = null,
) {
    val shape = RoundedCornerShape(16.dp)
    Box(
        modifier = modifier
            .fillMaxWidth()
            .height(height)
            .shadow(
                elevation = 8.dp,
                shape = shape,
                spotColor = BrandColors.GreenPrimary.copy(alpha = 0.38f),
            )
            .clip(shape)
            .background(
                Brush.linearGradient(
                    colors = listOf(
                        BrandColors.GreenBright,
                        BrandColors.GreenPrimary,
                        BrandColors.GreenDark,
                    ),
                ),
            )
            .border(1.dp, Color.White.copy(alpha = 0.35f), shape)
            .clickable(onClick = onClick)
            .padding(horizontal = 18.dp),
        contentAlignment = Alignment.Center,
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center,
        ) {
            if (leadingIcon != null) {
                Icon(
                    imageVector = leadingIcon,
                    contentDescription = null,
                    tint = Color.White,
                    modifier = Modifier.size(19.dp),
                )
                Spacer(Modifier.width(8.dp))
            }
            Text(
                text = text,
                fontSize = 15.sp,
                fontWeight = FontWeight.Bold,
                color = Color.White,
            )
            if (trailingIcon != null) {
                Spacer(Modifier.width(8.dp))
                Icon(
                    imageVector = trailingIcon,
                    contentDescription = null,
                    tint = Color.White,
                    modifier = Modifier.size(19.dp),
                )
            }
        }
    }
}

@Composable
fun DeveloperGlassPill(
    label: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Row(
        modifier = modifier
            .shadow(3.dp, RoundedCornerShape(50), spotColor = BrandColors.GreenPrimary.copy(alpha = 0.14f))
            .clip(RoundedCornerShape(50))
            .background(
                Brush.horizontalGradient(
                    colors = listOf(
                        Color.White.copy(alpha = 0.85f),
                        BrandColors.GreenSoftBg.copy(alpha = 0.90f),
                    ),
                ),
            )
            .border(1.dp, Color.White.copy(alpha = 0.92f), RoundedCornerShape(50))
            .clickable(onClick = onClick)
            .padding(horizontal = 13.dp, vertical = 6.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Icon(
            imageVector = Icons.Rounded.AutoAwesome,
            contentDescription = null,
            tint = BrandColors.GreenPrimary,
            modifier = Modifier.size(13.dp),
        )
        Spacer(Modifier.width(6.dp))
        Text(
            text = label,
            fontSize = 11.5.sp,
            fontWeight = FontWeight.SemiBold,
            color = BrandColors.GreenDeep,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
        )
    }
}

@Composable
fun DineProgressBar(
    progress: Float,
    color: Color = BrandColors.GreenPrimary,
    trackColor: Color = BrandColors.TrackGray,
    height: Dp = 9.dp,
    modifier: Modifier = Modifier,
) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .height(height)
            .clip(RoundedCornerShape(height / 2))
            .background(trackColor.copy(alpha = 0.85f)),
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth(progress.coerceIn(0f, 1f))
                .fillMaxHeight()
                .clip(RoundedCornerShape(height / 2))
                .background(
                    Brush.horizontalGradient(
                        colors = listOf(color.copy(alpha = 0.82f), color),
                    ),
                ),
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
            .clip(RoundedCornerShape(12.dp))
            .background(BrandColors.AmberBg)
            .border(1.dp, BrandColors.AmberBorder.copy(alpha = 0.75f), RoundedCornerShape(12.dp))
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
            fontSize = 12.2.sp,
            fontWeight = FontWeight.SemiBold,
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
            .background(BrandColors.GreenSoftBg.copy(alpha = 0.92f))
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
        Canvas(modifier = Modifier.size(19.dp)) {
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
            fontWeight = FontWeight.Bold,
            color = BrandColors.TextPrimary,
        )
    }
}

/**
 * Floating frosted glass dock navigation bar!
 */
@Composable
fun DineBottomBar(
    activeTab: MainTab,
    onSelect: (MainTab) -> Unit,
) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .navigationBarsPadding()
            .padding(horizontal = 14.dp, vertical = 10.dp),
        contentAlignment = Alignment.Center,
    ) {
        val dockShape = RoundedCornerShape(28.dp)
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .height(64.dp)
                .shadow(
                    elevation = 14.dp,
                    shape = dockShape,
                    ambientColor = BrandColors.GreenDeep.copy(alpha = 0.14f),
                    spotColor = BrandColors.GreenPrimary.copy(alpha = 0.20f),
                )
                .clip(dockShape)
                .background(
                    Brush.verticalGradient(
                        colors = listOf(
                            Color.White.copy(alpha = 0.90f),
                            Color(0xFFF3FAF6).copy(alpha = 0.84f),
                        ),
                    ),
                )
                .border(
                    width = 1.2.dp,
                    brush = Brush.linearGradient(
                        colors = listOf(Color.White, BrandColors.GreenBorder.copy(alpha = 0.7f), Color.White),
                    ),
                    shape = dockShape,
                )
                .padding(horizontal = 6.dp),
            horizontalArrangement = Arrangement.SpaceEvenly,
            verticalAlignment = Alignment.CenterVertically,
        ) {
            MainTab.entries.forEach { tab ->
                val selected = tab == activeTab
                val icon: ImageVector = when (tab) {
                    MainTab.HOME -> if (selected) Icons.Rounded.Home else Icons.Outlined.Home
                    MainTab.MEALS -> if (selected) Icons.Rounded.Restaurant else Icons.Outlined.Restaurant
                    MainTab.PANTRY -> if (selected) Icons.Rounded.ShoppingBasket else Icons.Outlined.ShoppingBasket
                    MainTab.LIST -> if (selected) Icons.AutoMirrored.Rounded.ListAlt else Icons.AutoMirrored.Outlined.ListAlt
                    MainTab.DEALS -> if (selected) Icons.Rounded.LocalOffer else Icons.Outlined.LocalOffer
                }
                Box(
                    modifier = Modifier
                        .weight(1f)
                        .height(50.dp)
                        .clip(RoundedCornerShape(22.dp))
                        .background(
                            if (selected) {
                                Brush.verticalGradient(
                                    listOf(BrandColors.GreenPillBg.copy(alpha = 0.95f), BrandColors.GreenSoftBg),
                                )
                            } else {
                                Brush.verticalGradient(listOf(Color.Transparent, Color.Transparent))
                            },
                        )
                        .clickable { onSelect(tab) },
                    contentAlignment = Alignment.Center,
                ) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Icon(
                            imageVector = icon,
                            contentDescription = tab.label,
                            tint = if (selected) BrandColors.GreenPrimary else BrandColors.TextSecondary,
                            modifier = Modifier.size(21.dp),
                        )
                        Spacer(modifier = Modifier.height(1.dp))
                        Text(
                            text = tab.label,
                            fontSize = 10.5.sp,
                            fontWeight = if (selected) FontWeight.ExtraBold else FontWeight.Medium,
                            color = if (selected) BrandColors.GreenDeep else BrandColors.TextSecondary,
                        )
                    }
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
            .background(Color(0xFFEEF3EE)),
    ) {
        val w = size.width
        val h = size.height

        drawRoundRect(
            color = Color(0xFFD6F0DA),
            topLeft = Offset(w * 0.05f, h * 0.08f),
            size = Size(w * 0.24f, h * 0.28f),
            cornerRadius = CornerRadius(12f, 12f),
        )
        drawRoundRect(
            color = Color(0xFFD6F0DA),
            topLeft = Offset(w * 0.62f, h * 0.56f),
            size = Size(w * 0.32f, h * 0.32f),
            cornerRadius = CornerRadius(14f, 14f),
        )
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

        drawPath(
            Path().apply { moveTo(0f, h * 0.42f); lineTo(w, h * 0.38f) },
            color = Color.White,
            style = Stroke(width = 18f),
        )
        drawPath(
            Path().apply { moveTo(w * 0.34f, 0f); lineTo(w * 0.42f, h) },
            color = Color.White,
            style = Stroke(width = 16f),
        )
        drawPath(
            Path().apply { moveTo(w * 0.66f, 0f); lineTo(w * 0.58f, h) },
            color = Color(0xFFFDE68A).copy(alpha = 0.72f),
            style = Stroke(width = 12f),
        )

        val userOffset = Offset(w * 0.44f, h * 0.78f)
        drawCircle(color = Color(0xFF2563EB).copy(alpha = 0.18f), radius = 26f, center = userOffset)
        drawCircle(color = Color.White, radius = 11f, center = userOffset)
        drawCircle(color = Color(0xFF2563EB), radius = 7.5f, center = userOffset)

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
