package com.dinesheeton.app.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.ListAlt
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.automirrored.rounded.KeyboardArrowRight
import androidx.compose.material.icons.outlined.CalendarToday
import androidx.compose.material.icons.outlined.LocationOn
import androidx.compose.material.icons.outlined.QrCodeScanner
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.dinesheeton.app.BuildConfig
import com.dinesheeton.app.data.DineSheetonViewModel
import com.dinesheeton.app.data.MainTab
import com.dinesheeton.app.ui.components.DineCard
import com.dinesheeton.app.ui.components.DineHeader
import com.dinesheeton.app.ui.components.SpendArcGauge
import com.dinesheeton.app.ui.theme.GlassTheme

@Composable
fun HomeScreen(vm: DineSheetonViewModel) {
    val p = GlassTheme.palette
    val dinner = vm.meals.firstOrNull { it.dayIndex == 0 && it.slot == "Dinner" }
    val missingCount = vm.mealMissingNames.size

    Column(modifier = Modifier.fillMaxSize()) {
        DineHeader(
            title = "Dinecision",
            subtitle = "Home kitchen",
            isHomeStyle = true,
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
                .padding(horizontal = 16.dp, vertical = 14.dp)
                .padding(bottom = 96.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp),
        ) {
            // Crisp editorial heading — no generic AI greeting emojis
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.Bottom,
            ) {
                Column {
                    Text(
                        text = "TUESDAY, 29 DEC",
                        fontSize = 10.5.sp,
                        fontWeight = FontWeight.Bold,
                        letterSpacing = 1.1.sp,
                        color = p.accent,
                    )
                    Spacer(Modifier.height(2.dp))
                    Text(
                        text = "Evening plan",
                        fontSize = 27.sp,
                        fontWeight = FontWeight.ExtraBold,
                        color = p.textPrimary,
                        letterSpacing = (-0.8).sp,
                    )
                }

                // Tappable household pill
                Row(
                    modifier = Modifier
                        .clip(RoundedCornerShape(50))
                        .background(p.accentSoftBg)
                        .border(0.9.dp, p.accentBorder, RoundedCornerShape(50))
                        .clickable(onClick = vm::openProfiles)
                        .padding(horizontal = 10.dp, vertical = 5.dp),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Box(
                        modifier = Modifier
                            .size(6.dp)
                            .clip(CircleShape)
                            .background(p.accent),
                    )
                    Spacer(Modifier.width(5.dp))
                    Text(
                        text = "${vm.members.size} profiles",
                        fontSize = 11.5.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = p.accentDeep,
                    )
                }
            }

            // Asymmetric Bento Grid: Budget Arc Gauge (left 62%) + Pantry/Expiry Stack (right 38%)
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(11.dp),
            ) {
                DineCard(
                    modifier = Modifier
                        .weight(1.55f)
                        .height(164.dp),
                    cornerRadius = 22.dp,
                    contentPadding = PaddingValues(14.dp),
                    onClick = { vm.selectTab(MainTab.DEALS) },
                ) {
                    Text(
                        text = "MONTHLY BUDGET",
                        fontSize = 10.sp,
                        fontWeight = FontWeight.Bold,
                        letterSpacing = 0.8.sp,
                        color = p.textSecondary,
                    )
                    Spacer(Modifier.weight(1f))
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween,
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = "₹${formatInr(vm.monthlySpent)}",
                                fontSize = 22.sp,
                                fontWeight = FontWeight.Black,
                                color = p.textPrimary,
                                letterSpacing = (-0.6).sp,
                            )
                            Text(
                                text = "of ₹${formatInr(vm.monthlyBudget)}",
                                fontSize = 12.sp,
                                color = p.textSecondary,
                            )
                            Spacer(Modifier.height(10.dp))
                            Text(
                                text = "₹${formatInr(vm.budgetRemaining)} left",
                                fontSize = 11.5.sp,
                                fontWeight = FontWeight.Bold,
                                color = p.accentDeep,
                            )
                        }
                        SpendArcGauge(
                            progress = vm.budgetRatio,
                            centerTop = "${vm.budgetPercent}%",
                            centerBottom = "used",
                            modifier = Modifier.size(86.dp),
                        )
                    }
                    Spacer(Modifier.weight(0.5f))
                }

                Column(
                    modifier = Modifier
                        .weight(1f)
                        .height(164.dp),
                    verticalArrangement = Arrangement.spacedBy(11.dp),
                ) {
                    DineCard(
                        modifier = Modifier
                            .fillMaxWidth()
                            .weight(1f),
                        cornerRadius = 20.dp,
                        contentPadding = PaddingValues(horizontal = 13.dp, vertical = 10.dp),
                        onClick = { vm.selectTab(MainTab.PANTRY) },
                    ) {
                        Text(
                            text = "PANTRY",
                            fontSize = 9.5.sp,
                            fontWeight = FontWeight.Bold,
                            letterSpacing = 0.8.sp,
                            color = p.textSecondary,
                        )
                        Spacer(Modifier.weight(1f))
                        Text(
                            text = "${vm.totalPantryCount}",
                            fontSize = 24.sp,
                            fontWeight = FontWeight.Black,
                            color = p.textPrimary,
                            lineHeight = 26.sp,
                        )
                        Text(
                            text = "items stocked",
                            fontSize = 10.5.sp,
                            color = p.textSecondary,
                        )
                    }

                    DineCard(
                        modifier = Modifier
                            .fillMaxWidth()
                            .weight(1f),
                        cornerRadius = 20.dp,
                        borderColor = if (vm.expiringSoonCount > 0) p.warnBorder else null,
                        contentPadding = PaddingValues(horizontal = 13.dp, vertical = 10.dp),
                        onClick = {
                            vm.selectTab(MainTab.PANTRY)
                        },
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Box(
                                modifier = Modifier
                                    .size(6.dp)
                                    .clip(CircleShape)
                                    .background(p.warnAccent),
                            )
                            Spacer(Modifier.width(5.dp))
                            Text(
                                text = "EXPIRING",
                                fontSize = 9.5.sp,
                                fontWeight = FontWeight.Bold,
                                letterSpacing = 0.8.sp,
                                color = p.warnText,
                            )
                        }
                        Spacer(Modifier.weight(1f))
                        Text(
                            text = "${vm.expiringSoonCount}",
                            fontSize = 24.sp,
                            fontWeight = FontWeight.Black,
                            color = p.warnAccent,
                            lineHeight = 26.sp,
                        )
                        Text(
                            text = "within 48 hrs",
                            fontSize = 10.5.sp,
                            color = p.textSecondary,
                        )
                    }
                }
            }

            // Full-bleed Photography Dinner Spotlight with floating frosted glass caption
            if (dinner != null) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(198.dp)
                        .shadow(
                            elevation = if (p.isDark) 10.dp else 12.dp,
                            shape = RoundedCornerShape(24.dp),
                            spotColor = p.accent.copy(alpha = 0.18f),
                        )
                        .clip(RoundedCornerShape(24.dp))
                        .border(
                            1.2.dp,
                            Brush.linearGradient(listOf(p.glassBorderTop, p.glassBorderBottom)),
                            RoundedCornerShape(24.dp),
                        )
                        .clickable { vm.selectTab(MainTab.MEALS) },
                ) {
                    Image(
                        painter = painterResource(id = dinner.imageRes),
                        contentDescription = dinner.title,
                        contentScale = ContentScale.Crop,
                        modifier = Modifier.fillMaxSize(),
                    )
                    // Soft editorial vignette
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .background(
                                Brush.verticalGradient(
                                    colors = listOf(Color(0x28000000), Color(0x00000000), Color(0xCC060E0B)),
                                ),
                            ),
                    )
                    // Top floating tag pills
                    Row(
                        modifier = Modifier
                            .align(Alignment.TopStart)
                            .fillMaxWidth()
                            .padding(12.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                    ) {
                        Box(
                            modifier = Modifier
                                .clip(RoundedCornerShape(50))
                                .background(Color(0x9E0B1410))
                                .border(0.8.dp, Color.White.copy(alpha = 0.30f), RoundedCornerShape(50))
                                .padding(horizontal = 10.dp, vertical = 4.dp),
                        ) {
                            Text(
                                text = "TONIGHT · ${dinner.time}",
                                fontSize = 10.sp,
                                fontWeight = FontWeight.Bold,
                                letterSpacing = 0.7.sp,
                                color = Color.White,
                            )
                        }
                        if (missingCount > 0) {
                            Box(
                                modifier = Modifier
                                    .clip(RoundedCornerShape(50))
                                    .background(Color(0xD9D97706))
                                    .clickable { vm.selectTab(MainTab.LIST) }
                                    .padding(horizontal = 10.dp, vertical = 4.dp),
                            ) {
                                Text(
                                    text = "$missingCount missing",
                                    fontSize = 10.5.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = Color.White,
                                )
                            }
                        }
                    }

                    // Bottom frosted caption pane
                    Column(
                        modifier = Modifier
                            .align(Alignment.BottomStart)
                            .fillMaxWidth()
                            .padding(horizontal = 14.dp, vertical = 13.dp),
                    ) {
                        Text(
                            text = dinner.title,
                            fontSize = 19.sp,
                            fontWeight = FontWeight.ExtraBold,
                            color = Color.White,
                            letterSpacing = (-0.4).sp,
                        )
                        Spacer(Modifier.height(3.dp))
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically,
                        ) {
                            Text(
                                text = "Nut-Free · Veg · ${dinner.calories} kcal · 30 min",
                                fontSize = 12.sp,
                                color = Color.White.copy(alpha = 0.85f),
                            )
                            Icon(
                                imageVector = Icons.AutoMirrored.Rounded.ArrowForward,
                                contentDescription = null,
                                tint = Color.White,
                                modifier = Modifier.size(18.dp),
                            )
                        }
                    }
                }
            }

            // Compact 4-column tactile glass quick actions
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp),
            ) {
                QuickTile(Icons.Outlined.QrCodeScanner, "Scan", Modifier.weight(1f)) { vm.openAddItem(scanner = true) }
                QuickTile(Icons.AutoMirrored.Outlined.ListAlt, "List", Modifier.weight(1f)) { vm.selectTab(MainTab.LIST) }
                QuickTile(Icons.Outlined.LocationOn, "Stores", Modifier.weight(1f), vm::openNearbyStores)
                QuickTile(Icons.Outlined.CalendarToday, "Week", Modifier.weight(1f)) { vm.selectTab(MainTab.MEALS) }
            }

            // Deals rail header
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 2.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Text(
                    text = "Nearby offers",
                    fontSize = 17.sp,
                    fontWeight = FontWeight.ExtraBold,
                    color = p.textPrimary,
                    letterSpacing = (-0.3).sp,
                )
                Text(
                    text = "See all",
                    fontSize = 12.5.sp,
                    fontWeight = FontWeight.Bold,
                    color = p.accent,
                    modifier = Modifier.clickable { vm.selectTab(MainTab.DEALS) },
                )
            }

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .horizontalScroll(rememberScrollState()),
                horizontalArrangement = Arrangement.spacedBy(11.dp),
            ) {
                vm.deals.take(4).forEach { deal ->
                    DineCard(
                        modifier = Modifier.width(214.dp),
                        cornerRadius = 18.dp,
                        contentPadding = PaddingValues(11.dp),
                        onClick = { vm.openDealDetail(deal) },
                    ) {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(92.dp)
                                .clip(RoundedCornerShape(12.dp))
                                .background(Color.White),
                        ) {
                            Image(
                                painter = painterResource(id = deal.imageRes),
                                contentDescription = deal.productName,
                                contentScale = ContentScale.Crop,
                                modifier = Modifier.fillMaxSize(),
                            )
                            Box(
                                modifier = Modifier
                                    .align(Alignment.TopStart)
                                    .padding(7.dp)
                                    .clip(RoundedCornerShape(8.dp))
                                    .background(p.dealOrange)
                                    .padding(horizontal = 7.dp, vertical = 2.5.dp),
                            ) {
                                Text(
                                    text = deal.savingsLabel.replace("Save ", "−"),
                                    fontSize = 10.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = Color.White,
                                )
                            }
                        }
                        Spacer(Modifier.height(9.dp))
                        Text(
                            text = deal.productName,
                            fontSize = 13.sp,
                            fontWeight = FontWeight.Bold,
                            color = p.textPrimary,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis,
                        )
                        Spacer(Modifier.height(2.dp))
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text(
                                text = "₹${deal.price}",
                                fontSize = 14.5.sp,
                                fontWeight = FontWeight.Black,
                                color = p.textPrimary,
                            )
                            Spacer(Modifier.width(5.dp))
                            Text(
                                text = "₹${deal.originalPrice}",
                                fontSize = 11.5.sp,
                                color = p.textMuted,
                                textDecoration = TextDecoration.LineThrough,
                            )
                        }
                        Text(
                            text = "${deal.storeName} · ${deal.distanceLabel}",
                            fontSize = 10.5.sp,
                            color = p.textSecondary,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis,
                        )
                    }
                }
            }

            // Understated indie-app footer credit (NO sparkle icon!)
            DineCard(
                cornerRadius = 16.dp,
                contentPadding = PaddingValues(horizontal = 14.dp, vertical = 12.dp),
                onClick = vm::openTeamCredits,
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = vm.developerCreditLabel,
                            fontSize = 12.8.sp,
                            fontWeight = FontWeight.Bold,
                            color = p.textPrimary,
                        )
                        Text(
                            text = "v${BuildConfig.VERSION_NAME} · ${vm.accentStyle.label} glass · ${vm.themeMode.label}",
                            fontSize = 11.sp,
                            color = p.textSecondary,
                        )
                    }
                    Icon(
                        imageVector = Icons.AutoMirrored.Rounded.KeyboardArrowRight,
                        contentDescription = null,
                        tint = p.textSecondary,
                        modifier = Modifier.size(20.dp),
                    )
                }
            }
        }
    }
}

