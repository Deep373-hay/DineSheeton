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
import com.dinesheeton.app.ui.theme.BrandColors

@Composable
fun ShoppingListScreen(vm: DineSheetonViewModel) {
    val recommended = vm.stores.first()
    var showQuickAdd by remember { mutableStateOf(false) }
    var newName by remember { mutableStateOf("") }
    var newQty by remember { mutableStateOf("") }

    Column(modifier = Modifier.fillMaxSize()) {
        DineHeader(
            title = "Dinecision",
            isHomeStyle = true,
            hasUpdateBadge = vm.availableUpdate != null,
            onTeamClick = vm::openTeamCredits,
            onProfileClick = vm::openProfiles,
        )

        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 16.dp, vertical = 12.dp)
                .padding(bottom = 86.dp),
        ) {
            Text(
                text = "Smart Shopping List",
                fontSize = 23.sp,
                fontWeight = FontWeight.ExtraBold,
                color = BrandColors.GreenDeep,
                letterSpacing = (-0.4).sp,
            )
            Spacer(modifier = Modifier.height(3.dp))
            Text(
                text = "Auto-generated based on missing meal ingredients",
                fontSize = 13.5.sp,
                color = BrandColors.TextSecondary,
            )

            Spacer(modifier = Modifier.height(14.dp))

            DineCard(contentPadding = PaddingValues(14.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Text(
                        text = "Missing Ingredients for Today",
                        fontSize = 15.sp,
                        fontWeight = FontWeight.Bold,
                        color = BrandColors.TextPrimary,
                    )
                    Text(
                        text = "(${vm.shoppingItems.size} Items)",
                        fontSize = 13.sp,
                        color = BrandColors.TextSecondary,
                    )
                }

                Spacer(modifier = Modifier.height(8.dp))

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
                                .padding(top = 1.dp)
                                .size(22.dp)
                                .clip(RoundedCornerShape(6.dp))
                                .background(if (item.checked) BrandColors.GreenPrimary else Color.White)
                                .border(
                                    1.6.dp,
                                    if (item.checked) BrandColors.GreenPrimary else BrandColors.TextMuted,
                                    RoundedCornerShape(6.dp),
                                ),
                            contentAlignment = Alignment.Center,
                        ) {
                            if (item.checked) {
                                Icon(Icons.Rounded.Check, "Checked", tint = Color.White, modifier = Modifier.size(15.dp))
                            }
                        }

                        Spacer(modifier = Modifier.width(12.dp))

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
                                    color = if (item.checked) BrandColors.TextSecondary else BrandColors.TextPrimary,
                                    textDecoration = if (item.checked) TextDecoration.LineThrough else TextDecoration.None,
                                )
                                Text(
                                    text = item.quantity,
                                    fontSize = 13.5.sp,
                                    color = BrandColors.TextSecondary,
                                    fontWeight = FontWeight.Medium,
                                )
                            }
                            Spacer(modifier = Modifier.height(5.dp))
                            Box(
                                modifier = Modifier
                                    .clip(RoundedCornerShape(7.dp))
                                    .background(if (item.isMealMissing) BrandColors.AmberBg else BrandColors.PeachBg)
                                    .border(
                                        0.8.dp,
                                        if (item.isMealMissing) BrandColors.AmberBorder.copy(alpha = 0.7f) else BrandColors.PeachBorder.copy(alpha = 0.7f),
                                        RoundedCornerShape(7.dp),
                                    )
                                    .padding(horizontal = 8.dp, vertical = 3.dp),
                            ) {
                                Text(
                                    text = item.reason,
                                    fontSize = 11.2.sp,
                                    fontWeight = FontWeight.SemiBold,
                                    color = if (item.isMealMissing) BrandColors.AmberText else BrandColors.PeachText,
                                )
                            }
                        }
                    }
                    if (idx < vm.shoppingItems.lastIndex) {
                        HorizontalDivider(color = BrandColors.DividerLight, thickness = 1.dp)
                    }
                }

                Row(
                    modifier = Modifier.fillMaxWidth().padding(top = 6.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                ) {
                    TextButton(
                        onClick = { showQuickAdd = !showQuickAdd },
                        contentPadding = PaddingValues(horizontal = 8.dp, vertical = 4.dp),
                    ) {
                        Icon(Icons.Rounded.Add, null, tint = BrandColors.GreenPrimary, modifier = Modifier.size(16.dp))
                        Spacer(Modifier.width(4.dp))
                        Text("Add item", fontSize = 12.5.sp, fontWeight = FontWeight.Bold, color = BrandColors.GreenPrimary)
                    }
                    if (vm.shoppingItems.any { it.checked }) {
                        TextButton(
                            onClick = vm::moveCheckedToPantry,
                            contentPadding = PaddingValues(horizontal = 8.dp, vertical = 4.dp),
                        ) {
                            Text("Move checked to Pantry →", fontSize = 12.5.sp, fontWeight = FontWeight.Bold, color = BrandColors.GreenDeep)
                        }
                    }
                }
            }

            if (showQuickAdd) {
                Spacer(Modifier.height(10.dp))
                DineCard(contentPadding = PaddingValues(12.dp)) {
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
                            colors = ButtonDefaults.buttonColors(containerColor = BrandColors.GreenPrimary),
                            shape = RoundedCornerShape(10.dp),
                            modifier = Modifier.height(50.dp),
                        ) {
                            Text("Add", fontWeight = FontWeight.Bold)
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(14.dp))

            DineCard(onClick = vm::openNearbyStores, contentPadding = PaddingValues(14.dp)) {
                Text("Smart Store Recommendation", fontSize = 14.sp, fontWeight = FontWeight.Bold, color = BrandColors.TextPrimary)
                Spacer(modifier = Modifier.height(10.dp))
                Row(verticalAlignment = Alignment.Top) {
                    Box(
                        modifier = Modifier
                            .size(44.dp)
                            .clip(RoundedCornerShape(12.dp))
                            .background(BrandColors.GreenPillBg),
                        contentAlignment = Alignment.Center,
                    ) {
                        Icon(Icons.Outlined.Storefront, null, tint = BrandColors.GreenPrimary, modifier = Modifier.size(24.dp))
                    }
                    Spacer(modifier = Modifier.width(12.dp))
                    Column(modifier = Modifier.weight(1f)) {
                        Text("${recommended.name} • ${recommended.distanceLabel}", fontSize = 14.5.sp, fontWeight = FontWeight.Bold, color = BrandColors.TextPrimary)
                        Spacer(modifier = Modifier.height(3.dp))
                        Text("All ${vm.shoppingItems.size} items available • Estimated total: ₹${recommended.estimatedTotal}", fontSize = 12.5.sp, color = BrandColors.TextSecondary)
                        Spacer(modifier = Modifier.height(4.dp))
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(Icons.Rounded.Star, null, tint = BrandColors.AmberIcon, modifier = Modifier.size(15.dp))
                            Spacer(modifier = Modifier.width(3.dp))
                            Text("${recommended.rating} ", fontSize = 12.5.sp, fontWeight = FontWeight.Bold, color = BrandColors.TextPrimary)
                            Text("(Verified Grocery Partner)", fontSize = 12.sp, color = BrandColors.TextSecondary)
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            GlossyGreenButton(
                text = "Find Nearby Grocery Stores",
                leadingIcon = Icons.Outlined.LocationOn,
                onClick = vm::openNearbyStores,
                height = 50.dp,
            )

            Spacer(modifier = Modifier.height(10.dp))

            OutlinedButton(
                onClick = vm::openShareDialog,
                modifier = Modifier.fillMaxWidth().height(48.dp),
                shape = RoundedCornerShape(14.dp),
                border = BorderStroke(1.2.dp, BrandColors.GreenPrimary.copy(alpha = 0.7f)),
                colors = ButtonDefaults.outlinedButtonColors(
                    containerColor = Color.White.copy(alpha = 0.72f),
                    contentColor = BrandColors.GreenDeep,
                ),
            ) {
                Icon(Icons.Rounded.Share, null, modifier = Modifier.size(18.dp))
                Spacer(modifier = Modifier.width(8.dp))
                Text("Share Shopping List", fontSize = 14.5.sp, fontWeight = FontWeight.Bold)
            }
        }
    }
}
