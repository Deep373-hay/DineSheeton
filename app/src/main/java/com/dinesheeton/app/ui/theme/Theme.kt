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
    val GreenBright = Color(0xFF22C55E)
    val GreenPrimary = Color(0xFF16A34A)
    val GreenDark = Color(0xFF15803D)
    val GreenDeep = Color(0xFF166534)
    val GreenSoftBg = Color(0xFFECFDF3)
    val GreenPillBg = Color(0xFFD9FBE6)
    val GreenBorder = Color(0xFFBBF7D0)

    val TealOrb = Color(0xFF99F6E4)
    val MintOrb = Color(0xFFBBF7D0)
    val AmberOrb = Color(0xFFFEF08A)

    val AmberBg = Color(0xCCFFFBEB)
    val AmberBorder = Color(0xFFFCD34D)
    val AmberText = Color(0xFF92400E)
    val AmberIcon = Color(0xFFF59E0B)

    val PeachBg = Color(0xCCFFF7ED)
    val PeachBorder = Color(0xFFFDBA74)
    val PeachText = Color(0xFF9A3412)

    val OrangeAccent = Color(0xFFEA580C)
    val RingProtein = Color(0xFFEF4444)
    val RingCarbs = Color(0xFFF59E0B)

    val SurfaceWhite = Color(0xFFFFFFFF)
    val GlassWhite = Color(0xCCFFFFFF)
    val GlassWhiteStrong = Color(0xE8FFFFFF)
    val GlassStrokeTop = Color(0xF5FFFFFF)
    val GlassStrokeBottom = Color(0x88BBF7D0)
    val BackgroundLight = Color(0xFFF1F9F4)
    val CardBorder = Color(0xFFDCEBE2)
    val DividerLight = Color(0xFFE7F0EA)
    val ChipInactiveBg = Color(0xB8FFFFFF)

    val TextPrimary = Color(0xFF0F172A)
    val TextSecondary = Color(0xFF526273)
    val TextMuted = Color(0xFF8C9AA8)
    val TrackGray = Color(0xFFE2ECE6)
    val AvatarBg = Color(0xE0EEF6F1)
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
