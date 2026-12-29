package com.dinesheeton.app.ui.screens

import androidx.compose.animation.AnimatedContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.rounded.Contrast
import androidx.compose.material.icons.rounded.DarkMode
import androidx.compose.material.icons.rounded.LightMode
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.dinesheeton.app.R
import com.dinesheeton.app.ui.components.BrandMark
import com.dinesheeton.app.ui.components.DeveloperGlassPill
import com.dinesheeton.app.ui.components.DineCard
import com.dinesheeton.app.ui.components.GlassAmbientBackground
import com.dinesheeton.app.ui.components.GlossyGreenButton
import com.dinesheeton.app.ui.theme.AppThemeMode
import com.dinesheeton.app.ui.theme.GlassTheme

private data class OnboardingSlide(
    val eyebrow: String,
    val title: String,
    val subtitle: String,
)

@Composable
fun OnboardingScreen(
    developerLabel: String,
    themeMode: AppThemeMode,
    onCycleTheme: () -> Unit,
    onDeveloperClick: () -> Unit,
    onGetStarted: () -> Unit,
    onLoginClick: () -> Unit,
) {
    val p = GlassTheme.palette
    val slides = remember {
        listOf(
            OnboardingSlide(
                eyebrow = "DAILY MEAL LOGIC",
                title = "Plan around what’s already in your kitchen",
                subtitle = "Balances family diets, allergies, and pantry expiry automatically.",
            ),
            OnboardingSlide(
                eyebrow = "SMART PANTRY",
                title = "Know what runs low before cooking starts",
                subtitle = "Spots missing dinner ingredients and turns them into a clean bazaar list.",
            ),
            OnboardingSlide(
                eyebrow = "BUDGET & SAFETY",
                title = "Spend smarter at verified local stores",
                subtitle = "Tracks your monthly rupee budget with batch and expiry details upfront.",
            ),
        )
    }

    var currentPage by remember { mutableIntStateOf(0) }
    val themeIcon = when (themeMode) {
        AppThemeMode.LIGHT -> Icons.Rounded.LightMode
        AppThemeMode.DARK -> Icons.Rounded.DarkMode
        AppThemeMode.SYSTEM -> Icons.Rounded.Contrast
    }

    GlassAmbientBackground {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .statusBarsPadding()
                .navigationBarsPadding()
                .padding(horizontal = 22.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            Spacer(modifier = Modifier.height(14.dp))

            // Clean editorial top bar with live Dark/Light demo button
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    BrandMark(size = 34.dp)
                    Spacer(Modifier.width(9.dp))
                    Text(
                        text = "Dinecision",
                        fontSize = 19.sp,
                        fontWeight = FontWeight.ExtraBold,
                        color = p.textPrimary,
                        letterSpacing = (-0.5).sp,
                    )
                }

                // Instant Light / Dark / Auto toggle chip on welcome screen
                Row(
                    modifier = Modifier
                        .clip(RoundedCornerShape(50))
                        .background(Brush.horizontalGradient(listOf(p.glassFillStrongTop, p.glassFillBottom)))
                        .border(1.dp, Brush.linearGradient(listOf(p.glassBorderTop, p.glassBorderBottom)), RoundedCornerShape(50))
                        .clickable(onClick = onCycleTheme)
                        .padding(horizontal = 11.dp, vertical = 6.dp),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Icon(themeIcon, "Theme", tint = p.accent, modifier = Modifier.size(14.dp))
                    Spacer(Modifier.width(5.dp))
                    Text(
                        text = themeMode.label,
                        fontSize = 11.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = p.textPrimary,
                    )
                }
            }

            Spacer(modifier = Modifier.weight(0.55f))

            // Editorial Photography Collage framed inside optical glass
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(276.dp)
                    .shadow(
                        elevation = if (p.isDark) 14.dp else 18.dp,
                        shape = RoundedCornerShape(28.dp),
                        spotColor = p.accent.copy(alpha = 0.25f),
                    )
                    .clip(RoundedCornerShape(28.dp))
                    .background(Brush.linearGradient(listOf(p.glassFillTop, p.glassFillBottom)))
                    .border(
                        1.3.dp,
                        Brush.linearGradient(listOf(p.glassBorderTop, p.glassBorderMid, p.glassBorderBottom)),
                        RoundedCornerShape(28.dp),
                    )
                    .padding(10.dp),
            ) {
                Image(
                    painter = painterResource(
                        id = when (currentPage) {
                            0 -> R.drawable.meal_paneer_masala
                            1 -> R.drawable.meal_dal_tadka
                            else -> R.drawable.onboarding_hero
                        },
                    ),
                    contentDescription = "Dinecision showcase",
                    contentScale = ContentScale.Crop,
                    modifier = Modifier
                        .fillMaxSize()
                        .clip(RoundedCornerShape(20.dp)),
                )

                // Dark scrim + floating translucent caption badge anchored at bottom
                Box(
                    modifier = Modifier
                        .align(Alignment.BottomStart)
                        .fillMaxWidth()
                        .padding(10.dp)
                        .clip(RoundedCornerShape(14.dp))
                        .background(Color(0xA60B1410))
                        .border(0.8.dp, Color.White.copy(alpha = 0.24f), RoundedCornerShape(14.dp))
                        .padding(horizontal = 12.dp, vertical = 9.dp),
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        Column {
                            Text(
                                text = when (currentPage) {
                                    0 -> "Paneer Butter Masala · Dinner"
                                    1 -> "Dal Tadka & Bhindi · Lunch"
                                    else -> "Household budget · ₹4,200 / ₹6k"
                                },
                                fontSize = 12.5.sp,
                                fontWeight = FontWeight.Bold,
                                color = Color.White,
                            )
                            Text(
                                text = when (currentPage) {
                                    0 -> "Nut-free · 2 items missing in pantry"
                                    1 -> "All 5 ingredients ready at home"
                                    else -> "₹1,800 remaining · 3 deals nearby"
                                },
                                fontSize = 10.5.sp,
                                color = Color.White.copy(alpha = 0.80f),
                            )
                        }
                        Box(
                            modifier = Modifier
                                .clip(RoundedCornerShape(20.dp))
                                .background(p.accent.copy(alpha = 0.90f))
                                .padding(horizontal = 8.dp, vertical = 3.dp),
                        ) {
                            Text(
                                text = when (currentPage) {
                                    0 -> "30m"
                                    1 -> "Ready"
                                    else -> "−37%"
                                },
                                fontSize = 10.5.sp,
                                fontWeight = FontWeight.Bold,
                                color = p.onAccent,
                            )
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(18.dp))

            DineCard(
                cornerRadius = 24.dp,
                contentPadding = PaddingValues(horizontal = 20.dp, vertical = 18.dp),
            ) {
                AnimatedContent(
                    targetState = slides[currentPage],
                    label = "onboarding_slide",
                ) { slide ->
                    Column(modifier = Modifier.fillMaxWidth()) {
                        Text(
                            text = slide.eyebrow,
                            fontSize = 10.5.sp,
                            fontWeight = FontWeight.Bold,
                            letterSpacing = 1.1.sp,
                            color = p.accent,
                        )
                        Spacer(modifier = Modifier.height(6.dp))
                        Text(
                            text = slide.title,
                            fontSize = 21.sp,
                            fontWeight = FontWeight.ExtraBold,
                            color = p.textPrimary,
                            letterSpacing = (-0.5).sp,
                            lineHeight = 26.sp,
                        )
                        Spacer(modifier = Modifier.height(6.dp))
                        Text(
                            text = slide.subtitle,
                            fontSize = 13.5.sp,
                            color = p.textSecondary,
                            lineHeight = 19.sp,
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.weight(0.7f))

            // Page indicator
            Row(
                horizontalArrangement = Arrangement.spacedBy(7.dp),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                slides.indices.forEach { idx ->
                    Box(
                        modifier = Modifier
                            .width(if (idx == currentPage) 26.dp else 8.dp)
                            .height(6.dp)
                            .clip(CircleShape)
                            .background(if (idx == currentPage) p.accent else p.trackBg)
                            .clickable { currentPage = idx },
                    )
                }
            }

            Spacer(modifier = Modifier.height(14.dp))

            GlossyGreenButton(
                text = if (currentPage < slides.lastIndex) "Continue" else "Open Kitchen",
                trailingIcon = Icons.AutoMirrored.Rounded.ArrowForward,
                onClick = {
                    if (currentPage < slides.lastIndex) currentPage++ else onGetStarted()
                },
                height = 54.dp,
            )

            Spacer(modifier = Modifier.height(11.dp))

            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(
                    text = "Already set up? ",
                    fontSize = 13.sp,
                    color = p.textSecondary,
                )
                Text(
                    text = "Sign in",
                    fontSize = 13.sp,
                    fontWeight = FontWeight.Bold,
                    color = p.accent,
                    modifier = Modifier.clickable(onClick = onLoginClick),
                )
            }

            Spacer(modifier = Modifier.height(12.dp))

            DeveloperGlassPill(
                label = "$developerLabel  ·  Customize",
                onClick = onDeveloperClick,
            )

            Spacer(modifier = Modifier.height(12.dp))
        }
    }
}
