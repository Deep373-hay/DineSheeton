package com.dinesheeton.app.ui.components

import android.os.Build
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.tween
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
import androidx.compose.material.icons.outlined.*
import androidx.compose.material.icons.rounded.*
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.blur
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawWithContent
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
import com.dinesheeton.app.ui.theme.AppThemeMode
import com.dinesheeton.app.ui.theme.GlassTheme

/**
 * Rich, luminous backdrop designed specifically so frosted translucent glass cards
 * and the floating liquid-glass dock clearly refract color and light behind them.
 * Adapts dramatically between Light Mode, Dark Mode, and each phone's wallpaper accent.
 */
@Composable
fun GlassAmbientBackground(
    modifier: Modifier = Modifier,
    content: @Composable BoxScope.() -> Unit,
) {
    val p = GlassTheme.palette
    val blurModifier = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
        Modifier.blur(54.dp)
    } else {
        Modifier
    }

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(
                Brush.linearGradient(
                    colors = listOf(p.bgTop, p.bgMid, p.bgBottom),
                    start = Offset.Zero,
                    end = Offset(1000f, 2200f),
                ),
            ),
    ) {
        // Bold blurred color shapes behind the glass layer
        Canvas(
            modifier = Modifier
                .fillMaxSize()
                .then(blurModifier),
        ) {
            val w = size.width
            val h = size.height
            val alphaBoost = if (p.isDark) 0.44f else 0.50f

            // Top-left hero orb (tracks phone wallpaper primary / accent)
            drawCircle(
                brush = Brush.radialGradient(
                    colors = listOf(p.orbOne.copy(alpha = alphaBoost), Color.Transparent),
                    center = Offset(w * 0.14f, h * 0.10f),
                    radius = w * 0.58f,
                ),
                radius = w * 0.58f,
                center = Offset(w * 0.14f, h * 0.10f),
            )
            // Mid-right cool refractive orb
            drawCircle(
                brush = Brush.radialGradient(
                    colors = listOf(p.orbTwo.copy(alpha = alphaBoost * 0.88f), Color.Transparent),
                    center = Offset(w * 0.90f, h * 0.30f),
                    radius = w * 0.54f,
                ),
                radius = w * 0.54f,
                center = Offset(w * 0.90f, h * 0.30f),
            )
            // Lower-left warm culinary ember orb (amber / spice)
            drawCircle(
                brush = Brush.radialGradient(
                    colors = listOf(p.orbThree.copy(alpha = alphaBoost * 0.72f), Color.Transparent),
                    center = Offset(w * 0.12f, h * 0.66f),
                    radius = w * 0.52f,
                ),
                radius = w * 0.52f,
                center = Offset(w * 0.12f, h * 0.66f),
            )
            // Bottom-right depth orb shining straight through the floating dock
            drawCircle(
                brush = Brush.radialGradient(
                    colors = listOf(p.orbFour.copy(alpha = alphaBoost * 0.82f), Color.Transparent),
                    center = Offset(w * 0.80f, h * 0.90f),
                    radius = w * 0.56f,
                ),
                radius = w * 0.56f,
                center = Offset(w * 0.80f, h * 0.90f),
            )
        }

        // Subtle architectural micro-dot texture so frosted glass transparency reads tactile & real
        Canvas(modifier = Modifier.fillMaxSize()) {
            val step = 28.dp.toPx()
            val dotRadius = 1.dp.toPx()
            val dotColor = p.dotTint.copy(alpha = if (p.isDark) 0.045f else 0.040f)
            var y = step / 2f
            while (y < size.height) {
                var x = step / 2f
                while (x < size.width) {
                    drawCircle(color = dotColor, radius = dotRadius, center = Offset(x, y))
                    x += step
                }
                y += step
            }
        }

        content()
    }
}

