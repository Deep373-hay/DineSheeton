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
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.CalendarToday
import androidx.compose.material.icons.outlined.ListAlt
import androidx.compose.material.icons.outlined.LocationOn
import androidx.compose.material.icons.outlined.QrCodeScanner
import androidx.compose.material.icons.rounded.ArrowForward
import androidx.compose.material.icons.rounded.WarningAmber
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.dinesheeton.app.data.DineSheetonViewModel
import com.dinesheeton.app.data.MainTab
import com.dinesheeton.app.ui.components.AmberAlertBanner
import com.dinesheeton.app.ui.components.DineCard
import com.dinesheeton.app.ui.components.DineHeader
import com.dinesheeton.app.ui.components.DineProgressBar
import com.dinesheeton.app.ui.theme.BrandColors

@Composable
fun HomeScreen(vm: DineSheetonViewModel) {
    val dinner = vm.meals.firstOrNull { it.dayIndex == 0 && it.slot == "Dinner" }
    val missingCount = vm.mealMissingNames.size

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(BrandColors.BackgroundLight),
    ) {
        DineHeader(
            title = "DineSheeton",
            isHomeStyle = true,
            onProfileClick = vm::openProfiles,
        )

        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 16.dp, vertical = 14.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp),
        ) {
            // Greeting block
            Column {
                Text(
                    text = "Good Evening, Priya 👋",
                    fontSize = 23.sp,
                    fontWeight = FontWeight.ExtraBold,
                    color = BrandColors.TextPrimary,
                    letterSpacing = (-0.4).sp,
                )
                Spacer(modifier = Modifier.height(2.dp))
                Text(
                    text = "Household Profile • ${vm.members.size} Members",
                    fontSize = 14.sp,
                    color = BrandColors.TextSecondary,
                    modifier = Modifier.clickable(onClick = vm::openProfiles),
                )
            }

            // Monthly Budget Status Card
            DineCard(onClick = { vm.selectTab(MainTab.DEALS) }) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Text(
                        text = "Monthly Budget Status",
                        fontSize = 15.5.sp,
                        fontWeight = FontWeight.Bold,
                        color = BrandColors.TextPrimary,
                    )
                    Icon(
                        imageVector = Icons.Rounded.ArrowForward,
                        contentDescription = null,
                        tint = BrandColors.TextMuted,
                        modifier = Modifier.size(18.dp),
                    )
                }
                Spacer(modifier = Modifier.height(10.dp))
                Text(
                    text = "Spent: ₹${formatInr(vm.monthlySpent)} / ₹${formatInr(vm.monthlyBudget)}",
                    fontSize = 16.5.sp,
                    fontWeight = FontWeight.ExtraBold,
                    color = BrandColors.TextPrimary,
                )
                Spacer(modifier = Modifier.height(10.dp))
                DineProgressBar(progress = vm.budgetRatio, height = 9.dp)
                Spacer(modifier = Modifier.height(10.dp))
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(
                        text = "Pantry: ${vm.totalPantryCount} Items • ${vm.expiringSoonCount} Expiring Soon ",
                        fontSize = 13.sp,
                        color = BrandColors.TextSecondary,
                    )
                    Icon(
                        imageVector = Icons.Rounded.WarningAmber,
                        contentDescription = null,
                        tint = BrandColors.AmberIcon,
                        modifier = Modifier.size(15.dp),
                    )
                }
            }

            // Today's Meal Plan Card
            if (dinner != null) {
                DineCard(onClick = { vm.selectTab(MainTab.MEALS) }) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        Text(
                            text = "Today’s Meal Plan",
                            fontSize = 15.5.sp,
                            fontWeight = FontWeight.Bold,
                            color = BrandColors.TextPrimary,
                        )
                        Icon(
                            imageVector = Icons.Rounded.ArrowForward,
                            contentDescription = null,
                            tint = BrandColors.TextMuted,
                            modifier = Modifier.size(18.dp),
                        )
                    }
                    Spacer(modifier = Modifier.height(10.dp))
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = "Dinner: ${dinner.title}",
                                fontSize = 15.5.sp,
                                fontWeight = FontWeight.Bold,
                                color = BrandColors.TextPrimary,
                                lineHeight = 20.sp,
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = "Nut-Free • Veg • 30 mins",
                                fontSize = 12.5.sp,
                                color = BrandColors.TextSecondary,
                            )
                        }
                        Spacer(modifier = Modifier.width(12.dp))
                        Image(
                            painter = painterResource(id = dinner.imageRes),
                            contentDescription = dinner.title,
                            contentScale = ContentScale.Crop,
                            modifier = Modifier
                                .size(68.dp)
                                .clip(RoundedCornerShape(12.dp)),
                        )
                    }
                    if (missingCount > 0) {
                        Spacer(modifier = Modifier.height(12.dp))
                        AmberAlertBanner(
                            text = "$missingCount missing ingredients — View List",
                            onClick = { vm.selectTab(MainTab.LIST) },
                        )
                    }
                }
            }

            // 2x2 Quick Action Buttons
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                ) {
                    QuickActionButton(
                        icon = Icons.Outlined.QrCodeScanner,
                        label = "Scan / Add Item",
                        modifier = Modifier.weight(1f),
                        onClick = { vm.openAddItem(scanner = true) },
                    )
                    QuickActionButton(
                        icon = Icons.Outlined.ListAlt,
                        label = "Smart List",
                        modifier = Modifier.weight(1f),
                        onClick = { vm.selectTab(MainTab.LIST) },
                    )
                }
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                ) {
                    QuickActionButton(
                        icon = Icons.Outlined.LocationOn,
                        label = "Nearby Stores",
                        modifier = Modifier.weight(1f),
                        onClick = vm::openNearbyStores,
                    )
                    QuickActionButton(
                        icon = Icons.Outlined.CalendarToday,
                        label = "Weekly Menu",
                        modifier = Modifier.weight(1f),
                        onClick = { vm.selectTab(MainTab.MEALS) },
                    )
                }
            }

            // Budget Deals Near You horizontal rail
            Text(
                text = "Budget Deals Near You",
                fontSize = 17.sp,
                fontWeight = FontWeight.Bold,
                color = BrandColors.TextPrimary,
                modifier = Modifier.padding(top = 4.dp),
            )

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .horizontalScroll(rememberScrollState()),
                horizontalArrangement = Arrangement.spacedBy(12.dp),
            ) {
                vm.deals.take(4).forEach { deal ->
                    DineCard(
                        modifier = Modifier.width(268.dp),
                        contentPadding = PaddingValues(12.dp),
                        onClick = { vm.openDealDetail(deal) },
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Image(
                                painter = painterResource(id = deal.imageRes),
                                contentDescription = deal.productName,
                                contentScale = ContentScale.Crop,
                                modifier = Modifier
                                    .size(52.dp)
                                    .clip(RoundedCornerShape(10.dp))
                                    .background(Color.White)
                                    .border(1.dp, BrandColors.DividerLight, RoundedCornerShape(10.dp)),
                            )
                            Spacer(modifier = Modifier.width(11.dp))
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = "${deal.productName} — ₹${deal.price}",
                                    fontSize = 13.5.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = BrandColors.TextPrimary,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis,
                                )
                                Spacer(modifier = Modifier.height(3.dp))
                                Text(
                                    text = "(was ₹${deal.originalPrice}) • ${deal.savingsLabel} • ${deal.shelfLifeLabel}",
                                    fontSize = 11.5.sp,
                                    color = BrandColors.TextSecondary,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis,
                                )
                            }
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(6.dp))
        }
    }
}

@Composable
private fun QuickActionButton(
    icon: ImageVector,
    label: String,
    modifier: Modifier = Modifier,
    onClick: () -> Unit,
) {
    DineCard(
        modifier = modifier,
        cornerRadius = 14.dp,
        contentPadding = PaddingValues(horizontal = 12.dp, vertical = 12.dp),
        onClick = onClick,
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Box(
                modifier = Modifier
                    .size(34.dp)
                    .clip(RoundedCornerShape(9.dp))
                    .background(BrandColors.GreenSoftBg),
                contentAlignment = Alignment.Center,
            ) {
                Icon(
                    imageVector = icon,
                    contentDescription = label,
                    tint = BrandColors.GreenPrimary,
                    modifier = Modifier.size(19.dp),
                )
            }
            Spacer(modifier = Modifier.width(9.dp))
            Text(
                text = label,
                fontSize = 13.sp,
                fontWeight = FontWeight.SemiBold,
                color = BrandColors.TextPrimary,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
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
