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
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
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
import com.dinesheeton.app.ui.components.SpendArcGauge
import com.dinesheeton.app.ui.components.StylizedStoreMapCanvas
import com.dinesheeton.app.ui.components.VerifiedGreenPill
import com.dinesheeton.app.ui.theme.GlassTheme

@Composable
fun BudgetDealsScreen(vm: DineSheetonViewModel) {
    val p = GlassTheme.palette

    Column(modifier = Modifier.fillMaxSize()) {
        DineHeader(
            title = "Budget & offers",
            subtitle = "Verified local markdowns",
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
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            // Hero budget card with SpendArcGauge
            DineCard(cornerRadius = 22.dp, onClick = vm::openBudgetDialog, contentPadding = PaddingValues(16.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween,
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text(
                                text = "DECEMBER BUDGET",
                                fontSize = 10.sp,
                                fontWeight = FontWeight.Bold,
                                letterSpacing = 0.9.sp,
                                color = p.textSecondary,
                            )
                            Spacer(Modifier.width(6.dp))
                            Icon(Icons.Rounded.Edit, "Edit", tint = p.accent, modifier = Modifier.size(13.dp))
                        }
                        Spacer(Modifier.height(6.dp))
                        Text(
                            text = "₹${formatInr(vm.budgetRemaining)}",
                            fontSize = 28.sp,
                            fontWeight = FontWeight.Black,
                            color = p.textPrimary,
                            letterSpacing = (-0.9).sp,
                        )
                        Text(
                            text = "remaining of ₹${formatInr(vm.monthlyBudget)}",
                            fontSize = 12.5.sp,
                            color = p.textSecondary,
                        )
                        Spacer(Modifier.height(8.dp))
                        Box(
                            modifier = Modifier
                                .clip(RoundedCornerShape(50))
                                .background(p.accentSoftBg)
                                .border(0.8.dp, p.accentBorder, RoundedCornerShape(50))
                                .padding(horizontal = 9.dp, vertical = 3.dp),
                        ) {
                            Text(
                                text = "₹${formatInr(vm.monthlySpent)} spent · ${if (vm.budgetRatio <= 0.85f) "On track" else "Near limit"}",
                                fontSize = 11.sp,
                                fontWeight = FontWeight.SemiBold,
                                color = p.accentDeep,
                            )
                        }
                    }

                    SpendArcGauge(
                        progress = vm.budgetRatio,
                        centerTop = "${vm.budgetPercent}%",
                        centerBottom = "used",
                        modifier = Modifier.size(96.dp),
                    )
                }
            }

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 4.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Text(
                    text = "Verified discounts nearby",
                    fontSize = 16.5.sp,
                    fontWeight = FontWeight.ExtraBold,
                    color = p.textPrimary,
                )
                VerifiedGreenPill(text = "Batch checked")
            }

            vm.deals.forEach { deal ->
                DineCard(
                    cornerRadius = 18.dp,
                    contentPadding = PaddingValues(12.dp),
                    onClick = { vm.openDealDetail(deal) },
                ) {
                    Row(modifier = Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
                        Box(
                            modifier = Modifier
                                .size(66.dp)
                                .clip(RoundedCornerShape(14.dp))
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
                                    .padding(4.dp)
                                    .clip(RoundedCornerShape(6.dp))
                                    .background(p.dealOrange)
                                    .padding(horizontal = 5.dp, vertical = 1.5.dp),
                            ) {
                                Text(
                                    text = deal.savingsLabel.replace("Save ", "−"),
                                    fontSize = 9.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = Color.White,
                                )
                            }
                        }
                        Spacer(Modifier.width(12.dp))
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = deal.productName,
                                fontSize = 14.5.sp,
                                fontWeight = FontWeight.Bold,
                                color = p.textPrimary,
                            )
                            Spacer(Modifier.height(2.dp))
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Text(
                                    text = "₹${deal.price}",
                                    fontSize = 15.5.sp,
                                    fontWeight = FontWeight.Black,
                                    color = p.textPrimary,
                                )
                                Spacer(Modifier.width(6.dp))
                                Text(
                                    text = "₹${deal.originalPrice}",
                                    fontSize = 12.5.sp,
                                    color = p.textMuted,
                                    textDecoration = TextDecoration.LineThrough,
                                )
                                Text(
                                    text = "  ·  ${deal.shelfLifeLabel}",
                                    fontSize = 11.5.sp,
                                    fontWeight = FontWeight.SemiBold,
                                    color = p.accent,
                                )
                            }
                            Spacer(Modifier.height(4.dp))
                            Text(
                                text = "${deal.storeName} · ${deal.distanceLabel} · #${deal.batchNumber}",
                                fontSize = 11.2.sp,
                                color = p.textSecondary,
                            )
                        }
                    }
                }
            }

            // Dark-mode-aware map preview card
            DineCard(cornerRadius = 20.dp, contentPadding = PaddingValues(10.dp), onClick = vm::openNearbyStores) {
                StylizedStoreMapCanvas(
                    stores = vm.stores,
                    selectedStoreId = vm.stores.first().id,
                    modifier = Modifier.fillMaxWidth().height(98.dp),
                )
                Spacer(Modifier.height(9.dp))
                Row(
                    modifier = Modifier.fillMaxWidth().padding(horizontal = 4.dp, vertical = 2.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Column {
                        Text(
                            text = "Gupta Kirana Store · 320m",
                            fontSize = 13.sp,
                            fontWeight = FontWeight.Bold,
                            color = p.textPrimary,
                        )
                        Text(
                            text = "4 stores nearby with active deals",
                            fontSize = 11.5.sp,
                            color = p.textSecondary,
                        )
                    }
                    Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.clickable(onClick = vm::openNearbyStores)) {
                        Text("Map", fontSize = 12.5.sp, fontWeight = FontWeight.Bold, color = p.accent)
                        Spacer(Modifier.width(2.dp))
                        Icon(Icons.AutoMirrored.Rounded.ArrowForward, null, tint = p.accent, modifier = Modifier.size(16.dp))
                    }
                }
            }
        }
    }
}