@Composable
fun BrandMark(size: Dp = 36.dp) {
    val p = GlassTheme.palette
    Image(
        painter = painterResource(id = R.drawable.app_icon_mark),
        contentDescription = "Dinecision Logo",
        contentScale = ContentScale.Crop,
        modifier = Modifier
            .size(size)
            .shadow(
                elevation = 5.dp,
                shape = RoundedCornerShape(size * 0.28f),
                spotColor = p.accent.copy(alpha = 0.25f),
            )
            .clip(RoundedCornerShape(size * 0.28f))
            .border(1.dp, Color.White.copy(alpha = if (p.isDark) 0.35f else 0.9f), RoundedCornerShape(size * 0.28f)),
    )
}

@Composable
private fun GlassCircleButton(
    onClick: () -> Unit,
    contentDescription: String,
    icon: ImageVector,
    tint: Color,
    hasBadge: Boolean = false,
) {
    val p = GlassTheme.palette
    Box(
        modifier = Modifier
            .size(36.dp)
            .shadow(
                elevation = if (p.isDark) 2.dp else 4.dp,
                shape = CircleShape,
                spotColor = p.accent.copy(alpha = 0.16f),
            )
            .clip(CircleShape)
            .background(
                Brush.linearGradient(listOf(p.glassFillStrongTop, p.glassFillBottom)),
            )
            .border(
                width = 1.dp,
                brush = Brush.linearGradient(listOf(p.glassBorderTop, p.glassBorderBottom)),
                shape = CircleShape,
            )
            .clickable(onClick = onClick),
        contentAlignment = Alignment.Center,
    ) {
        Icon(
            imageVector = icon,
            contentDescription = contentDescription,
            tint = tint,
            modifier = Modifier.size(18.dp),
        )
        if (hasBadge) {
            Box(
                modifier = Modifier
                    .size(8.dp)
                    .align(Alignment.TopEnd)
                    .offset(x = (-5).dp, y = 5.dp)
                    .clip(CircleShape)
                    .background(p.dealOrange)
                    .border(1.2.dp, p.sheetBg, CircleShape),
            )
        }
    }
}

@Composable
fun DineHeader(
    title: String,
    subtitle: String? = null,
    isHomeStyle: Boolean = false,
    themeMode: AppThemeMode = AppThemeMode.SYSTEM,
    hasUpdateBadge: Boolean = false,
    onCycleTheme: () -> Unit = {},
    onTeamClick: () -> Unit = {},
    onProfileClick: () -> Unit,
) {
    val p = GlassTheme.palette
    val themeIcon = when (themeMode) {
        AppThemeMode.LIGHT -> Icons.Rounded.LightMode
        AppThemeMode.DARK -> Icons.Rounded.DarkMode
        AppThemeMode.SYSTEM -> Icons.Rounded.Contrast
    }

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .background(p.headerFill)
            .drawWithContent {
                drawContent()
                drawLine(
                    color = p.glassBorderTop.copy(alpha = if (p.isDark) 0.18f else 0.72f),
                    start = Offset(0f, size.height - 1f),
                    end = Offset(size.width, size.height - 1f),
                    strokeWidth = 1.dp.toPx(),
                )
            }
            .padding(horizontal = 16.dp, vertical = 10.dp),
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween,
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                BrandMark(size = if (isHomeStyle) 34.dp else 36.dp)
                Spacer(modifier = Modifier.width(10.dp))
                Column {
                    Text(
                        text = if (isHomeStyle) "Dinecision" else (subtitle ?: "Dinecision"),
                        fontSize = if (isHomeStyle) 19.sp else 11.sp,
                        fontWeight = if (isHomeStyle) FontWeight.ExtraBold else FontWeight.SemiBold,
                        color = if (isHomeStyle) p.textPrimary else p.textSecondary,
                        letterSpacing = if (isHomeStyle) (-0.5).sp else 0.4.sp,
                        lineHeight = if (isHomeStyle) 22.sp else 13.sp,
                    )
                    if (!isHomeStyle) {
                        Text(
                            text = title,
                            fontSize = 18.5.sp,
                            fontWeight = FontWeight.ExtraBold,
                            color = p.textPrimary,
                            letterSpacing = (-0.4).sp,
                            lineHeight = 22.sp,
                        )
                    } else if (subtitle != null) {
                        Text(
                            text = subtitle,
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Medium,
                            color = p.textSecondary,
                            lineHeight = 13.sp,
                        )
                    }
                }
            }

            Row(horizontalArrangement = Arrangement.spacedBy(7.dp), verticalAlignment = Alignment.CenterVertically) {
                // One-tap Light/Dark/Auto switcher for live presentations!
                GlassCircleButton(
                    onClick = onCycleTheme,
                    contentDescription = "Switch Theme (${themeMode.label})",
                    icon = themeIcon,
                    tint = p.accent,
                )
                GlassCircleButton(
                    onClick = onTeamClick,
                    contentDescription = "Team & Appearance",
                    icon = Icons.Rounded.Groups,
                    tint = p.textPrimary,
                    hasBadge = hasUpdateBadge,
                )
                GlassCircleButton(
                    onClick = onProfileClick,
                    contentDescription = "Household Profiles",
                    icon = Icons.Outlined.PersonOutline,
                    tint = p.textPrimary,
                )
            }
        }
    }
}

