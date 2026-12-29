package com.dinesheeton.app.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.LocationOn
import androidx.compose.material.icons.outlined.Storefront
import androidx.compose.material.icons.rounded.Add
import androidx.compose.material.icons.rounded.Check
import androidx.compose.material.icons.rounded.Share
import androidx.compose.material.icons.rounded.Star
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.dinesheeton.app.data.DineSheetonViewModel
import com.dinesheeton.app.ui.components.DineCard
import com.dinesheeton.app.ui.components.DineHeader
import com.dinesheeton.app.ui.components.GlossyGreenButton
import com.dinesheeton.app.ui.theme.GlassTheme

@Composable
fun ShoppingListScreen(vm: DineSheetonViewModel) {
    val p = GlassTheme.palette
    val recommended = vm.stores.first()
    val estimatedBill = vm.shoppingItems.sumOf { it.estimatedPrice }.coerceAtLeast(185)
    val checkedCount = vm.shoppingItems.count { it.checked }
    var showQuickAdd by remember { mutableStateOf(false) }
    var newName by remember { mutableStateOf("") }
    var newQty by remember { mutableStateOf("") }

    Column(modifier = Modifier.fillMaxSize()) {
        DineHeader(
            title = "Bazaar list",
            subtitle = "${vm.shoppingItems.size} items · est. ₹$estimatedBill",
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
            // Receipt-style frosted total strip
            DineCard(cornerRadius = 20.dp, contentPadding = PaddingValues(15.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Column {
                        Text(
                            text = "ESTIMATED BASKET",
                            fontSize = 10.sp,
                            fontWeight = FontWeight.Bold,
                            letterSpacing = 0.9.sp,
                            color = p.textSecondary,
                        )
                        Spacer(Modifier.height(2.dp))
                        Text(
                            text = "₹$estimatedBill",
                            fontSize = 26.sp,
                            fontWeight = FontWeight.Black,
                            color = p.textPrimary,
                            letterSpacing = (-0.8).sp,
                        )
                    }
                    Column(horizontalAlignment = Alignment.End) {
                        Text(
                            text = "$checkedCount / ${vm.shoppingItems.size} picked",
                            fontSize = 13.sp,
                            fontWeight = FontWeight.Bold,
                            color = p.accent,
                        )
                        Text(
                            text = "Auto-synced with meals",
                            fontSize = 11.sp,
                            color = p.textSecondary,
                        )
                    }
                }
            }

            // Grouped checklist glass sheet
            DineCard(cornerRadius = 22.dp, contentPadding = PaddingValues(14.dp)) {
                vm.shoppingItems.forEachIndexed { idx, item ->
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable { vm.toggleShoppingItem(item.id) }
                            .padding(vertical = 10.dp),
                        verticalAlignment = Alignment.Top,
                    ) {
                        Box(
                            modifier = Modifier
                                .padding(top = 2.dp)
                                .size(22.dp)
                                .clip(RoundedCornerShape(7.dp))
                                .background(if (item.checked) p.accent else Color.Transparent)
                                .border(
                                    1.6.dp,
                                    if (item.checked) p.accent else p.textMuted,
                                    RoundedCornerShape(7.dp),
                                ),
                            contentAlignment = Alignment.Center,
                        ) {
                            if (item.checked) {
                                Icon(Icons.Rounded.Check, "Checked", tint = p.onAccent, modifier = Modifier.size(14.dp))
                            }
                        }

                        Spacer(Modifier.width(12.dp))

                        Column(modifier = Modifier.weight(1f)) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically,
                            ) {
                                Text(
                                    text = item.name,
                                    fontSize = 15.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = if (item.checked) p.textMuted else p.textPrimary,
                                    textDecoration = if (item.checked) TextDecoration.LineThrough else TextDecoration.None,
                                )
                                Text(
                                    text = "${item.quantity} · ₹${item.estimatedPrice}",
                                    fontSize = 12.5.sp,
                                    color = p.textSecondary,
                                    fontWeight = FontWeight.SemiBold,
                                )
                            }
                            Spacer(Modifier.height(3.dp))
                            Text(
                                text = item.reason,
                                fontSize = 11.2.sp,
                                fontWeight = FontWeight.Medium,
                                color = if (item.isMealMissing) p.warnAccent else p.dealOrange,
                            )
                        }
                    }
                    if (idx < vm.shoppingItems.lastIndex) {
                        HorizontalDivider(color = p.divider, thickness = 0.8.dp)
                    }
                }

                Spacer(Modifier.height(4.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                ) {
                    TextButton(
                        onClick = { showQuickAdd = !showQuickAdd },
                        contentPadding = PaddingValues(horizontal = 6.dp, vertical = 2.dp),
                    ) {
                        Icon(Icons.Rounded.Add, null, tint = p.accent, modifier = Modifier.size(16.dp))
                        Spacer(Modifier.width(4.dp))
                        Text("Add item", fontSize = 12.5.sp, fontWeight = FontWeight.Bold, color = p.accent)
                    }
                    if (checkedCount > 0) {
                        TextButton(
                            onClick = vm::moveCheckedToPantry,
                            contentPadding = PaddingValues(horizontal = 6.dp, vertical = 2.dp),
                        ) {
                            Text("Move $checkedCount to Pantry →", fontSize = 12.5.sp, fontWeight = FontWeight.Bold, color = p.accentDeep)
                        }
                    }
                }
            }

            if (showQuickAdd) {
                DineCard(cornerRadius = 18.dp, contentPadding = PaddingValues(13.dp)) {
                    OutlinedTextField(
                        value = newName,
                        onValueChange = { newName = it },
                        label = { Text("Item name (e.g., Curd)") },
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth(),
                    )
                    Spacer(Modifier.height(8.dp))
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalAlignment = Alignment.CenterVertically) {
                        OutlinedTextField(
                            value = newQty,
                            onValueChange = { newQty = it },
                            label = { Text("Qty (500g)") },
                            singleLine = true,
                            modifier = Modifier.weight(1f),
                        )
                        Button(
                            onClick = {
                                vm.addShoppingItem(newName, newQty)
                                newName = ""; newQty = ""; showQuickAdd = false
                            },
                            colors = ButtonDefaults.buttonColors(containerColor = p.accent),
                            shape = RoundedCornerShape(10.dp),
                            modifier = Modifier.height(50.dp),
                        ) {
                            Text("Add", fontWeight = FontWeight.Bold, color = p.onAccent)
                        }
                    }
                }
            }

            // Store recommendation card
            DineCard(cornerRadius = 20.dp, onClick = vm::openNearbyStores, contentPadding = PaddingValues(14.dp)) {
                Text(
                    text = "BEST MATCH NEARBY",
                    fontSize = 10.sp,
                    fontWeight = FontWeight.Bold,
                    letterSpacing = 0.9.sp,
                    color = p.textSecondary,
                )
                Spacer(Modifier.height(9.dp))
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Box(
                        modifier = Modifier
                            .size(44.dp)
                            .clip(RoundedCornerShape(13.dp))
                            .background(p.accentSoftBg)
                            .border(0.8.dp, p.accentBorder, RoundedCornerShape(13.dp)),
                        contentAlignment = Alignment.Center,
                    ) {
                        Icon(Icons.Outlined.Storefront, null, tint = p.accent, modifier = Modifier.size(22.dp))
                    }
                    Spacer(Modifier.width(12.dp))
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = "${recommended.name} · ${recommended.distanceLabel}",
                            fontSize = 14.5.sp,
                            fontWeight = FontWeight.Bold,
                            color = p.textPrimary,
                        )
                        Text(
                            text = "All ${vm.shoppingItems.size} items in stock · Est. ₹${recommended.estimatedTotal}",
                            fontSize = 12.sp,
                            color = p.textSecondary,
                        )
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(Icons.Rounded.Star, null, tint = p.warnAccent, modifier = Modifier.size(14.dp))
                            Spacer(Modifier.width(3.dp))
                            Text("${recommended.rating} · Verified partner", fontSize = 11.5.sp, fontWeight = FontWeight.SemiBold, color = p.textPrimary)
                        }
                    }
                }
            }

            GlossyGreenButton(
                text = "Find Nearby Stores",
                leadingIcon = Icons.Outlined.LocationOn,
                onClick = vm::openNearbyStores,
                height = 50.dp,
            )

            OutlinedButton(
                onClick = vm::openShareDialog,
                modifier = Modifier.fillMaxWidth().height(48.dp),
                shape = RoundedCornerShape(14.dp),
                border = BorderStroke(1.2.dp, p.accentBorder),
                colors = ButtonDefaults.outlinedButtonColors(
                    containerColor = p.glassFillBottom,
                    contentColor = p.textPrimary,
                ),
            ) {
                Icon(Icons.Rounded.Share, null, modifier = Modifier.size(17.dp), tint = p.accent)
                Spacer(Modifier.width(8.dp))
                Text("Share List", fontSize = 14.sp, fontWeight = FontWeight.Bold)
            }
        }
    }
}
