package com.dinesheeton.app.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.ArrowForward
import androidx.compose.material.icons.rounded.Edit
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.dinesheeton.app.data.DineSheetonViewModel
import com.dinesheeton.app.ui.components.DineCard
import com.dinesheeton.app.ui.components.DineHeader
import com.dinesheeton.app.ui.components.DineProgressBar
import com.dinesheeton.app.ui.components.StylizedStoreMapCanvas
import com.dinesheeton.app.ui.components.VerifiedGreenPill
import com.dinesheeton.app.ui.theme.BrandColors

@Composable
fun BudgetDealsScreen(vm: DineSheetonViewModel) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(BrandColors.BackgroundLight),
    ) {
        DineHeader(
            title = "Budget & Deals",
            onProfileClick = vm::openProfiles,
        )

        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 16.dp, vertical = 12.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            // Monthly Grocery Budget Card
            DineCard(onClick = vm::openBudgetDialog) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Text(
                        text = "Monthly Grocery Budget",
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold,
                        color = BrandColors.TextPrimary,
                    )
                    Icon(
                        imageVector = Icons.Rounded.Edit,
                        contentDescription = "Edit Budget",
                        tint = BrandColors.TextMuted,
                        modifier = Modifier.size(17.dp),
                    )
                }
                Spacer(modifier = Modifier.height(10.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.Bottom,
                ) {
                    Row(verticalAlignment = Alignment.Bottom) {
                        Text(
                            text = "₹${formatInr(vm.monthlySpent)}",
                            fontSize = 16.5.sp,
                            fontWeight = FontWeight.ExtraBold,
                            color = BrandColors.TextPrimary,
                        )
                        Text(
                            text = " of ₹${formatInr(vm.monthlyBudget)} spent",
                            fontSize = 14.sp,
                            color = BrandColors.TextSecondary,
                        )
                    }
                    Text(
                        text = "₹${formatInr(vm.budgetRemaining)} remaining",
                        fontSize = 12.5.sp,
                        color = BrandColors.TextSecondary,
                        fontWeight = FontWeight.Medium,
                    )
                }
                Spacer(modifier = Modifier.height(9.dp))
                DineProgressBar(
                    progress = vm.budgetRatio,
                    color = if (vm.budgetRatio > 0.9f) BrandColors.OrangeAccent else BrandColors.GreenPrimary,
                    height = 9.dp,
                )
                Spacer(modifier = Modifier.height(10.dp))
                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(6.dp))
                        .background(BrandColors.GreenSoftBg)
                        .padding(horizontal = 9.dp, vertical = 4.dp),
                ) {
                    val status = if (vm.budgetRatio <= 0.85f) "On track" else "Approaching limit"
                    Text(
                        text = "$status • ${vm.budgetPercent}% of budget used",
                        fontSize = 12.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = BrandColors.GreenDark,
                    )
                }
            }

            // Section Header
            Column(modifier = Modifier.padding(top = 4.dp)) {
                Text(
                    text = "Verified Discounted Products Nearby",
                    fontSize = 17.5.sp,
                    fontWeight = FontWeight.ExtraBold,
                    color = BrandColors.TextPrimary,
                )
                Spacer(modifier = Modifier.height(6.dp))
                VerifiedGreenPill(text = "Verified Fresh & Safe")
            }

            // Verified Deal Cards
            vm.deals.forEach { deal ->
                DineCard(
                    contentPadding = PaddingValues(13.dp),
                    onClick = { vm.openDealDetail(deal) },
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        Image(
                            painter = painterResource(id = deal.imageRes),
                            contentDescription = deal.productName,
                            contentScale = ContentScale.Crop,
                            modifier = Modifier
                                .size(64.dp)
                                .clip(RoundedCornerShape(12.dp))
                                .background(Color.White)
                                .border(1.dp, BrandColors.DividerLight, RoundedCornerShape(12.dp)),
                        )
                        Spacer(modifier = Modifier.width(12.dp))
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = deal.productName,
                                fontSize = 15.sp,
                                fontWeight = FontWeight.Bold,
                                color = BrandColors.TextPrimary,
                            )
                            Spacer(modifier = Modifier.height(3.dp))
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Text(
                                    text = "₹${deal.price}",
                                    fontSize = 15.sp,
                                    fontWeight = FontWeight.ExtraBold,
                                    color = BrandColors.TextPrimary,
                                )
                                Spacer(modifier = Modifier.width(6.dp))
                                Text(
                                    text = "₹${deal.originalPrice}",
                                    fontSize = 13.sp,
                                    color = BrandColors.TextMuted,
                                    textDecoration = TextDecoration.LineThrough,
                                )
                                Text(
                                    text = " • ${deal.savingsLabel}",
                                    fontSize = 12.5.sp,
                                    fontWeight = FontWeight.SemiBold,
                                    color = BrandColors.OrangeAccent,
                                )
                            }
                            Spacer(modifier = Modifier.height(6.dp))
                            VerifiedGreenPill(text = deal.badgeText)
                            Spacer(modifier = Modifier.height(5.dp))
                            Text(
                                text = "${deal.storeName} • ${deal.distanceLabel}",
                                fontSize = 12.sp,
                                color = BrandColors.TextSecondary,
                            )
                        }
                    }
                }
            }

            // Bottom Map Peek Card matching mockup
            DineCard(
                contentPadding = PaddingValues(10.dp),
                onClick = vm::openNearbyStores,
            ) {
                StylizedStoreMapCanvas(
                    stores = vm.stores,
                    selectedStoreId = vm.stores.first().id,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(82.dp),
                )
                Spacer(modifier = Modifier.height(8.dp))
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 4.dp, vertical = 2.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Column {
                        Text(
                            text = "Gupta Kirana Store (320m away) •",
                            fontSize = 13.sp,
                            fontWeight = FontWeight.Bold,
                            color = BrandColors.TextPrimary,
                        )
                        Text(
                            text = "Deals active now",
                            fontSize = 12.sp,
                            color = BrandColors.TextSecondary,
                        )
                    }
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier.clickable(onClick = vm::openNearbyStores),
                    ) {
                        Text(
                            text = "Explore Stores",
                            fontSize = 13.sp,
                            fontWeight = FontWeight.Bold,
                            color = BrandColors.GreenPrimary,
                        )
                        Spacer(modifier = Modifier.width(3.dp))
                        Icon(
                            imageVector = Icons.Rounded.ArrowForward,
                            contentDescription = null,
                            tint = BrandColors.GreenPrimary,
                            modifier = Modifier.size(16.dp),
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(10.dp))
        }
    }
}