/**
 * Unmistakable optical frosted glass card with:
 * - true translucent diagonal gradient body (lets vibrant blurred backdrop show through)
 * - upper curved-glass sheen reflection
 * - diagonal optical refraction border (bright top-left rim, accent-tinted bottom-right rim)
 */
@Composable
fun DineCard(
    modifier: Modifier = Modifier,
    onClick: (() -> Unit)? = null,
    cornerRadius: Dp = 20.dp,
    strong: Boolean = false,
    borderColor: Color? = null,
    contentPadding: PaddingValues = PaddingValues(15.dp),
    content: @Composable ColumnScope.() -> Unit,
) {
    val p = GlassTheme.palette
    val shape = RoundedCornerShape(cornerRadius)
    val fillColors = if (strong) {
        listOf(p.glassFillStrongTop, p.glassFillStrongBottom)
    } else {
        listOf(p.glassFillTop, p.glassFillBottom)
    }

    val glassBorder = if (borderColor != null) {
        BorderStroke(1.3.dp, borderColor)
    } else {
        BorderStroke(
            width = 1.2.dp,
            brush = Brush.linearGradient(
                colors = listOf(p.glassBorderTop, p.glassBorderMid, p.glassBorderBottom),
                start = Offset.Zero,
                end = Offset(600f, 600f),
            ),
        )
    }

    Box(
        modifier = modifier
            .fillMaxWidth()
            .shadow(
                elevation = if (p.isDark) 6.dp else 9.dp,
                shape = shape,
                ambientColor = Color.Black.copy(alpha = if (p.isDark) 0.45f else 0.08f),
                spotColor = p.accent.copy(alpha = if (p.isDark) 0.22f else 0.14f),
            )
            .clip(shape)
            .background(
                Brush.linearGradient(
                    colors = fillColors,
                    start = Offset.Zero,
                    end = Offset(800f, 900f),
                ),
            )
            .drawWithContent {
                // Optical top-edge specular sheen simulating curved glass pane
                drawRect(
                    brush = Brush.verticalGradient(
                        colors = listOf(p.glassSheen, Color.Transparent),
                        startY = 0f,
                        endY = size.height * 0.36f,
                    ),
                )
                drawContent()
            }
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
    val p = GlassTheme.palette
    val shape = RoundedCornerShape(16.dp)
    Box(
        modifier = modifier
            .fillMaxWidth()
            .height(height)
            .shadow(
                elevation = 8.dp,
                shape = shape,
                spotColor = p.accent.copy(alpha = 0.40f),
            )
            .clip(shape)
            .background(
                Brush.linearGradient(
                    colors = listOf(p.accentStrong, p.accent),
                ),
            )
            .drawWithContent {
                drawRect(
                    brush = Brush.verticalGradient(
                        colors = listOf(Color.White.copy(alpha = 0.24f), Color.Transparent),
                        startY = 0f,
                        endY = size.height * 0.48f,
                    ),
                )
                drawContent()
            }
            .border(1.dp, Color.White.copy(alpha = if (p.isDark) 0.25f else 0.42f), shape)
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
                Icon(leadingIcon, null, tint = p.onAccent, modifier = Modifier.size(19.dp))
                Spacer(Modifier.width(8.dp))
            }
            Text(
                text = text,
                fontSize = 14.8.sp,
                fontWeight = FontWeight.Bold,
                color = p.onAccent,
            )
            if (trailingIcon != null) {
                Spacer(Modifier.width(8.dp))
                Icon(trailingIcon, null, tint = p.onAccent, modifier = Modifier.size(19.dp))
            }
        }
    }
}

