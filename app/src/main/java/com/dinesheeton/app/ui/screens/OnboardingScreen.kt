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
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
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
import com.dinesheeton.app.ui.theme.BrandColors

private data class OnboardingSlide(
    val title: String,
    val subtitle: String,
)

@Composable
fun OnboardingScreen(
    developerLabel: String,
    onDeveloperClick: () -> Unit,
    onGetStarted: () -> Unit,
    onLoginClick: () -> Unit,
) {
    val slides = remember {
        listOf(
            OnboardingSlide(
                title = "Smart Food & Grocery Management",
                subtitle = "Plan household meals, track pantry inventory, and shop smart within your budget.",
            ),
            OnboardingSlide(
                title = "Personalized for Every Member",
                subtitle = "Manage allergies, dietary restrictions & taste preferences across your whole family.",
            ),
            OnboardingSlide(
                title = "Verified Budget Deals Nearby",
                subtitle = "Auto-detect missing ingredients and discover safe discounted items at local kirana stores.",
            ),
        )
    }

    var currentPage by remember { mutableIntStateOf(0) }

    GlassAmbientBackground {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .statusBarsPadding()
                .navigationBarsPadding()
                .padding(horizontal = 22.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            Spacer(modifier = Modifier.height(18.dp))

            // Top Brand Logo
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.Center,
            ) {
                BrandMark(size = 38.dp)
                Spacer(modifier = Modifier.width(10.dp))
                Text(
                    text = "Dinecision",
                    fontSize = 23.sp,
                    fontWeight = FontWeight.ExtraBold,
                    color = BrandColors.GreenDeep,
                    letterSpacing = (-0.5).sp,
                )
            }

            Spacer(modifier = Modifier.weight(0.7f))

            // Floating Glass Hero Frame
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .shadow(14.dp, RoundedCornerShape(28.dp), spotColor = BrandColors.GreenPrimary.copy(alpha = 0.14f))
                    .clip(RoundedCornerShape(28.dp))
                    .background(Color.White.copy(alpha = 0.88f))
                    .border(1.2.dp, Color.White, RoundedCornerShape(28.dp))
                    .padding(10.dp),
                contentAlignment = Alignment.Center,
            ) {
                Image(
                    painter = painterResource(id = R.drawable.onboarding_hero),
                    contentDescription = "Dinecision Illustration",
                    contentScale = ContentScale.Fit,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(265.dp)
                        .clip(RoundedCornerShape(20.dp)),
                )
            }

            Spacer(modifier = Modifier.height(20.dp))

            // Translucent Glass Text Card
            DineCard(
                cornerRadius = 22.dp,
                contentPadding = PaddingValues(horizontal = 18.dp, vertical = 16.dp),
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.Center,
                ) {
                    BrandMark(size = 30.dp)
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = "Dinecision",
                        fontSize = 26.sp,
                        fontWeight = FontWeight.ExtraBold,
                        color = BrandColors.GreenPrimary,
                        letterSpacing = (-0.6).sp,
                    )
                }

                Spacer(modifier = Modifier.height(8.dp))

                AnimatedContent(
                    targetState = slides[currentPage],
                    label = "onboarding_text",
                ) { slide ->
                    Column(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalAlignment = Alignment.CenterHorizontally,
                    ) {
                        Text(
                            text = slide.title,
                            fontSize = 16.5.sp,
                            fontWeight = FontWeight.Bold,
                            color = BrandColors.TextPrimary,
                            textAlign = TextAlign.Center,
                        )
                        Spacer(modifier = Modifier.height(6.dp))
                        Text(
                            text = slide.subtitle,
                            fontSize = 13.sp,
                            color = BrandColors.TextSecondary,
                            textAlign = TextAlign.Center,
                            lineHeight = 19.sp,
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.weight(0.8f))

            GlossyGreenButton(
                text = if (currentPage == 0) "Get Started" else if (currentPage < slides.lastIndex) "Next" else "Enter Dinecision",
                trailingIcon = Icons.AutoMirrored.Rounded.ArrowForward,
                onClick = {
                    if (currentPage < slides.lastIndex) currentPage++ else onGetStarted()
                },
                height = 54.dp,
            )

            Spacer(modifier = Modifier.height(12.dp))

            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.Center,
            ) {
                Text(
                    text = "Already have an account? ",
                    fontSize = 13.5.sp,
                    color = BrandColors.TextPrimary,
                )
                Text(
                    text = "Log In",
                    fontSize = 13.5.sp,
                    fontWeight = FontWeight.Bold,
                    color = BrandColors.GreenPrimary,
                    modifier = Modifier.clickable(onClick = onLoginClick),
                )
            }

            Spacer(modifier = Modifier.height(14.dp))

            Row(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                slides.indices.forEach { idx ->
                    Box(
                        modifier = Modifier
                            .width(if (idx == currentPage) 22.dp else 8.dp)
                            .height(8.dp)
                            .clip(CircleShape)
                            .background(
                                if (idx == currentPage) BrandColors.GreenPrimary else BrandColors.GreenBorder,
                            )
                            .clickable { currentPage = idx },
                    )
                }
            }

            Spacer(modifier = Modifier.height(14.dp))

            // Tappable frosted glass "Developed by <Custom>" badge!
            DeveloperGlassPill(
                label = "$developerLabel • Tap to edit",
                onClick = onDeveloperClick,
            )

            Spacer(modifier = Modifier.height(12.dp))
        }
    }
}
