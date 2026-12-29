package com.dinesheeton.app.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.dinesheeton.app.data.DineSheetonViewModel
import com.dinesheeton.app.data.MainTab
import com.dinesheeton.app.ui.components.AmberAlertBanner
import com.dinesheeton.app.ui.components.DineCard
import com.dinesheeton.app.ui.components.DineHeader
import com.dinesheeton.app.ui.components.NutritionRingStat
import com.dinesheeton.app.ui.theme.GlassTheme

@Composable
fun MealPlannerScreen(vm: DineSheetonViewModel) {
    val p = GlassTheme.palette
    val dayMeals = vm.mealsForSelectedDay
    val totalCalories = dayMeals.sumOf { it.calories }
    val totalProtein = dayMeals.sumOf { it.proteinG }
    val totalCarbs = dayMeals.sumOf { it.carbsG }
    val dayNums = listOf("29", "30", "31", "01", "02", "03")
    val dayNames = listOf("TUE", "WED", "THU", "FRI", "SAT", "SUN")

    Column(modifier = Modifier.fillMaxSize()) {
        DineHeader(
            title = "Meal planner",
            subtitle = "Week of 29 Dec",
            themeMode = vm.themeMode,
            hasUpdateBadge = vm.availableUpdate != null,
            onCycleTheme = vm::cycleThemeMode,
            onTeamClick = vm::openTeamCredits,
            onProfileClick = vm::openProfiles,
        )

        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 16.dp, vertical = 12.dp)
                .padding(bottom = 96.dp),
            verticalArrangement = Arrangement.spacedBy(13.dp),
        ) {
            // Calendar-style glass date strip (feels native, not generic pills)
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                vm.days.forEachIndexed { idx, day ->
                    val selected = vm.selectedDayIndex == day.index
                    Column(
                        modifier = Modifier
                            .weight(1f)
                            .clip(RoundedCornerShape(16.dp))
                            .background(
                                if (selected) {
                                    Brush.verticalGradient(listOf(p.accentStrong, p.accent))
                                } else {
                                    Brush.verticalGradient(listOf(p.glassFillTop, p.glassFillBottom))
                                },
                            )
                            .border(
                                1.dp,
                                if (selected) Color.White.copy(alpha = 0.35f) else p.glassBorderTop.copy(alpha = if (p.isDark) 0.25f else 0.7f),
                                RoundedCornerShape(16.dp),
                            )
                            .clickable { vm.selectDay(day.index) }
                            .padding(vertical = 10.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                    ) {
                        Text(
                            text = dayNames.getOrElse(idx) { "" },
                            fontSize = 9.5.sp,
                            fontWeight = FontWeight.Bold,
                            letterSpacing = 0.5.sp,
                            color = if (selected) p.onAccent.copy(alpha = 0.85f) else p.textSecondary,
                        )
                        Spacer(Modifier.height(3.dp))
                        Text(
                            text = dayNums.getOrElse(idx) { "" },
                            fontSize = 15.5.sp,
                            fontWeight = FontWeight.Black,
                            color = if (selected) p.onAccent else p.textPrimary,
                        )
                    }
                }
            }

            // Dietary filter chips
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .horizontalScroll(rememberScrollState()),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                vm.filterOptions.forEach { chip ->
                    val active = vm.activeFilters.contains(chip)
                    Box(
                        modifier = Modifier
                            .clip(RoundedCornerShape(50))
                            .background(if (active) p.accentSoftBg else p.glassFillBottom)
                            .border(
                                1.dp,
                                if (active) p.accentBorder else p.glassBorderTop.copy(alpha = if (p.isDark) 0.2f else 0.7f),
                                RoundedCornerShape(50),
                            )
                            .clickable { vm.toggleFilter(chip) }
                            .padding(horizontal = 13.dp, vertical = 6.dp),
                    ) {
                        Text(
                            text = chip,
                            fontSize = 11.8.sp,
                            fontWeight = if (active) FontWeight.Bold else FontWeight.Medium,
                            color = if (active) p.accentDeep else p.textSecondary,
                        )
                    }
                }
            }

            // Daily Macro Summary Bento Glass Card (3 clean radial rings)
            DineCard(cornerRadius = 22.dp, contentPadding = PaddingValues(15.dp)) {
                Text(
                    text = "DAILY NUTRITION TARGET",
                    fontSize = 10.sp,
                    fontWeight = FontWeight.Bold,
                    letterSpacing = 0.9.sp,
                    color = p.textSecondary,
                )
                Spacer(Modifier.height(12.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceEvenly,
                ) {
                    NutritionRingStat(
                        label = "Calories",
                        value = "${formatInr(totalCalories)} kcal",
                        progress = (totalCalories / 2100f).coerceIn(0f, 1f),
                        color = p.accent,
                        modifier = Modifier.weight(1f),
                    )
                    NutritionRingStat(
                        label = "Protein",
                        value = "${totalProtein} g",
                        progress = (totalProtein / 80f).coerceIn(0f, 1f),
                        color = p.ringProtein,
                        modifier = Modifier.weight(1f),
                    )
                    NutritionRingStat(
                        label = "Carbs",
                        value = "${totalCarbs} g",
                        progress = (totalCarbs / 260f).coerceIn(0f, 1f),
                        color = p.ringCarbs,
                        modifier = Modifier.weight(1f),
                    )
                }
            }

            // Editorial Meal Cards
            dayMeals.forEach { meal ->
                val missing = meal.ingredients.filter { !it.available }
                DineCard(
                    onClick = { vm.openMealDetail(meal) },
                    cornerRadius = 22.dp,
                    contentPadding = PaddingValues(11.dp),
                ) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(124.dp)
                            .clip(RoundedCornerShape(14.dp)),
                    ) {
                        Image(
                            painter = painterResource(id = meal.imageRes),
                            contentDescription = meal.title,
                            contentScale = ContentScale.Crop,
                            modifier = Modifier.fillMaxSize(),
                        )
                        Box(
                            modifier = Modifier
                                .fillMaxSize()
                                .background(
                                    Brush.verticalGradient(
                                        listOf(Color(0x18000000), Color(0x00000000), Color(0xAA08100C)),
                                    ),
                                ),
                        )
                        Row(
                            modifier = Modifier
                                .align(Alignment.TopStart)
                                .fillMaxWidth()
                                .padding(9.dp),
                            horizontalArrangement = Arrangement.SpaceBetween,
                        ) {
                            Box(
                                modifier = Modifier
                                    .clip(RoundedCornerShape(50))
                                    .background(Color(0xA60B1410))
                                    .padding(horizontal = 9.dp, vertical = 3.dp),
                            ) {
                                Text(
                                    text = "${meal.slot.uppercase()} · ${meal.time}",
                                    fontSize = 9.5.sp,
                                    fontWeight = FontWeight.Bold,
                                    letterSpacing = 0.6.sp,
                                    color = Color.White,
                                )
                            }
                            Box(
                                modifier = Modifier
                                    .clip(RoundedCornerShape(50))
                                    .background(Color(0xA60B1410))
                                    .padding(horizontal = 8.dp, vertical = 3.dp),
                            ) {
                                Text(
                                    text = "${meal.calories} kcal",
                                    fontSize = 10.sp,
                                    fontWeight = FontWeight.SemiBold,
                                    color = Color.White,
                                )
                            }
                        }
                    }

                    Spacer(Modifier.height(10.dp))
                    Column(modifier = Modifier.padding(horizontal = 4.dp)) {
                        Text(
                            text = meal.title,
                            fontSize = 16.sp,
                            fontWeight = FontWeight.ExtraBold,
                            color = p.textPrimary,
                            letterSpacing = (-0.3).sp,
                        )
                        Spacer(Modifier.height(2.dp))
                        Text(
                            text = meal.meta,
                            fontSize = 12.sp,
                            color = p.textSecondary,
                        )
                        if (missing.isNotEmpty()) {
                            Spacer(Modifier.height(9.dp))
                            val names = missing.joinToString(", ") { it.name.replace("Fresh ", "") }
                            AmberAlertBanner(
                                text = "Missing: $names — added to Bazaar List",
                                onClick = { vm.selectTab(MainTab.LIST) },
                            )
                        }
                    }
                }
            }
        }
    }
}
