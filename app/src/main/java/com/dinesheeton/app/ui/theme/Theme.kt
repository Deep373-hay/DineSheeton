package com.dinesheeton.app.ui.theme

import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Typography
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.lerp
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp

enum class AppThemeMode(val label: String) {
    SYSTEM("Auto"),
    LIGHT("Light"),
    DARK("Dark"),
}

enum class AccentStyle(val label: String) {
    WALLPAPER("Phone"),
    BOTANICAL("Sage"),
    TERRACOTTA("Spice"),
    COASTAL("Ocean"),
}

@Immutable
data class GlassPalette(
    val isDark: Boolean,
    val bgTop: Color,
    val bgMid: Color,
    val bgBottom: Color,
    val orbOne: Color,
    val orbTwo: Color,
    val orbThree: Color,
    val orbFour: Color,
    val dotTint: Color,
    val glassFillTop: Color,
    val glassFillBottom: Color,
    val glassFillStrongTop: Color,
    val glassFillStrongBottom: Color,
    val glassSheen: Color,
    val glassBorderTop: Color,
    val glassBorderMid: Color,
    val glassBorderBottom: Color,
    val dockFillTop: Color,
    val dockFillBottom: Color,
    val headerFill: Color,
    val accent: Color,
    val accentStrong: Color,
    val accentDeep: Color,
    val accentSoftBg: Color,
    val accentBorder: Color,
    val onAccent: Color,
    val textPrimary: Color,
    val textSecondary: Color,
    val textMuted: Color,
    val divider: Color,
    val trackBg: Color,
    val warnBg: Color,
    val warnBorder: Color,
    val warnText: Color,
    val warnAccent: Color,
    val urgencyRed: Color,
    val dealOrange: Color,
    val ringProtein: Color,
    val ringCarbs: Color,
    val sheetBg: Color,
    val inputBg: Color,
    val mapBg: Color,
    val mapPark: Color,
    val mapBuilding: Color,
    val mapRoad: Color,
    val mapMainRoad: Color,
)

private val FallbackLightPalette = GlassPalette(
    isDark = false,
    bgTop = Color(0xFFDCEBE3),
    bgMid = Color(0xFFE5EAEF),
    bgBottom = Color(0xFFEEE8E0),
    orbOne = Color(0xFF22C55E),
    orbTwo = Color(0xFF14B8A6),
    orbThree = Color(0xFFF59E0B),
    orbFour = Color(0xFF0EA5E9),
    dotTint = Color(0xFF0F172A),
    glassFillTop = Color(0x96FFFFFF),
    glassFillBottom = Color(0x52FFFFFF),
    glassFillStrongTop = Color(0xBEFFFFFF),
    glassFillStrongBottom = Color(0x88FFFFFF),
    glassSheen = Color(0x70FFFFFF),
    glassBorderTop = Color(0xF5FFFFFF),
    glassBorderMid = Color(0x45FFFFFF),
    glassBorderBottom = Color(0x6616A34A),
    dockFillTop = Color(0xBAFFFFFF),
    dockFillBottom = Color(0x82F3FBF6),
    headerFill = Color(0x88FFFFFF),
    accent = Color(0xFF15803D),
    accentStrong = Color(0xFF16A34A),
    accentDeep = Color(0xFF0F5132),
    accentSoftBg = Color(0x80DCFCE7),
    accentBorder = Color(0x9986EFAC),
    onAccent = Color.White,
    textPrimary = Color(0xFF0B1410),
    textSecondary = Color(0xFF42544B),
    textMuted = Color(0xFF6B7F74),
    divider = Color(0x280B1410),
    trackBg = Color(0x240F172A),
    warnBg = Color(0xB8FEF3C7),
    warnBorder = Color(0x99F59E0B),
    warnText = Color(0xFF78350F),
    warnAccent = Color(0xFFD97706),
    urgencyRed = Color(0xFFDC2626),
    dealOrange = Color(0xFFC2410C),
    ringProtein = Color(0xFFE11D48),
    ringCarbs = Color(0xFFD97706),
    sheetBg = Color(0xFFF0F5F2),
    inputBg = Color(0x7AFFFFFF),
    mapBg = Color(0xFFDCE5DF),
    mapPark = Color(0xFFB8DEC0),
    mapBuilding = Color(0xFFCBD5D0),
    mapRoad = Color(0xFFF8FAF9),
    mapMainRoad = Color(0xFFFDE68A),
)

val LocalGlassPalette = staticCompositionLocalOf { FallbackLightPalette }