@Composable
private fun QuickTile(
    icon: ImageVector,
    label: String,
    modifier: Modifier = Modifier,
    onClick: () -> Unit,
) {
    val p = GlassTheme.palette
    DineCard(
        modifier = modifier,
        cornerRadius = 18.dp,
        contentPadding = PaddingValues(vertical = 12.dp, horizontal = 4.dp),
        onClick = onClick,
    ) {
        Column(
            modifier = Modifier.fillMaxWidth(),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            Box(
                modifier = Modifier
                    .size(36.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .background(p.accentSoftBg)
                    .border(0.8.dp, p.accentBorder, RoundedCornerShape(12.dp)),
                contentAlignment = Alignment.Center,
            ) {
                Icon(
                    imageVector = icon,
                    contentDescription = label,
                    tint = p.accent,
                    modifier = Modifier.size(18.dp),
                )
            }
            Spacer(Modifier.height(6.dp))
            Text(
                text = label,
                fontSize = 11.5.sp,
                fontWeight = FontWeight.SemiBold,
                color = p.textPrimary,
                maxLines = 1,
            )
        }
    }
}

fun formatInr(amount: Int): String {
    val s = amount.toString()
    if (s.length <= 3) return s
    val last3 = s.takeLast(3)
    var rest = s.dropLast(3)
    val parts = mutableListOf<String>()
    while (rest.length > 2) {
        parts.add(0, rest.takeLast(2))
        rest = rest.dropLast(2)
    }
    if (rest.isNotEmpty()) parts.add(0, rest)
    return (parts + last3).joinToString(",")
}
