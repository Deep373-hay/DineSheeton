package com.dinesheeton.app.ui.screens

import androidx.compose.animation.AnimatedContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.ArrowForward
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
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
import com.dinesheeton.app.ui.theme.BrandColors

private data class OnboardingSlide(
    val title: String,
    val subtitle: String,
)

@Composable
fun OnboardingScreen(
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

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    colors = listOf(Color.White, Color(0xFFF6FBF8), Color.White),
                ),
            )
            .statusBarsPadding()
            .navigationBarsPadding()
            .padding(horizontal = 24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Spacer(modifier = Modifier.height(22.dp))

        // Top Brand Logo
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center,
        ) {
            BrandMark(size = 30.dp)
            Spacer(modifier = Modifier.width(8.dp))
            Text(
                text = "DineSheeton",
                fontSize = 22.sp,
                fontWeight = FontWeight.ExtraBold,
                color = BrandColors.GreenPrimary,
                letterSpacing = (-0.4).sp,
            )
        }

        Spacer(modifier = Modifier.weight(0.9f))

        // Center Illustration matching mockup
        Image(
            painter = painterResource(id = R.drawable.onboarding_hero),
            contentDescription = "DineSheeton Illustration",
            contentScale = ContentScale.Fit,
            modifier = Modifier
                .fillMaxWidth()
                .height(290.dp)
                .clip(RoundedCornerShape(24.dp)),
        )

        Spacer(modifier = Modifier.height(26.dp))

        // Brand headline matching mockup
        Row(verticalAlignment = Alignment.CenterVertically) {
            BrandMark(size = 34.dp)
            Spacer(modifier = Modifier.width(10.dp))
            Text(
                text = "DineSheeton",
                fontSize = 31.sp,
                fontWeight = FontWeight.ExtraBold,
                color = BrandColors.GreenPrimary,
                letterSpacing = (-0.7).sp,
            )
        }

        Spacer(modifier = Modifier.height(10.dp))

        AnimatedContent(
            targetState = slides[currentPage],
            label = "onboarding_text",
        ) { slide ->
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text(
                    text = slide.title,
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = BrandColors.TextPrimary,
                    textAlign = TextAlign.Center,
                )
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = slide.subtitle,
                    fontSize = 14.sp,
                    color = BrandColors.TextSecondary,
                    textAlign = TextAlign.Center,
                    lineHeight = 20.sp,
                    modifier = Modifier.padding(horizontal = 8.dp),
                )
            }
        }

        Spacer(modifier = Modifier.weight(1f))

        // Action Bottom Block
        Button(
            onClick = {
                if (currentPage < slides.lastIndex) {
                    currentPage++
                } else {
                    onGetStarted()
                }
            },
            modifier = Modifier
                .fillMaxWidth()
                .height(54.dp),
            shape = RoundedCornerShape(14.dp),
            colors = ButtonDefaults.buttonColors(containerColor = BrandColors.GreenPrimary),
            elevation = ButtonDefaults.buttonElevation(defaultElevation = 2.dp),
        ) {
            Box(modifier = Modifier.fillMaxWidth()) {
                Text(
                    text = if (currentPage == 0) "Get Started" else if (currentPage < slides.lastIndex) "Next" else "Enter DineSheeton",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.White,
                    modifier = Modifier.align(Alignment.Center),
                )
                Icon(
                    imageVector = Icons.Rounded.ArrowForward,
                    contentDescription = null,
                    tint = Color.White,
                    modifier = Modifier
                        .size(20.dp)
                        .align(Alignment.CenterEnd),
                )
            }
        }

        Spacer(modifier = Modifier.height(14.dp))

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

        Spacer(modifier = Modifier.height(18.dp))

        // Interactive pagination dots
        Row(
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            slides.indices.forEach { idx ->
                Box(
                    modifier = Modifier
                        .size(if (idx == currentPage) 9.dp else 7.dp)
                        .clip(CircleShape)
                        .background(
                            if (idx == currentPage) BrandColors.GreenPrimary else BrandColors.CardBorder,
                        )
                        .clickable { currentPage = idx },
                )
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = "Made for smart Indian households • DineSheeton",
            fontSize = 12.sp,
            color = BrandColors.TextMuted,
            textAlign = TextAlign.Center,
        )

        Spacer(modifier = Modifier.height(18.dp))
    }
}