/**
 * Refined, human-crafted developer credit chip (no generic AI sparkle icon!).
 */
@Composable
fun DeveloperGlassPill(
    label: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val p = GlassTheme.palette
    Row(
        modifier = modifier
            .clip(RoundedCornerShape(50))
            .background(Brush.horizontalGradient(listOf(p.glassFillStrongTop, p.glassFillBottom)))
            .border(
                1.dp,
                Brush.linearGradient(listOf(p.glassBorderTop, p.glassBorderBottom)),
                RoundedCornerShape(50),
            )
            .clickable(onClick = onClick)
            .padding(horizontal = 13.dp, vertical = 6.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Box(
            modifier = Modifier
                .size(7.dp)
                .clip(CircleShape)
                .background(p.accent),
        )
        Spacer(Modifier.width(7.dp))
        Text(
            text = label,
            fontSize = 11.5.sp,
            fontWeight = FontWeight.SemiBold,
            color = p.textPrimary,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
        )
    }
}

@Composable
fun SpendArcGauge(
    progress: Float,
    centerTop: String,
    centerBottom: String,
    modifier: Modifier = Modifier,
) {
    val p = GlassTheme.palette
    val track = p.trackBg
    val arcStart = if (progress > 0.88f) p.dealOrange else p.accentStrong
    val arcEnd = if (progress > 0.88f) p.urgencyRed else p.accent

    Box(modifier = modifier.size(104.dp), contentAlignment = Alignment.Center) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            val strokeWidth = 10.dp.toPx()
            val inset = strokeWidth / 2f + 2.dp.toPx()
            val arcSize = Size(size.width - inset * 2, size.height - inset * 2)
            drawArc(
                color = track,
                startAngle = 140f,
                sweepAngle = 260f,
                useCenter = false,
                topLeft = Offset(inset, inset),
                size = arcSize,
                style = Stroke(width = strokeWidth, cap = StrokeCap.Round),
            )
            drawArc(
                brush = Brush.sweepGradient(listOf(arcStart, arcEnd, arcStart)),
                startAngle = 140f,
                sweepAngle = 260f * progress.coerceIn(0.03f, 1f),
                useCenter = false,
                topLeft = Offset(inset, inset),
                size = arcSize,
                style = Stroke(width = strokeWidth, cap = StrokeCap.Round),
            )
        }
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Text(
                text = centerTop,
                fontSize = 19.sp,
                fontWeight = FontWeight.Black,
                color = p.textPrimary,
                letterSpacing = (-0.5).sp,
            )
            Text(
                text = centerBottom,
                fontSize = 10.sp,
                fontWeight = FontWeight.Medium,
                color = p.textSecondary,
            )
        }
    }
}

@Composable
fun DineProgressBar(
    progress: Float,
    color: Color? = null,
    trackColor: Color? = null,
    height: Dp = 7.dp,
    modifier: Modifier = Modifier,
) {
    val p = GlassTheme.palette
    val active = color ?: p.accent
    val track = trackColor ?: p.trackBg
    Box(
        modifier = modifier
            .fillMaxWidth()
            .height(height)
            .clip(RoundedCornerShape(height / 2))
            .background(track),
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth(progress.coerceIn(0f, 1f))
                .fillMaxHeight()
                .clip(RoundedCornerShape(height / 2))
                .background(Brush.horizontalGradient(listOf(active.copy(alpha = 0.78f), active))),
        )
    }
}

