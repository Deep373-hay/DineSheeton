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
import com.dinesheeton.app.ui.theme.BrandColors

@Composable
fun ShoppingListScreen(vm: DineSheetonViewModel) {
    val recommended = vm.stores.first()
    var showQuickAdd by remember { mutableStateOf(false) }
    var newName by remember { mutableStateOf("") }
    var newQty by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(BrandColors.SurfaceWhite),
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
                .padding(horizontal = 16.dp, vertical = 8.dp),
        ) {
            Text(
                text = "Smart Shopping List",
                fontSize = 23.sp,
                fontWeight = FontWeight.ExtraBold,
                color = BrandColors.GreenPrimary,
                letterSpacing = (-0.4).sp,
            )
            Spacer(modifier = Modifier.height(3.dp))
            Text(
                text = "Auto-generated based on missing meal ingredients",
                fontSize = 13.5.sp,
                color = BrandColors.TextSecondary,
            )

            Spacer(modifier = Modifier.height(18.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Text(
                    text = "Missing Ingredients for Today",
                    fontSize = 15.5.sp,
                    fontWeight = FontWeight.Bold,
                    color = BrandColors.TextPrimary,
                )
                Text(
                    text = "(${vm.shoppingItems.size} Items)",
                    fontSize = 13.5.sp,
                    color = BrandColors.TextSecondary,
                )
            }

            Spacer(modifier = Modifier.height(10.dp))

            // Checklist Items
            vm.shoppingItems.forEachIndexed { idx, item ->
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { vm.toggleShoppingItem(item.id) }
                        .padding(vertical = 10.dp),
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.Top,
                    ) {
                        Box(
                            modifier = Modifier
                                .padding(top = 1.dp)
                                .size(22.dp)
                                .clip(RoundedCornerShape(6.dp))
                                .background(
                                    if (item.checked) BrandColors.GreenPrimary else Color.White,
                                )
                                .border(
                                    1.6.dp,
                                    if (item.checked) BrandColors.GreenPrimary else BrandColors.TextMuted,
                                    RoundedCornerShape(6.dp),
                                ),
                            contentAlignment = Alignment.Center,
                        ) {
                            if (item.checked) {
                                Icon(
                                    imageVector = Icons.Rounded.Check,
                                    contentDescription = "Checked",
                                    tint = Color.White,
                                    modifier = Modifier.size(15.dp),
                                )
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

                            Spacer(modifier = Modifier.height(6.dp))

                            Box(
                                modifier = Modifier
                                    .clip(RoundedCornerShape(6.dp))
                                    .background(
                                        if (item.isMealMissing) BrandColors.AmberBg else BrandColors.PeachBg,
                                    )
                                    .border(
                                        0.8.dp,
                                        if (item.isMealMissing) BrandColors.AmberBorder else BrandColors.PeachBorder,
                                        RoundedCornerShape(6.dp),
                                    )
                                    .padding(horizontal = 8.dp, vertical = 3.5.dp),
                            ) {
                                Text(
                                    text = item.reason,
                                    fontSize = 11.5.sp,
                                    fontWeight = FontWeight.Medium,
                                    color = if (item.isMealMissing) BrandColors.AmberText else BrandColors.PeachText,
                                )
                            }
                        }
                    }
                }
                if (idx < vm.shoppingItems.lastIndex) {
                    HorizontalDivider(color = BrandColors.DividerLight, thickness = 1.dp)
                }
            }

            // Handy compact action strip for interactive demo
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 6.dp, bottom = 12.dp),
                horizontalArrangement = Arrangement.spacedBy(10.dp),
            ) {
                TextButton(
                    onClick = { showQuickAdd = !showQuickAdd },
                    contentPadding = PaddingValues(horizontal = 8.dp, vertical = 4.dp),
                ) {
                    Icon(
                        imageVector = Icons.Rounded.Add,
                        contentDescription = null,
                        tint = BrandColors.GreenPrimary,
                        modifier = Modifier.size(16.dp),
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(
                        text = "Add item",
                        fontSize = 12.5.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = BrandColors.GreenPrimary,
                    )
                }
                if (vm.shoppingItems.any { it.checked }) {
                    TextButton(
                        onClick = vm::moveCheckedToPantry,
                        contentPadding = PaddingValues(horizontal = 8.dp, vertical = 4.dp),
                    ) {
                        Text(
                            text = "Move checked to Pantry →",
                            fontSize = 12.5.sp,
                            fontWeight = FontWeight.SemiBold,
                            color = BrandColors.GreenDark,
                        )
                    }
                }
            }

            if (showQuickAdd) {
                DineCard(
                    modifier = Modifier.padding(bottom = 14.dp),
                    contentPadding = PaddingValues(12.dp),
                ) {
                    OutlinedTextField(
                        value = newName,
                        onValueChange = { newName = it },
                        label = { Text("Item name (e.g., Curd)") },
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth(),
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Row(
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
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
                                newName = ""
                                newQty = ""
                                showQuickAdd = false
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

            // Smart Store Recommendation Card matching mockup
            Surface(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable(onClick = vm::openNearbyStores),
                shape = RoundedCornerShape(16.dp),
                color = Color(0xFFF8FAFC),
                border = BorderStroke(1.dp, BrandColors.CardBorder),
            ) {
                Column(modifier = Modifier.padding(14.dp)) {
                    Text(
                        text = "Smart Store Recommendation",
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Bold,
                        color = BrandColors.TextPrimary,
                    )
                    Spacer(modifier = Modifier.height(10.dp))
                    Row(verticalAlignment = Alignment.Top) {
                        Box(
                            modifier = Modifier
                                .size(44.dp)
                                .clip(RoundedCornerShape(12.dp))
                                .background(BrandColors.GreenPillBg),
                            contentAlignment = Alignment.Center,
                        ) {
                            Icon(
                                imageVector = Icons.Outlined.Storefront,
                                contentDescription = null,
                                tint = BrandColors.GreenPrimary,
                                modifier = Modifier.size(24.dp),
                            )
                        }
                        Spacer(modifier = Modifier.width(12.dp))
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = "${recommended.name} • ${recommended.distanceLabel}",
                                fontSize = 14.5.sp,
                                fontWeight = FontWeight.Bold,
                                color = BrandColors.TextPrimary,
                            )
                            Spacer(modifier = Modifier.height(3.dp))
                            Text(
                                text = "All ${vm.shoppingItems.size} items available • Estimated total: ₹${recommended.estimatedTotal}",
                                fontSize = 12.5.sp,
                                color = BrandColors.TextSecondary,
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(
                                    imageVector = Icons.Rounded.Star,
                                    contentDescription = null,
                                    tint = BrandColors.AmberIcon,
                                    modifier = Modifier.size(15.dp),
                                )
                                Spacer(modifier = Modifier.width(3.dp))
                                Text(
                                    text = "${recommended.rating} ",
                                    fontSize = 12.5.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = BrandColors.TextPrimary,
                                )
                                Text(
                                    text = "(Verified Grocery Partner)",
                                    fontSize = 12.sp,
                                    color = BrandColors.TextSecondary,
                                )
                            }
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Primary Green Action Button
            Button(
                onClick = vm::openNearbyStores,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(50.dp),
                shape = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.buttonColors(containerColor = BrandColors.GreenPrimary),
            ) {
                Icon(
                    imageVector = Icons.Outlined.LocationOn,
                    contentDescription = null,
                    modifier = Modifier.size(19.dp),
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = "Find Nearby Grocery Stores",
                    fontSize = 14.5.sp,
                    fontWeight = FontWeight.Bold,
                )
            }

            Spacer(modifier = Modifier.height(10.dp))

            // Secondary Outlined Green Button
            OutlinedButton(
                onClick = vm::openShareDialog,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(48.dp),
                shape = RoundedCornerShape(12.dp),
                border = BorderStroke(1.2.dp, BrandColors.GreenPrimary),
                colors = ButtonDefaults.outlinedButtonColors(contentColor = BrandColors.GreenPrimary),
            ) {
                Icon(
                    imageVector = Icons.Rounded.Share,
                    contentDescription = null,
                    modifier = Modifier.size(18.dp),
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = "Share Shopping List",
                    fontSize = 14.5.sp,
                    fontWeight = FontWeight.SemiBold,
                )
            }

            Spacer(modifier = Modifier.height(20.dp))
        }
    }
}
