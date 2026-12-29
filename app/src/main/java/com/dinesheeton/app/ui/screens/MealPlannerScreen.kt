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
import com.dinesheeton.app.ui.theme.BrandColors

@Composable
fun MealPlannerScreen(vm: DineSheetonViewModel) {
    val dayMeals = vm.mealsForSelectedDay
    val totalCalories = dayMeals.sumOf { it.calories }
    val totalProtein = dayMeals.sumOf { it.proteinG }
    val totalCarbs = dayMeals.sumOf { it.carbsG }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(BrandColors.BackgroundLight),
    ) {
        DineHeader(
            title = "Meal Planner",
            onProfileClick = vm::openProfiles,
        )

        // Day Selector Pill Row
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .background(BrandColors.SurfaceWhite)
                .horizontalScroll(rememberScrollState())
                .padding(horizontal = 16.dp, vertical = 10.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            vm.days.forEachIndexed { idx, day ->
                val selected = vm.selectedDayIndex == day.index
                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(10.dp))
                        .background(if (selected) BrandColors.GreenPrimary else Color.Transparent)
                        .clickable { vm.selectDay(day.index) }
                        .padding(horizontal = if (selected) 14.dp else 10.dp, vertical = 7.dp),
                ) {
                    Text(
                        text = day.shortLabel,
                        fontSize = 13.5.sp,
                        fontWeight = if (selected) FontWeight.Bold else FontWeight.Medium,
                        color = if (selected) Color.White else BrandColors.TextPrimary,
                    )
                }
                if (idx < vm.days.lastIndex) {
                    Text(
                        text = "•",
                        fontSize = 12.sp,
                        color = BrandColors.TextMuted,
                    )
                }
            }
        }

        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 16.dp, vertical = 12.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            // Dietary Filter Chips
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
                            .clip(RoundedCornerShape(20.dp))
                            .background(if (active) BrandColors.GreenSoftBg else BrandColors.SurfaceWhite)
                            .border(
                                1.dp,
                                if (active) BrandColors.GreenPrimary else BrandColors.CardBorder,
                                RoundedCornerShape(20.dp),
                            )
                            .clickable { vm.toggleFilter(chip) }
                            .padding(horizontal = 13.dp, vertical = 7.dp),
                    ) {
                        Text(
                            text = chip,
                            fontSize = 12.sp,
                            fontWeight = if (active) FontWeight.SemiBold else FontWeight.Medium,
                            color = if (active) BrandColors.GreenDark else BrandColors.TextPrimary,
                        )
                    }
                }
            }

            Text(
                text = "Meals of the Day",
                fontSize = 18.sp,
                fontWeight = FontWeight.ExtraBold,
                color = BrandColors.TextPrimary,
                modifier = Modifier.padding(top = 2.dp),
            )

            dayMeals.forEach { meal ->
                val missing = meal.ingredients.filter { !it.available }
                DineCard(
                    onClick = { vm.openMealDetail(meal) },
                    contentPadding = PaddingValues(13.dp),
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        Image(
                            painter = painterResource(id = meal.imageRes),
                            contentDescription = meal.title,
                            contentScale = ContentScale.Crop,
                            modifier = Modifier
                                .size(72.dp)
                                .clip(RoundedCornerShape(12.dp)),
                        )
                        Spacer(modifier = Modifier.width(12.dp))
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = "${meal.slot} • ${meal.time}",
                                fontSize = 12.sp,
                                fontWeight = FontWeight.Medium,
                                color = BrandColors.TextSecondary,
                            )
                            Spacer(modifier = Modifier.height(3.dp))
                            Text(
                                text = meal.title,
                                fontSize = 15.5.sp,
                                fontWeight = FontWeight.Bold,
                                color = BrandColors.TextPrimary,
                                lineHeight = 20.sp,
                            )
                            Spacer(modifier = Modifier.height(3.dp))
                            Text(
                                text = meal.meta,
                                fontSize = 12.sp,
                                color = BrandColors.TextSecondary,
                            )
                        }
                    }

                    if (missing.isNotEmpty()) {
                        Spacer(modifier = Modifier.height(10.dp))
                        val names = missing.joinToString(", ") {
                            it.name.replace("Fresh ", "")
                        }
                        AmberAlertBanner(
                            text = "${missing.size} Missing Ingredients: $names — Added to Shopping List",
                            onClick = { vm.selectTab(MainTab.LIST) },
                        )
                    }
                }
            }

            // Daily Nutrition Summary Card with ring indicators
            DineCard(contentPadding = PaddingValues(14.dp)) {
                Text(
                    text = "Daily Nutrition Summary",
                    fontSize = 15.sp,
                    fontWeight = FontWeight.Bold,
                    color = BrandColors.TextPrimary,
                )
                Spacer(modifier = Modifier.height(10.dp))
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .horizontalScroll(rememberScrollState()),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                ) {
                    NutritionRingStat(
                        label = "Calories",
                        value = "${formatInr(totalCalories)} kcal",
                        progress = (totalCalories / 2100f).coerceIn(0f, 1f),
                        color = BrandColors.GreenPrimary,
                    )
                    Text("|", color = BrandColors.CardBorder, fontSize = 12.sp)
                    NutritionRingStat(
                        label = "Protein",
                        value = "${totalProtein}g",
                        progress = (totalProtein / 80f).coerceIn(0f, 1f),
                        color = BrandColors.RingProtein,
                    )
                    Text("|", color = BrandColors.CardBorder, fontSize = 12.sp)
                    NutritionRingStat(
                        label = "Carbs",
                        value = "${totalCarbs}g",
                        progress = (totalCarbs / 260f).coerceIn(0f, 1f),
                        color = BrandColors.RingCarbs,
                    )
                }
            }

            Spacer(modifier = Modifier.height(8.dp))
        }
    }
}
