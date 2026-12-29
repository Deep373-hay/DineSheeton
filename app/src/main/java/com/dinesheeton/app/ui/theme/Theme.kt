package com.dinesheeton.app.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Typography
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp

object BrandColors {
    val GreenPrimary = Color(0xFF16A34A)
    val GreenDark = Color(0xFF15803D)
    val GreenSoftBg = Color(0xFFECFDF3)
    val GreenPillBg = Color(0xFFDCFCE7)
    val GreenBorder = Color(0xFFBBF7D0)

    val AmberBg = Color(0xFFFFFBEB)
    val AmberBorder = Color(0xFFFDE68A)
    val AmberText = Color(0xFF92400E)
    val AmberIcon = Color(0xFFF59E0B)

    val PeachBg = Color(0xFFFFF7ED)
    val PeachBorder = Color(0xFFFED7AA)
    val PeachText = Color(0xFF9A3412)

    val OrangeAccent = Color(0xFFEA580C)
    val RingProtein = Color(0xFFEF4444)
    val RingCarbs = Color(0xFFF59E0B)

    val SurfaceWhite = Color(0xFFFFFFFF)
    val BackgroundLight = Color(0xFFF8FAFC)
    val CardBorder = Color(0xFFE5E7EB)
    val DividerLight = Color(0xFFF1F5F9)
    val ChipInactiveBg = Color(0xFFFFFFFF)

    val TextPrimary = Color(0xFF111827)
    val TextSecondary = Color(0xFF6B7280)
    val TextMuted = Color(0xFF9CA3AF)
    val TrackGray = Color(0xFFE5E7EB)
    val AvatarBg = Color(0xFFF1F5F9)
}

private val LightColorScheme = lightColorScheme(
    primary = BrandColors.GreenPrimary,
    onPrimary = Color.White,
    primaryContainer = BrandColors.GreenPillBg,
    onPrimaryContainer = BrandColors.GreenDark,
    secondary = BrandColors.GreenDark,
    onSecondary = Color.White,
    background = BrandColors.BackgroundLight,
    onBackground = BrandColors.TextPrimary,
    surface = BrandColors.SurfaceWhite,
    onSurface = BrandColors.TextPrimary,
    surfaceVariant = BrandColors.AvatarBg,
    onSurfaceVariant = BrandColors.TextSecondary,
    outline = BrandColors.CardBorder,
)

private val DineTypography = Typography(
    headlineLarge = TextStyle(
        fontSize = 28.sp,
        fontWeight = FontWeight.ExtraBold,
        letterSpacing = (-0.5).sp,
        color = BrandColors.TextPrimary,
    ),
    headlineMedium = TextStyle(
        fontSize = 22.sp,
        fontWeight = FontWeight.Bold,
        letterSpacing = (-0.3).sp,
        color = BrandColors.TextPrimary,
    ),
    titleLarge = TextStyle(
        fontSize = 18.sp,
        fontWeight = FontWeight.Bold,
        color = BrandColors.TextPrimary,
    ),
    titleMedium = TextStyle(
        fontSize = 15.sp,
        fontWeight = FontWeight.SemiBold,
        color = BrandColors.TextPrimary,
    ),
    bodyMedium = TextStyle(
        fontSize = 13.5.sp,
        fontWeight = FontWeight.Normal,
        color = BrandColors.TextSecondary,
        lineHeight = 19.sp,
    ),
    bodySmall = TextStyle(
        fontSize = 12.sp,
        fontWeight = FontWeight.Normal,
        color = BrandColors.TextSecondary,
    ),
    labelMedium = TextStyle(
        fontSize = 12.sp,
        fontWeight = FontWeight.Medium,
        color = BrandColors.TextPrimary,
    ),
    labelSmall = TextStyle(
        fontSize = 11.sp,
        fontWeight = FontWeight.Medium,
        color = BrandColors.TextSecondary,
    ),
)

@Composable
fun DineSheetonTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = LightColorScheme,
        typography = DineTypography,
        content = content,
    )
}
