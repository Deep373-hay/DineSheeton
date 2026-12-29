package com.dinesheeton.app.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Add
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.FloatingActionButtonDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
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
import com.dinesheeton.app.ui.theme.GlassTheme

@Composable
fun PantryScreen(vm: DineSheetonViewModel) {
    val p = GlassTheme.palette
    val items = vm.filteredPantryItems
    var selectedForAction by remember { mutableStateOf<PantryItem?>(null) }

    Box(modifier = Modifier.fillMaxSize()) {
        Column(modifier = Modifier.fillMaxSize()) {
            DineHeader(
                title = "Kitchen pantry",
                subtitle = "${vm.totalPantryCount} items tracked",
                themeMode = vm.themeMode,
                hasUpdateBadge = vm.availableUpdate != null,
                onCycleTheme = vm::cycleThemeMode,
                onTeamClick = vm::openTeamCredits,
                onProfileClick = vm::openProfiles,
            )

            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 12.dp, bottom = 160.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp),
            ) {
                // Frosted search capsule
                item {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(48.dp)
                            .clip(RoundedCornerShape(50))
                            .background(Brush.horizontalGradient(listOf(p.glassFillStrongTop, p.glassFillBottom)))
                            .border(
                                1.dp,
                                Brush.linearGradient(listOf(p.glassBorderTop, p.glassBorderBottom)),
                                RoundedCornerShape(50),
                            )
                            .padding(horizontal = 16.dp),
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        Icon(Icons.Rounded.Search, "Search", tint = p.accent, modifier = Modifier.size(19.dp))
                        Spacer(modifier = Modifier.width(10.dp))
                        Box(modifier = Modifier.weight(1f)) {
                            if (vm.pantrySearchQuery.isEmpty()) {
                                Text("Search Dal, Paneer, Tomatoes…", fontSize = 13.5.sp, color = p.textMuted)
                            }
                            BasicTextField(
                                value = vm.pantrySearchQuery,
                                onValueChange = vm::updatePantrySearch,
                                singleLine = true,
                                textStyle = TextStyle(fontSize = 13.5.sp, color = p.textPrimary),
                                cursorBrush = SolidColor(p.accent),
                                modifier = Modifier.fillMaxWidth(),
                            )
                        }
                        if (vm.pantrySearchQuery.isNotEmpty()) {
                            Icon(
                                Icons.Rounded.Close,
                                "Clear",
                                tint = p.textMuted,
                                modifier = Modifier.size(18.dp).clickable { vm.updatePantrySearch("") },
                            )
                        }
                    }
                }

                // Single-row clean category filter bar
                item {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .horizontalScroll(rememberScrollState()),
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                    ) {
                        PantryCategory.entries.forEach { cat ->
                            val selected = vm.selectedPantryCategory == cat && !vm.onlyExpiringFilter
                            val count = vm.categoryCount(cat)
                            Box(
                                modifier = Modifier
                                    .clip(RoundedCornerShape(50))
                                    .background(
                                        if (selected) Brush.horizontalGradient(listOf(p.accentStrong, p.accent))
                                        else Brush.horizontalGradient(listOf(p.glassFillTop, p.glassFillBottom)),
                                    )
                                    .border(
                                        1.dp,
                                        if (selected) Color.Transparent else p.glassBorderTop.copy(alpha = if (p.isDark) 0.25f else 0.7f),
                                        RoundedCornerShape(50),
                                    )
                                    .clickable { vm.selectPantryCategory(cat) }
                                    .padding(horizontal = 13.dp, vertical = 7.dp),
                            ) {
                                Text(
                                    text = "${cat.label} · $count",
                                    fontSize = 12.sp,
                                    fontWeight = if (selected) FontWeight.Bold else FontWeight.Medium,
                                    color = if (selected) p.onAccent else p.textPrimary,
                                )
                            }
                        }
                    }
                }

                if (vm.expiringSoonCount > 0) {
                    item {
                        AmberAlertBanner(
                            text = if (vm.onlyExpiringFilter) {
                                "Filtered: ${vm.expiringSoonCount} expiring within 48 hrs · tap to clear"
                            } else {
                                "${vm.expiringSoonCount} items expiring within 48 hrs · tap to view"
                            },
                            onClick = vm::toggleExpiringFilter,
                        )
                    }
                }

                // Grouped iOS-style frosted sheet with hairline dividers (looks far more human than 28 identical boxes!)
                item {
                    DineCard(cornerRadius = 22.dp, contentPadding = PaddingValues(vertical = 4.dp)) {
                        items.forEachIndexed { idx, item ->
                            val isExpiring = item.expiryDays != null && item.expiryDays <= 2
                            val barColor = when {
                                item.expiryDays == 1 -> p.urgencyRed
                                isExpiring -> p.warnAccent
                                else -> p.accent
                            }
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clickable { selectedForAction = item }
                                    .padding(horizontal = 14.dp, vertical = 11.dp),
                                verticalAlignment = Alignment.CenterVertically,
                            ) {
                                Image(
                                    painter = painterResource(id = item.imageRes),
                                    contentDescription = item.name,
                                    contentScale = ContentScale.Crop,
                                    modifier = Modifier
                                        .size(48.dp)
                                        .clip(RoundedCornerShape(12.dp))
                                        .background(Color.White)
                                        .border(0.8.dp, Color.White.copy(alpha = 0.5f), RoundedCornerShape(12.dp)),
                                )
                                Spacer(Modifier.width(12.dp))
                                Column(modifier = Modifier.weight(1f)) {
                                    Row(
                                        modifier = Modifier.fillMaxWidth(),
                                        horizontalArrangement = Arrangement.SpaceBetween,
                                        verticalAlignment = Alignment.CenterVertically,
                                    ) {
                                        Text(
                                            text = item.name,
                                            fontSize = 14.5.sp,
                                            fontWeight = FontWeight.Bold,
                                            color = p.textPrimary,
                                        )
                                        Row(verticalAlignment = Alignment.CenterVertically) {
                                            if (isExpiring) {
                                                Box(
                                                    modifier = Modifier
                                                        .size(6.dp)
                                                        .clip(CircleShape)
                                                        .background(barColor),
                                                )
                                                Spacer(Modifier.width(5.dp))
                                                Text(
                                                    text = "${item.expiryDays}d left",
                                                    fontSize = 11.5.sp,
                                                    fontWeight = FontWeight.Bold,
                                                    color = barColor,
                                                )
                                            } else {
                                                Text(
                                                    text = item.quantityLabel,
                                                    fontSize = 12.sp,
                                                    fontWeight = FontWeight.SemiBold,
                                                    color = p.textSecondary,
                                                )
                                            }
                                        }
                                    }
                                    Spacer(Modifier.height(2.dp))
                                    Text(
                                        text = if (isExpiring) "${item.quantityLabel} · ${item.category.label}" else "${item.category.label} · ${if (item.expiryDays != null) "${item.expiryDays}d fresh" else "Stock OK"}",
                                        fontSize = 11.5.sp,
                                        color = p.textSecondary,
                                    )
                                    Spacer(Modifier.height(6.dp))
                                    DineProgressBar(
                                        progress = item.stockProgress,
                                        color = barColor,
                                        height = 4.5.dp,
                                    )
                                }
                            }
                            if (idx < items.lastIndex) {
                                HorizontalDivider(
                                    color = p.divider,
                                    thickness = 0.8.dp,
                                    modifier = Modifier.padding(start = 74.dp, end = 14.dp),
                                )
                            }
                        }
                    }
                }
            }
        }

        FloatingActionButton(
            onClick = { vm.openAddItem(scanner = false) },
            containerColor = p.accent,
            contentColor = p.onAccent,
            shape = RoundedCornerShape(50),
            elevation = FloatingActionButtonDefaults.elevation(defaultElevation = 8.dp),
            modifier = Modifier
                .align(Alignment.BottomEnd)
                .padding(end = 18.dp, bottom = 94.dp)
                .height(48.dp),
        ) {
            Row(modifier = Modifier.padding(horizontal = 18.dp), verticalAlignment = Alignment.CenterVertically) {
                Icon(Icons.Rounded.Add, "Add Item", modifier = Modifier.size(19.dp))
                Spacer(Modifier.width(6.dp))
                Text("Add item", fontSize = 14.sp, fontWeight = FontWeight.Bold)
            }
        }
    }

    selectedForAction?.let { item ->
        AlertDialog(
            onDismissRequest = { selectedForAction = null },
            containerColor = p.sheetBg,
            title = { Text(item.name, fontWeight = FontWeight.Bold, color = p.textPrimary) },
            text = {
                Text(
                    "Stock: ${item.quantityLabel} (${item.category.label}).\nMark finished to add straight onto your Bazaar List?",
                    color = p.textSecondary,
                    fontSize = 13.5.sp,
                )
            },
            confirmButton = {
                TextButton(onClick = { vm.consumePantryItem(item); selectedForAction = null }) {
                    Text("Move to List", color = p.accent, fontWeight = FontWeight.Bold)
                }
            },
            dismissButton = {
                TextButton(onClick = { selectedForAction = null }) {
                    Text("Close", color = p.textSecondary)
                }
            },
        )
    }
}