private fun buildPalette(
    isDark: Boolean,
    primary: Color,
    secondary: Color,
    tertiary: Color,
): GlassPalette {
    return if (isDark) {
        val baseTop = lerp(Color(0xFF050A09), primary, 0.08f)
        val baseMid = lerp(Color(0xFF070F12), secondary, 0.09f)
        val baseBot = lerp(Color(0xFF0A0D10), tertiary, 0.07f)
        GlassPalette(
            isDark = true,
            bgTop = baseTop,
            bgMid = baseMid,
            bgBottom = baseBot,
            orbOne = primary,
            orbTwo = secondary,
            orbThree = tertiary,
            orbFour = lerp(primary, secondary, 0.55f),
            dotTint = Color(0xFFFFFFFF),
            glassFillTop = lerp(Color(0xFF17211E), primary, 0.14f).copy(alpha = 0.56f),
            glassFillBottom = lerp(Color(0xFF0C1211), secondary, 0.08f).copy(alpha = 0.36f),
            glassFillStrongTop = lerp(Color(0xFF1A2622), primary, 0.14f).copy(alpha = 0.72f),
            glassFillStrongBottom = lerp(Color(0xFF0F1614), secondary, 0.08f).copy(alpha = 0.56f),
            glassSheen = Color(0x22FFFFFF),
            glassBorderTop = Color(0x46FFFFFF),
            glassBorderMid = Color(0x16FFFFFF),
            glassBorderBottom = primary.copy(alpha = 0.42f),
            dockFillTop = lerp(Color(0xFF16201D), primary, 0.16f).copy(alpha = 0.74f),
            dockFillBottom = Color(0xFF0B1110).copy(alpha = 0.64f),
            headerFill = baseTop.copy(alpha = 0.54f),
            accent = lerp(primary, Color.White, 0.20f),
            accentStrong = lerp(primary, Color.White, 0.08f),
            accentDeep = lerp(primary, Color.White, 0.48f),
            accentSoftBg = primary.copy(alpha = 0.22f),
            accentBorder = primary.copy(alpha = 0.50f),
            onAccent = Color(0xFF06110C),
            textPrimary = Color(0xFFF2F7F4),
            textSecondary = Color(0xFFADBEB5),
            textMuted = Color(0xFF778A80),
            divider = Color(0x24FFFFFF),
            trackBg = Color(0x2AFFFFFF),
            warnBg = Color(0x36F59E0B),
            warnBorder = Color(0x70FBBF24),
            warnText = Color(0xFFFDE68A),
            warnAccent = Color(0xFFFBBF24),
            urgencyRed = Color(0xFFFB7185),
            dealOrange = Color(0xFFFB923C),
            ringProtein = Color(0xFFFB7185),
            ringCarbs = Color(0xFFFBBF24),
            sheetBg = lerp(Color(0xFF0E1513), primary, 0.07f),
            inputBg = Color(0x22FFFFFF),
            mapBg = Color(0xFF101916),
            mapPark = Color(0xFF183526),
            mapBuilding = Color(0xFF1B2723),
            mapRoad = Color(0xFF2B3A34),
            mapMainRoad = Color(0xFF6B5A28),
        )
    } else {
        val baseTop = lerp(Color(0xFFDAE6E0), primary, 0.14f)
        val baseMid = lerp(Color(0xFFE3E8EC), secondary, 0.10f)
        val baseBot = lerp(Color(0xFFECE6DF), tertiary, 0.12f)
        GlassPalette(
            isDark = false,
            bgTop = baseTop,
            bgMid = baseMid,
            bgBottom = baseBot,
            orbOne = primary,
            orbTwo = secondary,
            orbThree = tertiary,
            orbFour = lerp(primary, tertiary, 0.45f),
            dotTint = Color(0xFF0B1410),
            glassFillTop = Color(0x94FFFFFF),
            glassFillBottom = Color(0x4CFFFFFF),
            glassFillStrongTop = Color(0xC2FFFFFF),
            glassFillStrongBottom = Color(0x88FFFFFF),
            glassSheen = Color(0x78FFFFFF),
            glassBorderTop = Color(0xFAFFFFFF),
            glassBorderMid = Color(0x48FFFFFF),
            glassBorderBottom = primary.copy(alpha = 0.36f),
            dockFillTop = Color(0xB8FFFFFF),
            dockFillBottom = lerp(Color(0x82FFFFFF), primary, 0.06f),
            headerFill = Color(0x6CFFFFFF),
            accent = lerp(primary, Color.Black, 0.08f),
            accentStrong = primary,
            accentDeep = lerp(primary, Color.Black, 0.34f),
            accentSoftBg = primary.copy(alpha = 0.15f),
            accentBorder = primary.copy(alpha = 0.42f),
            onAccent = Color.White,
            textPrimary = Color(0xFF0F1814),
            textSecondary = Color(0xFF42514A),
            textMuted = Color(0xFF6C7D74),
            divider = Color(0x1E0F1814),
            trackBg = Color(0x1E0F1814),
            warnBg = Color(0xBBFEF3C7),
            warnBorder = Color(0x8CF59E0B),
            warnText = Color(0xFF78350F),
            warnAccent = Color(0xFFD97706),
            urgencyRed = Color(0xFFDC2626),
            dealOrange = Color(0xFFC2410C),
            ringProtein = Color(0xFFE11D48),
            ringCarbs = Color(0xFFD97706),
            sheetBg = lerp(Color(0xFFF1F5F3), primary, 0.05f),
            inputBg = Color(0x72FFFFFF),
            mapBg = Color(0xFFD7E1DB),
            mapPark = Color(0xFFB3DCBC),
            mapBuilding = Color(0xFFC5D0CA),
            mapRoad = Color(0xFFF8FAF9),
            mapMainRoad = Color(0xFFFCD34D),
        )
    }
}