@Composable
fun AmberAlertBanner(
    text: String,
    modifier: Modifier = Modifier,
    onClick: (() -> Unit)? = null,
) {
    val p = GlassTheme.palette
    Row(
        modifier = modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(12.dp))
            .background(p.warnBg)
            .border(1.dp, p.warnBorder, RoundedCornerShape(12.dp))
            .then(if (onClick != null) Modifier.clickable(onClick = onClick) else Modifier)
            .padding(horizontal = 11.dp, vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Box(
            modifier = Modifier
                .size(7.dp)
                .clip(CircleShape)
                .background(p.warnAccent),
        )
        Spacer(modifier = Modifier.width(8.dp))
        Text(
            text = text,
            fontSize = 12.sp,
            fontWeight = FontWeight.SemiBold,
            color = p.warnText,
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
    val p = GlassTheme.palette
    Row(
        modifier = modifier
            .clip(RoundedCornerShape(20.dp))
            .background(p.accentSoftBg)
            .border(1.dp, p.accentBorder, RoundedCornerShape(20.dp))
            .padding(horizontal = 9.dp, vertical = 3.5.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Icon(
            imageVector = Icons.Rounded.VerifiedUser,
            contentDescription = null,
            tint = p.accent,
            modifier = Modifier.size(12.5.dp),
        )
        Spacer(modifier = Modifier.width(4.dp))
        Text(
            text = text,
            fontSize = 10.8.sp,
            fontWeight = FontWeight.SemiBold,
            color = p.accentDeep,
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
    modifier: Modifier = Modifier,
) {
    val p = GlassTheme.palette
    Column(modifier = modifier, horizontalAlignment = Alignment.CenterHorizontally) {
        Box(modifier = Modifier.size(46.dp), contentAlignment = Alignment.Center) {
            Canvas(modifier = Modifier.fillMaxSize()) {
                val stroke = 4.5.dp.toPx()
                drawArc(
                    color = p.trackBg,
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
            Text(
                text = "${(progress * 100).toInt()}%",
                fontSize = 10.sp,
                fontWeight = FontWeight.Bold,
                color = p.textPrimary,
            )
        }
        Spacer(Modifier.height(5.dp))
        Text(text = value, fontSize = 12.5.sp, fontWeight = FontWeight.Bold, color = p.textPrimary)
        Text(text = label, fontSize = 10.5.sp, color = p.textSecondary)
    }
}

/**
 * Floating Liquid-Glass Dock Bar with specular rim and live color tint adaptation.
 */
@Composable
fun DineBottomBar(
    activeTab: MainTab,
    onSelect: (MainTab) -> Unit,
) {
    val p = GlassTheme.palette
    val dockShape = RoundedCornerShape(30.dp)

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .navigationBarsPadding()
            .padding(horizontal = 14.dp, vertical = 10.dp),
        contentAlignment = Alignment.Center,
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .height(66.dp)
                .shadow(
                    elevation = if (p.isDark) 14.dp else 16.dp,
                    shape = dockShape,
                    ambientColor = Color.Black.copy(alpha = if (p.isDark) 0.55f else 0.14f),
                    spotColor = p.accent.copy(alpha = 0.25f),
                )
                .clip(dockShape)
                .background(Brush.verticalGradient(listOf(p.dockFillTop, p.dockFillBottom)))
                .drawWithContent {
                    drawRect(
                        brush = Brush.verticalGradient(
                            colors = listOf(p.glassSheen, Color.Transparent),
                            startY = 0f,
                            endY = size.height * 0.42f,
                        ),
                    )
                    drawContent()
                }
                .border(
                    width = 1.25.dp,
                    brush = Brush.linearGradient(
                        listOf(p.glassBorderTop, p.glassBorderMid, p.glassBorderBottom),
                    ),
                    shape = dockShape,
                )
                .padding(horizontal = 6.dp),
            horizontalArrangement = Arrangement.SpaceEvenly,
            verticalAlignment = Alignment.CenterVertically,
        ) {
            MainTab.entries.forEach { tab ->
                val selected = tab == activeTab
                val bgTint by animateColorAsState(
                    targetValue = if (selected) p.accentSoftBg else Color.Transparent,
                    animationSpec = tween(220),
                    label = "dock_pill",
                )
                val fgTint by animateColorAsState(
                    targetValue = if (selected) p.accentDeep else p.textSecondary,
                    animationSpec = tween(220),
                    label = "dock_fg",
                )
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
                        .clip(RoundedCornerShape(23.dp))
                        .background(bgTint)
                        .then(
                            if (selected) Modifier.border(0.9.dp, p.accentBorder, RoundedCornerShape(23.dp))
                            else Modifier,
                        )
                        .clickable { onSelect(tab) },
                    contentAlignment = Alignment.Center,
                ) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Icon(
                            imageVector = icon,
                            contentDescription = tab.label,
                            tint = if (selected) p.accent else fgTint,
                            modifier = Modifier.size(20.dp),
                        )
                        Spacer(modifier = Modifier.height(1.dp))
                        Text(
                            text = tab.label,
                            fontSize = 10.sp,
                            fontWeight = if (selected) FontWeight.Bold else FontWeight.Medium,
                            color = fgTint,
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
    val p = GlassTheme.palette
    Canvas(
        modifier = modifier
            .clip(RoundedCornerShape(14.dp))
            .background(p.mapBg),
    ) {
        val w = size.width
        val h = size.height

        drawRoundRect(
            color = p.mapPark,
            topLeft = Offset(w * 0.05f, h * 0.08f),
            size = Size(w * 0.24f, h * 0.28f),
            cornerRadius = CornerRadius(12f, 12f),
        )
        drawRoundRect(
            color = p.mapPark,
            topLeft = Offset(w * 0.62f, h * 0.56f),
            size = Size(w * 0.32f, h * 0.32f),
            cornerRadius = CornerRadius(14f, 14f),
        )
        drawRoundRect(
            color = p.mapBuilding,
            topLeft = Offset(w * 0.36f, h * 0.12f),
            size = Size(w * 0.20f, h * 0.18f),
            cornerRadius = CornerRadius(8f, 8f),
        )
        drawRoundRect(
            color = p.mapBuilding,
            topLeft = Offset(w * 0.08f, h * 0.52f),
            size = Size(w * 0.20f, h * 0.30f),
            cornerRadius = CornerRadius(8f, 8f),
        )

        drawPath(
            Path().apply { moveTo(0f, h * 0.42f); lineTo(w, h * 0.38f) },
            color = p.mapRoad,
            style = Stroke(width = 18f),
        )
        drawPath(
            Path().apply { moveTo(w * 0.34f, 0f); lineTo(w * 0.42f, h) },
            color = p.mapRoad,
            style = Stroke(width = 16f),
        )
        drawPath(
            Path().apply { moveTo(w * 0.66f, 0f); lineTo(w * 0.58f, h) },
            color = p.mapMainRoad.copy(alpha = 0.78f),
            style = Stroke(width = 12f),
        )

        val userOffset = Offset(w * 0.44f, h * 0.78f)
        drawCircle(color = Color(0xFF3B82F6).copy(alpha = 0.22f), radius = 26f, center = userOffset)
        drawCircle(color = Color.White, radius = 11f, center = userOffset)
        drawCircle(color = Color(0xFF2563EB), radius = 7.5f, center = userOffset)

        stores.forEach { store ->
            val center = Offset(w * store.mapX, h * store.mapY)
            val isSelected = store.id == selectedStoreId
            val pinColor = if (isSelected) p.dealOrange else p.accentStrong
            drawCircle(color = pinColor.copy(alpha = 0.26f), radius = if (isSelected) 24f else 18f, center = center)
            drawCircle(color = if (p.isDark) Color(0xFF0F172A) else Color.White, radius = if (isSelected) 13f else 10.5f, center = center)
            drawCircle(color = pinColor, radius = if (isSelected) 9f else 7.2f, center = center)
        }
    }
}
