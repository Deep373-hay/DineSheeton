package com.dinesheeton.app.ui.screens

import android.content.Intent
import androidx.compose.animation.core.*
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.LocationOn
import androidx.compose.material.icons.outlined.QrCodeScanner
import androidx.compose.material.icons.rounded.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalClipboardManager
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.dinesheeton.app.data.*
import com.dinesheeton.app.ui.components.AmberAlertBanner
import com.dinesheeton.app.ui.components.DineCard
import com.dinesheeton.app.ui.components.StylizedStoreMapCanvas
import com.dinesheeton.app.ui.components.VerifiedGreenPill
import com.dinesheeton.app.ui.theme.GlassTheme

@OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)
@Composable
fun ProfilesBottomSheet(vm: DineSheetonViewModel) {
    val p = GlassTheme.palette
    var addingMember by remember { mutableStateOf(false) }
    var name by remember { mutableStateOf("") }
    var relation by remember { mutableStateOf("") }
    var dietType by remember { mutableStateOf("Vegetarian") }
    var allergy by remember { mutableStateOf("") }

    ModalBottomSheet(
        onDismissRequest = vm::closeProfiles,
        containerColor = p.sheetBg,
        shape = RoundedCornerShape(topStart = 28.dp, topEnd = 28.dp),
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp)
                .padding(bottom = 28.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Column {
                    Text("Household profiles", fontSize = 20.sp, fontWeight = FontWeight.ExtraBold, color = p.textPrimary)
                    Text("${vm.members.size} members · diets & allergy guard", fontSize = 12.sp, color = p.textSecondary)
                }
                FilledTonalButton(
                    onClick = { addingMember = !addingMember },
                    colors = ButtonDefaults.filledTonalButtonColors(containerColor = p.accentSoftBg, contentColor = p.accentDeep),
                    shape = RoundedCornerShape(10.dp),
                    contentPadding = PaddingValues(horizontal = 12.dp, vertical = 6.dp),
                ) {
                    Icon(Icons.Rounded.Add, null, modifier = Modifier.size(16.dp))
                    Spacer(Modifier.width(4.dp))
                    Text("Add", fontSize = 12.5.sp, fontWeight = FontWeight.Bold)
                }
            }

            if (addingMember) {
                DineCard(contentPadding = PaddingValues(12.dp)) {
                    OutlinedTextField(value = name, onValueChange = { name = it }, label = { Text("Member Name") }, singleLine = true, modifier = Modifier.fillMaxWidth())
                    Spacer(Modifier.height(8.dp))
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        OutlinedTextField(value = relation, onValueChange = { relation = it }, label = { Text("Role") }, singleLine = true, modifier = Modifier.weight(1f))
                        OutlinedTextField(value = allergy, onValueChange = { allergy = it }, label = { Text("Allergy") }, singleLine = true, modifier = Modifier.weight(1f))
                    }
                    Spacer(Modifier.height(8.dp))
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        listOf("Vegetarian", "Pure Veg", "Non-Veg").forEach { d ->
                            FilterChip(selected = dietType == d, onClick = { dietType = d }, label = { Text(d, fontSize = 12.sp) })
                        }
                    }
                    Spacer(Modifier.height(8.dp))
                    Button(
                        onClick = { vm.addMember(name, relation, dietType, allergy); name = ""; relation = ""; allergy = ""; addingMember = false },
                        modifier = Modifier.fillMaxWidth(),
                        colors = ButtonDefaults.buttonColors(containerColor = p.accent),
                        shape = RoundedCornerShape(10.dp),
                    ) {
                        Text("Save Member", fontWeight = FontWeight.Bold, color = p.onAccent)
                    }
                }
            }

            vm.members.forEach { member ->
                DineCard(contentPadding = PaddingValues(13.dp)) {
                    Row(verticalAlignment = Alignment.Top) {
                        Box(
                            modifier = Modifier.size(44.dp).clip(CircleShape).background(Color(member.avatarColorHex)),
                            contentAlignment = Alignment.Center,
                        ) {
                            Text(member.avatarInitials, fontSize = 15.sp, fontWeight = FontWeight.Bold, color = Color.White)
                        }
                        Spacer(Modifier.width(12.dp))
                        Column(modifier = Modifier.weight(1f)) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically,
                            ) {
                                Text(member.name, fontSize = 15.sp, fontWeight = FontWeight.Bold, color = p.textPrimary)
                                Box(
                                    modifier = Modifier.clip(RoundedCornerShape(12.dp)).background(p.accentSoftBg).padding(horizontal = 8.dp, vertical = 2.dp),
                                ) {
                                    Text(member.dietType, fontSize = 10.5.sp, fontWeight = FontWeight.SemiBold, color = p.accentDeep)
                                }
                            }
                            Text(member.relation, fontSize = 12.sp, color = p.textSecondary)
                            Spacer(Modifier.height(6.dp))
                            FlowRow(horizontalArrangement = Arrangement.spacedBy(6.dp), verticalArrangement = Arrangement.spacedBy(5.dp)) {
                                member.preferences.forEach { pref ->
                                    Box(modifier = Modifier.clip(RoundedCornerShape(6.dp)).background(p.trackBg).padding(horizontal = 7.dp, vertical = 2.5.dp)) {
                                        Text(pref, fontSize = 11.sp, color = p.textPrimary)
                                    }
                                }
                                member.allergies.forEach { alg ->
                                    Box(
                                        modifier = Modifier.clip(RoundedCornerShape(6.dp)).background(p.warnBg).border(0.8.dp, p.warnBorder, RoundedCornerShape(6.dp)).padding(horizontal = 7.dp, vertical = 2.5.dp),
                                    ) {
                                        Text("Allergy: $alg", fontSize = 11.sp, fontWeight = FontWeight.SemiBold, color = p.warnText)
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun NearbyStoresBottomSheet(vm: DineSheetonViewModel) {
    val p = GlassTheme.palette
    var selectedStoreId by remember { mutableStateOf(vm.stores.first().id) }

    ModalBottomSheet(
        onDismissRequest = vm::closeNearbyStores,
        containerColor = p.sheetBg,
        shape = RoundedCornerShape(topStart = 28.dp, topEnd = 28.dp),
    ) {
        Column(
            modifier = Modifier.fillMaxWidth().verticalScroll(rememberScrollState()).padding(horizontal = 20.dp).padding(bottom = 28.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            Text("Nearby stores", fontSize = 20.sp, fontWeight = FontWeight.ExtraBold, color = p.textPrimary)
            Text("Matched against your Bazaar List & live discounts", fontSize = 12.sp, color = p.textSecondary)

            StylizedStoreMapCanvas(
                stores = vm.stores,
                selectedStoreId = selectedStoreId,
                modifier = Modifier.fillMaxWidth().height(175.dp).border(1.dp, p.divider, RoundedCornerShape(14.dp)),
            )

            vm.stores.forEach { store ->
                val isSelected = store.id == selectedStoreId
                DineCard(
                    borderColor = if (isSelected) p.accent else null,
                    contentPadding = PaddingValues(13.dp),
                    onClick = { selectedStoreId = store.id },
                ) {
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.Top) {
                        Column(modifier = Modifier.weight(1f)) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Text(store.name, fontSize = 15.sp, fontWeight = FontWeight.Bold, color = p.textPrimary)
                                if (store.isVerifiedPartner) {
                                    Spacer(Modifier.width(5.dp))
                                    Icon(Icons.Rounded.Verified, "Verified", tint = p.accent, modifier = Modifier.size(16.dp))
                                }
                            }
                            Text("${store.address} · ${store.distanceLabel}", fontSize = 12.sp, color = p.textSecondary)
                            Text("${store.availableItems}/${store.totalNeeded} items · Est. ₹${store.estimatedTotal} · ${store.openHours}", fontSize = 11.8.sp, fontWeight = FontWeight.Medium, color = p.accentDeep)
                        }
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(Icons.Rounded.Star, null, tint = p.warnAccent, modifier = Modifier.size(15.dp))
                            Spacer(Modifier.width(2.dp))
                            Text("${store.rating}", fontSize = 12.5.sp, fontWeight = FontWeight.Bold, color = p.textPrimary)
                        }
                    }
                    Spacer(Modifier.height(10.dp))
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        Button(
                            onClick = { vm.showMessage("Navigation opened for ${store.name} (${store.distanceLabel})"); vm.closeNearbyStores() },
                            colors = ButtonDefaults.buttonColors(containerColor = p.accent),
                            shape = RoundedCornerShape(10.dp),
                            contentPadding = PaddingValues(horizontal = 14.dp, vertical = 6.dp),
                            modifier = Modifier.height(36.dp),
                        ) {
                            Icon(Icons.Outlined.LocationOn, null, modifier = Modifier.size(15.dp), tint = p.onAccent)
                            Spacer(Modifier.width(4.dp))
                            Text("Directions", fontSize = 12.5.sp, fontWeight = FontWeight.Bold, color = p.onAccent)
                        }
                        OutlinedButton(
                            onClick = { vm.showMessage("${store.activeDeals} deals active at ${store.name}"); vm.closeNearbyStores(); vm.selectTab(MainTab.DEALS) },
                            border = BorderStroke(1.dp, p.accentBorder),
                            shape = RoundedCornerShape(10.dp),
                            contentPadding = PaddingValues(horizontal = 12.dp, vertical = 6.dp),
                            modifier = Modifier.height(36.dp),
                        ) {
                            Text("${store.activeDeals} Deals", fontSize = 12.sp, color = p.textPrimary, fontWeight = FontWeight.SemiBold)
                        }
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)
@Composable
fun AddItemBottomSheet(vm: DineSheetonViewModel) {
    val p = GlassTheme.palette
    var scannerMode by remember { mutableStateOf(vm.startScannerMode) }
    var name by remember { mutableStateOf("") }
    var quantity by remember { mutableStateOf("500g") }
    var expiryText by remember { mutableStateOf("5") }
    var category by remember { mutableStateOf(PantryCategory.PRODUCE) }

    val infiniteTransition = rememberInfiniteTransition(label = "scan")
    val scanLineY by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(animation = tween(1400, easing = LinearEasing), repeatMode = RepeatMode.Reverse),
        label = "scanLine",
    )

    ModalBottomSheet(
        onDismissRequest = vm::closeAddItem,
        containerColor = p.sheetBg,
        shape = RoundedCornerShape(topStart = 28.dp, topEnd = 28.dp),
    ) {
        Column(
            modifier = Modifier.fillMaxWidth().verticalScroll(rememberScrollState()).padding(horizontal = 20.dp).padding(bottom = 28.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            Text("Add pantry item", fontSize = 20.sp, fontWeight = FontWeight.ExtraBold, color = p.textPrimary)

            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                FilterChip(selected = scannerMode, onClick = { scannerMode = true }, label = { Text("Quick Scan") }, leadingIcon = { Icon(Icons.Outlined.QrCodeScanner, null, Modifier.size(16.dp)) })
                FilterChip(selected = !scannerMode, onClick = { scannerMode = false }, label = { Text("Manual") }, leadingIcon = { Icon(Icons.Rounded.Edit, null, Modifier.size(16.dp)) })
            }

            if (scannerMode) {
                Box(
                    modifier = Modifier.fillMaxWidth().height(138.dp).clip(RoundedCornerShape(16.dp)).background(Color(0xFF0A1210)),
                    contentAlignment = Alignment.Center,
                ) {
                    Box(modifier = Modifier.fillMaxWidth(0.75f).height(84.dp).border(2.dp, p.accentStrong, RoundedCornerShape(12.dp)))
                    Box(
                        modifier = Modifier.fillMaxWidth(0.70f).height(2.5.dp).align(Alignment.TopCenter).offset(y = (28 + (scanLineY * 78)).dp).background(p.accent),
                    )
                    Text("Demo scanner · tap a preset below", color = Color.White.copy(alpha = 0.8f), fontSize = 11.5.sp, modifier = Modifier.align(Alignment.BottomCenter).padding(bottom = 8.dp))
                }
                FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    listOf(
                        Triple("Onions", PantryCategory.PRODUCE, "1 kg"),
                        Triple("Fresh Coriander", PantryCategory.PRODUCE, "1 bunch"),
                        Triple("Paneer", PantryCategory.DAIRY, "200g"),
                        Triple("Toor Dal", PantryCategory.GRAINS_DAL, "1 kg"),
                    ).forEach { (itemName, cat, qty) ->
                        AssistChip(onClick = { name = itemName; category = cat; quantity = qty; scannerMode = false }, label = { Text(itemName, fontSize = 12.sp) })
                    }
                }
            }

            OutlinedTextField(value = name, onValueChange = { name = it }, label = { Text("Ingredient / Product Name") }, singleLine = true, modifier = Modifier.fillMaxWidth())
            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                OutlinedTextField(value = quantity, onValueChange = { quantity = it }, label = { Text("Quantity") }, singleLine = true, modifier = Modifier.weight(1f))
                OutlinedTextField(
                    value = expiryText,
                    onValueChange = { expiryText = it.filter { ch -> ch.isDigit() } },
                    label = { Text("Expiry (days)") },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                    singleLine = true,
                    modifier = Modifier.weight(1f),
                )
            }
            FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                listOf(PantryCategory.PRODUCE, PantryCategory.GRAINS_DAL, PantryCategory.DAIRY, PantryCategory.SPICES).forEach { cat ->
                    FilterChip(selected = category == cat, onClick = { category = cat }, label = { Text(cat.label, fontSize = 12.sp) })
                }
            }
            Button(
                onClick = { vm.addPantryItem(name.ifBlank { "Fresh Onions" }, category, quantity, expiryText.toIntOrNull()); vm.closeAddItem() },
                modifier = Modifier.fillMaxWidth().height(50.dp),
                shape = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.buttonColors(containerColor = p.accent),
            ) {
                Text("Save to Pantry", fontSize = 14.5.sp, fontWeight = FontWeight.Bold, color = p.onAccent)
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MealDetailBottomSheet(meal: MealItem, vm: DineSheetonViewModel) {
    val p = GlassTheme.palette
    val missing = meal.ingredients.filter { !it.available }

    ModalBottomSheet(
        onDismissRequest = vm::closeMealDetail,
        containerColor = p.sheetBg,
        shape = RoundedCornerShape(topStart = 28.dp, topEnd = 28.dp),
    ) {
        Column(
            modifier = Modifier.fillMaxWidth().verticalScroll(rememberScrollState()).padding(horizontal = 20.dp).padding(bottom = 28.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Image(painter = painterResource(id = meal.imageRes), contentDescription = meal.title, contentScale = ContentScale.Crop, modifier = Modifier.size(74.dp).clip(RoundedCornerShape(14.dp)))
                Spacer(Modifier.width(12.dp))
                Column(modifier = Modifier.weight(1f)) {
                    Text("${meal.slot} · ${meal.time}", fontSize = 12.sp, color = p.textSecondary)
                    Text(meal.title, fontSize = 18.sp, fontWeight = FontWeight.ExtraBold, color = p.textPrimary)
                    Text("${meal.calories} kcal · ${meal.proteinG}g protein · ${meal.carbsG}g carbs", fontSize = 12.sp, color = p.accentDeep)
                }
            }
            VerifiedGreenPill(text = meal.allergenNote)
            Text("Ingredient check", fontSize = 15.sp, fontWeight = FontWeight.Bold, color = p.textPrimary)
            meal.ingredients.forEach { ing ->
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(if (ing.available) Icons.Rounded.CheckCircle else Icons.Rounded.WarningAmber, null, tint = if (ing.available) p.accent else p.warnAccent, modifier = Modifier.size(16.dp))
                        Spacer(Modifier.width(8.dp))
                        Text(ing.name, fontSize = 13.5.sp, color = p.textPrimary)
                    }
                    Text(if (ing.available) "${ing.quantity} · OK" else "${ing.quantity} · Missing", fontSize = 12.sp, fontWeight = FontWeight.SemiBold, color = if (ing.available) p.accentDeep else p.warnAccent)
                }
            }
            Text("Quick prep", fontSize = 15.sp, fontWeight = FontWeight.Bold, color = p.textPrimary)
            meal.quickSteps.forEachIndexed { idx, step ->
                Text("${idx + 1}. $step", fontSize = 13.sp, color = p.textSecondary, lineHeight = 19.sp)
            }
            Button(
                onClick = {
                    if (missing.isNotEmpty()) {
                        missing.forEach { vm.addShoppingItem(it.name, it.quantity, "Required for ${meal.slot} (${meal.title})") }
                        vm.closeMealDetail()
                        vm.selectTab(MainTab.LIST)
                    } else vm.closeMealDetail()
                },
                modifier = Modifier.fillMaxWidth().height(48.dp),
                shape = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.buttonColors(containerColor = p.accent),
            ) {
                Text(if (missing.isNotEmpty()) "Open ${missing.size} Missing in List" else "All Ready", fontWeight = FontWeight.Bold, color = p.onAccent)
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DealDetailBottomSheet(deal: VerifiedDeal, vm: DineSheetonViewModel) {
    val p = GlassTheme.palette
    ModalBottomSheet(
        onDismissRequest = vm::closeDealDetail,
        containerColor = p.sheetBg,
        shape = RoundedCornerShape(topStart = 28.dp, topEnd = 28.dp),
    ) {
        Column(modifier = Modifier.fillMaxWidth().padding(horizontal = 20.dp).padding(bottom = 28.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Image(painter = painterResource(id = deal.imageRes), contentDescription = deal.productName, contentScale = ContentScale.Crop, modifier = Modifier.size(70.dp).clip(RoundedCornerShape(14.dp)).background(Color.White))
                Spacer(Modifier.width(12.dp))
                Column(modifier = Modifier.weight(1f)) {
                    Text(deal.productName, fontSize = 17.sp, fontWeight = FontWeight.ExtraBold, color = p.textPrimary)
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text("₹${deal.price}", fontSize = 18.sp, fontWeight = FontWeight.Black, color = p.accentDeep)
                        Spacer(Modifier.width(6.dp))
                        Text("₹${deal.originalPrice}", fontSize = 13.sp, color = p.textMuted, textDecoration = TextDecoration.LineThrough)
                        Text(" · ${deal.savingsLabel}", fontSize = 12.5.sp, color = p.dealOrange, fontWeight = FontWeight.Bold)
                    }
                    Text("${deal.storeName} · ${deal.distanceLabel}", fontSize = 12.sp, color = p.textSecondary)
                }
            }
            VerifiedGreenPill(text = deal.badgeText)
            DineCard(contentPadding = PaddingValues(13.dp)) {
                Text("Batch & safety", fontSize = 14.sp, fontWeight = FontWeight.Bold, color = p.textPrimary)
                Spacer(Modifier.height(8.dp))
                SafetyInfoRow("Batch", deal.batchNumber)
                SafetyInfoRow("Harvest / Mfg", deal.mfgDate)
                SafetyInfoRow("Best Before", deal.expiryDate)
                SafetyInfoRow("FSSAI", deal.fssaiLicense)
                Spacer(Modifier.height(6.dp))
                AmberAlertBanner(text = deal.storageNote)
            }
            Button(
                onClick = { vm.claimDeal(deal) },
                modifier = Modifier.fillMaxWidth().height(50.dp),
                shape = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.buttonColors(containerColor = p.accent),
            ) {
                Text("Claim Deal (₹${deal.price})", fontWeight = FontWeight.Bold, color = p.onAccent)
            }
        }
    }
}

@Composable
private fun SafetyInfoRow(label: String, value: String) {
    val p = GlassTheme.palette
    Row(modifier = Modifier.fillMaxWidth().padding(vertical = 3.dp), horizontalArrangement = Arrangement.SpaceBetween) {
        Text(label, fontSize = 12.5.sp, color = p.textSecondary)
        Text(value, fontSize = 12.5.sp, fontWeight = FontWeight.SemiBold, color = p.textPrimary)
    }
}

@Composable
fun EditBudgetDialog(vm: DineSheetonViewModel) {
    val p = GlassTheme.palette
    var input by remember { mutableStateOf(vm.monthlyBudget.toString()) }
    AlertDialog(
        onDismissRequest = vm::closeBudgetDialog,
        containerColor = p.sheetBg,
        title = { Text("Monthly budget", fontWeight = FontWeight.Bold, color = p.textPrimary) },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text("Spent so far: ₹${formatInr(vm.monthlySpent)}", fontSize = 13.sp, color = p.textSecondary)
                OutlinedTextField(
                    value = input,
                    onValueChange = { input = it.filter { ch -> ch.isDigit() } },
                    label = { Text("Limit (₹)") },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                    singleLine = true,
                )
            }
        },
        confirmButton = {
            TextButton(onClick = { vm.updateBudget(input.toIntOrNull() ?: vm.monthlyBudget) }) {
                Text("Save", color = p.accent, fontWeight = FontWeight.Bold)
            }
        },
        dismissButton = {
            TextButton(onClick = vm::closeBudgetDialog) { Text("Cancel", color = p.textSecondary) }
        },
    )
}

@Composable
fun ShareListDialog(vm: DineSheetonViewModel) {
    val p = GlassTheme.palette
    val context = LocalContext.current
    val clipboard = LocalClipboardManager.current
    val shareText = vm.buildShareText()

    AlertDialog(
        onDismissRequest = vm::closeShareDialog,
        containerColor = p.sheetBg,
        title = { Text("Share Bazaar List", fontWeight = FontWeight.Bold, color = p.textPrimary) },
        text = {
            Surface(shape = RoundedCornerShape(12.dp), color = p.trackBg, border = BorderStroke(0.8.dp, p.divider)) {
                Text(shareText, fontSize = 12.2.sp, color = p.textPrimary, lineHeight = 18.sp, modifier = Modifier.padding(12.dp))
            }
        },
        confirmButton = {
            TextButton(
                onClick = {
                    val intent = Intent(Intent.ACTION_SEND).apply { type = "text/plain"; putExtra(Intent.EXTRA_TEXT, shareText) }
                    context.startActivity(Intent.createChooser(intent, "Share Bazaar List"))
                    vm.closeShareDialog()
                },
            ) {
                Text("Share", color = p.accent, fontWeight = FontWeight.Bold)
            }
        },
        dismissButton = {
            TextButton(onClick = { clipboard.setText(AnnotatedString(shareText)); vm.showMessage("Copied to clipboard!"); vm.closeShareDialog() }) {
                Text("Copy", color = p.textSecondary)
            }
        },
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LoginBottomSheet(vm: DineSheetonViewModel) {
    val p = GlassTheme.palette
    var phone by remember { mutableStateOf("+91 98765 43210") }
    ModalBottomSheet(
        onDismissRequest = vm::closeLoginSheet,
        containerColor = p.sheetBg,
        shape = RoundedCornerShape(topStart = 28.dp, topEnd = 28.dp),
    ) {
        Column(modifier = Modifier.fillMaxWidth().padding(horizontal = 20.dp).padding(bottom = 28.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
            Text("Sign in", fontSize = 21.sp, fontWeight = FontWeight.ExtraBold, color = p.textPrimary)
            Text("Continue to your household kitchen workspace.", fontSize = 13.sp, color = p.textSecondary)
            OutlinedTextField(value = phone, onValueChange = { phone = it }, label = { Text("Phone or Email") }, singleLine = true, modifier = Modifier.fillMaxWidth())
            Button(
                onClick = { vm.closeLoginSheet(); vm.completeOnboarding(); vm.showMessage("Signed in · Dinecision ready") },
                modifier = Modifier.fillMaxWidth().height(50.dp),
                shape = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.buttonColors(containerColor = p.accent),
            ) {
                Text("Continue to Dinecision", fontWeight = FontWeight.Bold, color = p.onAccent)
            }
        }
    }
}