private fun buildTypography(p: GlassPalette) = Typography(
    displaySmall = TextStyle(
        fontSize = 32.sp,
        fontWeight = FontWeight.Black,
        letterSpacing = (-1.1).sp,
        color = p.textPrimary,
        fontFeatureSettings = "tnum",
    ),
    headlineLarge = TextStyle(
        fontSize = 27.sp,
        fontWeight = FontWeight.ExtraBold,
        letterSpacing = (-0.7).sp,
        color = p.textPrimary,
    ),
    headlineMedium = TextStyle(
        fontSize = 22.sp,
        fontWeight = FontWeight.Bold,
        letterSpacing = (-0.4).sp,
        color = p.textPrimary,
    ),
    titleLarge = TextStyle(
        fontSize = 18.sp,
        fontWeight = FontWeight.Bold,
        letterSpacing = (-0.3).sp,
        color = p.textPrimary,
    ),
    titleMedium = TextStyle(
        fontSize = 15.sp,
        fontWeight = FontWeight.SemiBold,
        color = p.textPrimary,
    ),
    bodyMedium = TextStyle(
        fontSize = 13.5.sp,
        fontWeight = FontWeight.Normal,
        color = p.textSecondary,
        lineHeight = 19.sp,
    ),
    bodySmall = TextStyle(
        fontSize = 12.sp,
        fontWeight = FontWeight.Normal,
        color = p.textSecondary,
    ),
    labelMedium = TextStyle(
        fontSize = 12.sp,
        fontWeight = FontWeight.SemiBold,
        color = p.textPrimary,
    ),
    labelSmall = TextStyle(
        fontSize = 10.5.sp,
        fontWeight = FontWeight.Medium,
        letterSpacing = 0.2.sp,
        color = p.textSecondary,
    ),
)

@Composable
fun DineSheetonTheme(
    themeMode: AppThemeMode = AppThemeMode.SYSTEM,
    accentStyle: AccentStyle = AccentStyle.WALLPAPER,
    content: @Composable () -> Unit,
) {
    val context = LocalContext.current
    val isDark = when (themeMode) {
        AppThemeMode.SYSTEM -> isSystemInDarkTheme()
        AppThemeMode.LIGHT -> false
        AppThemeMode.DARK -> true
    }

    val useDynamic = accentStyle == AccentStyle.WALLPAPER && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S

    val dynamicScheme = if (useDynamic) {
        if (isDark) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
    } else null

    val (primary, secondary, tertiary) = when {
        dynamicScheme != null -> Triple(
            dynamicScheme.primary,
            dynamicScheme.tertiary,
            dynamicScheme.secondary,
        )
        accentStyle == AccentStyle.TERRACOTTA -> Triple(
            Color(0xFFC2410C),
            Color(0xFF0F766E),
            Color(0xFFD97706),
        )
        accentStyle == AccentStyle.COASTAL -> Triple(
            Color(0xFF0369A1),
            Color(0xFF0D9488),
            Color(0xFFCA8A04),
        )
        else -> Triple(
            Color(0xFF15803D),
            Color(0xFF0D9488),
            Color(0xFFD97706),
        )
    }

    val glassPalette = buildPalette(
        isDark = isDark,
        primary = primary,
        secondary = secondary,
        tertiary = tertiary,
    )

    val colorScheme = if (isDark) {
        darkColorScheme(
            primary = glassPalette.accent,
            onPrimary = glassPalette.onAccent,
            primaryContainer = glassPalette.accentSoftBg,
            onPrimaryContainer = glassPalette.accentDeep,
            secondary = secondary,
            background = glassPalette.bgTop,
            onBackground = glassPalette.textPrimary,
            surface = glassPalette.sheetBg,
            onSurface = glassPalette.textPrimary,
            surfaceVariant = glassPalette.trackBg,
            onSurfaceVariant = glassPalette.textSecondary,
            outline = glassPalette.divider,
        )
    } else {
        lightColorScheme(
            primary = glassPalette.accent,
            onPrimary = glassPalette.onAccent,
            primaryContainer = glassPalette.accentSoftBg,
            onPrimaryContainer = glassPalette.accentDeep,
            secondary = secondary,
            background = glassPalette.bgTop,
            onBackground = glassPalette.textPrimary,
            surface = glassPalette.sheetBg,
            onSurface = glassPalette.textPrimary,
            surfaceVariant = glassPalette.trackBg,
            onSurfaceVariant = glassPalette.textSecondary,
            outline = glassPalette.divider,
        )
    }

    CompositionLocalProvider(LocalGlassPalette provides glassPalette) {
        MaterialTheme(
            colorScheme = colorScheme,
            typography = buildTypography(glassPalette),
            content = content,
        )
    }
}

/**
 * Convenience accessor inside @Composable scopes for the active light/dark glass palette.
 */
object GlassTheme {
    val palette: GlassPalette
        @Composable get() = LocalGlassPalette.current
}
