package com.dinesheeton.app.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Add
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material.icons.rounded.WarningAmber
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.FloatingActionButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.dinesheeton.app.data.DineSheetonViewModel
import com.dinesheeton.app.data.PantryCategory
import com.dinesheeton.app.data.PantryItem
import com.dinesheeton.app.ui.components.AmberAlertBanner
import com.dinesheeton.app.ui.components.DineCard
import com.dinesheeton.app.ui.components.DineHeader
import com.dinesheeton.app.ui.components.DineProgressBar
import com.dinesheeton.app.ui.theme.BrandColors

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun PantryScreen(vm: DineSheetonViewModel) {
    val items = vm.filteredPantryItems
    var selectedForAction by remember { mutableStateOf<PantryItem?>(null) }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(BrandColors.BackgroundLight),
    ) {
        Column(modifier = Modifier.fillMaxSize()) {
            DineHeader(
                title = "Pantry Inventory",
                onProfileClick = vm::openProfiles,
            )

            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(
                    start = 16.dp,
                    end = 16.dp,
                    top = 12.dp,
                    bottom = 92.dp,
                ),
                verticalArrangement = Arrangement.spacedBy(11.dp),
            ) {
                // Search Bar
                item {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(48.dp)
                            .clip(RoundedCornerShape(12.dp))
                            .background(BrandColors.SurfaceWhite)
                            .border(1.dp, BrandColors.CardBorder, RoundedCornerShape(12.dp))
                            .padding(horizontal = 14.dp),
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Search,
                            contentDescription = "Search",
                            tint = BrandColors.TextMuted,
                            modifier = Modifier.size(20.dp),
                        )
                        Spacer(modifier = Modifier.width(10.dp))
                        Box(modifier = Modifier.weight(1f)) {
                            if (vm.pantrySearchQuery.isEmpty()) {
                                Text(
                                    text = "Search available ingredients...",
                                    fontSize = 14.5.sp,
                                    color = BrandColors.TextMuted,
                                )
                            }
                            BasicTextField(
                                value = vm.pantrySearchQuery,
                                onValueChange = vm::updatePantrySearch,
                                singleLine = true,
                                textStyle = TextStyle(
                                    fontSize = 14.5.sp,
                                    color = BrandColors.TextPrimary,
                                ),
                                cursorBrush = SolidColor(BrandColors.GreenPrimary),
                                modifier = Modifier.fillMaxWidth(),
                            )
                        }
                        if (vm.pantrySearchQuery.isNotEmpty()) {
                            Icon(
                                imageVector = Icons.Rounded.Close,
                                contentDescription = "Clear",
                                tint = BrandColors.TextMuted,
                                modifier = Modifier
                                    .size(18.dp)
                                    .clickable { vm.updatePantrySearch("") },
                            )
                        }
                    }
                }

                // Wrapped category filter chips matching mockup
                item {
                    FlowRow(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp),
                    ) {
                        PantryCategory.entries.forEach { cat ->
                            val selected = vm.selectedPantryCategory == cat && !vm.onlyExpiringFilter
                            val count = vm.categoryCount(cat)
                            Box(
                                modifier = Modifier
                                    .clip(RoundedCornerShape(20.dp))
                                    .background(if (selected) BrandColors.GreenPrimary else BrandColors.SurfaceWhite)
                                    .border(
                                        1.dp,
                                        if (selected) BrandColors.GreenPrimary else BrandColors.CardBorder,
                                        RoundedCornerShape(20.dp),
                                    )
                                    .clickable { vm.selectPantryCategory(cat) }
                                    .padding(horizontal = 13.dp, vertical = 7.dp),
                            ) {
                                Text(
                                    text = "${cat.label} ($count)",
                                    fontSize = 12.5.sp,
                                    fontWeight = if (selected) FontWeight.Bold else FontWeight.Medium,
                                    color = if (selected) Color.White else BrandColors.TextPrimary,
                                )
                            }
                        }
                    }
                }

                // Expiring alert banner
                if (vm.expiringSoonCount > 0) {
                    item {
                        AmberAlertBanner(
                            text = if (vm.onlyExpiringFilter) {
                                "Showing ${vm.expiringSoonCount} items expiring within 48 hours • Tap to show all"
                            } else {
                                "${vm.expiringSoonCount} items expiring within 48 hours"
                            },
                            onClick = vm::toggleExpiringFilter,
                        )
                    }
                }

                // Inventory Cards
                items(items, key = { it.id }) { item ->
                    val isExpiring = item.expiryDays != null && item.expiryDays <= 2
                    val statusColor = when {
                        isExpiring -> BrandColors.AmberIcon
                        item.isLowStock -> BrandColors.GreenPrimary
                        else -> BrandColors.GreenPrimary
                    }

                    DineCard(
                        contentPadding = PaddingValues(13.dp),
                        onClick = { selectedForAction = item },
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            verticalAlignment = Alignment.CenterVertically,
                        ) {
                            Image(
                                painter = painterResource(id = item.imageRes),
                                contentDescription = item.name,
                                contentScale = ContentScale.Crop,
                                modifier = Modifier
                                    .size(56.dp)
                                    .clip(RoundedCornerShape(10.dp))
                                    .background(Color.White)
                                    .border(1.dp, BrandColors.DividerLight, RoundedCornerShape(10.dp)),
                            )
                            Spacer(modifier = Modifier.width(12.dp))
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = item.name,
                                    fontSize = 15.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = BrandColors.TextPrimary,
                                )
                                Spacer(modifier = Modifier.height(3.dp))
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Text(
                                        text = "${item.quantityLabel} • ",
                                        fontSize = 12.5.sp,
                                        color = BrandColors.TextSecondary,
                                    )
                                    if (isExpiring) {
                                        Text(
                                            text = "Expiry: ${item.expiryDays} ${if (item.expiryDays == 1) "day" else "days"} left ",
                                            fontSize = 12.5.sp,
                                            fontWeight = FontWeight.SemiBold,
                                            color = BrandColors.AmberText,
                                        )
                                        Icon(
                                            imageVector = Icons.Rounded.WarningAmber,
                                            contentDescription = null,
                                            tint = BrandColors.AmberIcon,
                                            modifier = Modifier.size(14.dp),
                                        )
                                    } else if (item.expiryDays != null) {
                                        Text(
                                            text = "Fresh • ${item.expiryDays} days left",
                                            fontSize = 12.5.sp,
                                            color = BrandColors.TextSecondary,
                                        )
                                    } else {
                                        Text(
                                            text = "Sufficient stock",
                                            fontSize = 12.5.sp,
                                            color = BrandColors.TextSecondary,
                                        )
                                    }
                                }
                                Spacer(modifier = Modifier.height(8.dp))
                                DineProgressBar(
                                    progress = item.stockProgress,
                                    color = statusColor,
                                    height = 6.dp,
                                    modifier = Modifier.fillMaxWidth(0.55f),
                                )
                            }
                        }
                    }
                }
            }
        }

        // Floating "+ Add Item" green pill matching mockup
        FloatingActionButton(
            onClick = { vm.openAddItem(scanner = false) },
            containerColor = BrandColors.GreenPrimary,
            contentColor = Color.White,
            shape = RoundedCornerShape(28.dp),
            elevation = FloatingActionButtonDefaults.elevation(defaultElevation = 4.dp),
            modifier = Modifier
                .align(Alignment.BottomEnd)
                .padding(end = 18.dp, bottom = 18.dp)
                .height(48.dp),
        ) {
            Row(
                modifier = Modifier.padding(horizontal = 18.dp),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Icon(
                    imageVector = Icons.Rounded.Add,
                    contentDescription = "Add Item",
                    modifier = Modifier.size(20.dp),
                )
                Spacer(modifier = Modifier.width(6.dp))
                Text(
                    text = "Add Item",
                    fontSize = 14.5.sp,
                    fontWeight = FontWeight.Bold,
                )
            }
        }
    }

    // Simple item action confirmation dialog
    selectedForAction?.let { item ->
        androidx.compose.material3.AlertDialog(
            onDismissRequest = { selectedForAction = null },
            containerColor = Color.White,
            title = {
                Text(text = item.name, fontWeight = FontWeight.Bold, color = BrandColors.TextPrimary)
            },
            text = {
                Text(
                    text = "Current stock: ${item.quantityLabel} (${item.category.label}).\nMark as finished to automatically move it to your Smart Shopping List?",
                    color = BrandColors.TextSecondary,
                    fontSize = 13.5.sp,
                )
            },
            confirmButton = {
                androidx.compose.material3.TextButton(
                    onClick = {
                        vm.consumePantryItem(item)
                        selectedForAction = null
                    },
                ) {
                    Text(
                        "Mark Finished & Restock",
                        color = BrandColors.GreenPrimary,
                        fontWeight = FontWeight.Bold,
                    )
                }
            },
            dismissButton = {
                androidx.compose.material3.TextButton(onClick = { selectedForAction = null }) {
                    Text("Close", color = BrandColors.TextSecondary)
                }
            },
        )
    }
}
