package com.dinesheeton.app.ui.screens

import android.content.Intent
import androidx.compose.animation.core.*
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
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
import com.dinesheeton.app.ui.theme.BrandColors

@OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)
@Composable
fun ProfilesBottomSheet(vm: DineSheetonViewModel) {
    var addingMember by remember { mutableStateOf(false) }
    var name by remember { mutableStateOf("") }
    var relation by remember { mutableStateOf("") }
    var dietType by remember { mutableStateOf("Vegetarian") }
    var allergy by remember { mutableStateOf("") }

    ModalBottomSheet(
        onDismissRequest = vm::closeProfiles,
        containerColor = Color.White,
        shape = RoundedCornerShape(topStart = 24.dp, topEnd = 24.dp),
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
                    Text(
                        text = "Household Profiles",
                        fontSize = 20.sp,
                        fontWeight = FontWeight.ExtraBold,
                        color = BrandColors.TextPrimary,
                    )
                    Text(
                        text = "${vm.members.size} members • Personal preferences & allergy guard",
                        fontSize = 12.5.sp,
                        color = BrandColors.TextSecondary,
                    )
                }
                FilledTonalButton(
                    onClick = { addingMember = !addingMember },
                    colors = ButtonDefaults.filledTonalButtonColors(
                        containerColor = BrandColors.GreenSoftBg,
                        contentColor = BrandColors.GreenDark,
                    ),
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
                    OutlinedTextField(
                        value = name,
                        onValueChange = { name = it },
                        label = { Text("Member Name") },
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth(),
                    )
                    Spacer(Modifier.height(8.dp))
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        OutlinedTextField(
                            value = relation,
                            onValueChange = { relation = it },
                            label = { Text("Role (e.g., Sister)") },
                            singleLine = true,
                            modifier = Modifier.weight(1f),
                        )
                        OutlinedTextField(
                            value = allergy,
                            onValueChange = { allergy = it },
                            label = { Text("Allergy (optional)") },
                            singleLine = true,
                            modifier = Modifier.weight(1f),
                        )
                    }
                    Spacer(Modifier.height(8.dp))
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        listOf("Vegetarian", "Pure Veg", "Non-Veg").forEach { d ->
                            FilterChip(
                                selected = dietType == d,
                                onClick = { dietType = d },
                                label = { Text(d, fontSize = 12.sp) },
                            )
                        }
                    }
                    Spacer(Modifier.height(8.dp))
                    Button(
                        onClick = {
                            vm.addMember(name, relation, dietType, allergy)
                            name = ""; relation = ""; allergy = ""
                            addingMember = false
                        },
                        modifier = Modifier.fillMaxWidth(),
                        colors = ButtonDefaults.buttonColors(containerColor = BrandColors.GreenPrimary),
                        shape = RoundedCornerShape(10.dp),
                    ) {
                        Text("Save Household Member", fontWeight = FontWeight.Bold)
                    }
                }
            }

            vm.members.forEach { member ->
                DineCard(contentPadding = PaddingValues(13.dp)) {
                    Row(verticalAlignment = Alignment.Top) {
                        Box(
                            modifier = Modifier
                                .size(44.dp)
                                .clip(CircleShape)
                                .background(Color(member.avatarColorHex)),
                            contentAlignment = Alignment.Center,
                        ) {
                            Text(
                                text = member.avatarInitials,
                                fontSize = 15.sp,
                                fontWeight = FontWeight.Bold,
                                color = Color.White,
                            )
                        }
                        Spacer(Modifier.width(12.dp))
                        Column(modifier = Modifier.weight(1f)) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically,
                            ) {
                                Text(
                                    text = member.name,
                                    fontSize = 15.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = BrandColors.TextPrimary,
                                )
                                Box(
                                    modifier = Modifier
                                        .clip(RoundedCornerShape(12.dp))
                                        .background(BrandColors.GreenSoftBg)
                                        .padding(horizontal = 8.dp, vertical = 2.dp),
                                ) {
                                    Text(
                                        text = member.dietType,
                                        fontSize = 11.sp,
                                        fontWeight = FontWeight.SemiBold,
                                        color = BrandColors.GreenDark,
                                    )
                                }
                            }
                            Text(
                                text = member.relation,
                                fontSize = 12.sp,
                                color = BrandColors.TextSecondary,
                            )
                            Spacer(Modifier.height(6.dp))
                            FlowRow(
                                horizontalArrangement = Arrangement.spacedBy(6.dp),
                                verticalArrangement = Arrangement.spacedBy(5.dp),
                            ) {
                                member.preferences.forEach { pref ->
                                    Box(
                                        modifier = Modifier
                                            .clip(RoundedCornerShape(6.dp))
                                            .background(BrandColors.AvatarBg)
                                            .padding(horizontal = 7.dp, vertical = 2.5.dp),
                                    ) {
                                        Text(pref, fontSize = 11.sp, color = BrandColors.TextPrimary)
                                    }
                                }
                                member.allergies.forEach { alg ->
                                    Box(
                                        modifier = Modifier
                                            .clip(RoundedCornerShape(6.dp))
                                            .background(BrandColors.AmberBg)
                                            .border(0.8.dp, BrandColors.AmberBorder, RoundedCornerShape(6.dp))
                                            .padding(horizontal = 7.dp, vertical = 2.5.dp),
                                    ) {
                                        Text(
                                            "Allergy: $alg",
                                            fontSize = 11.sp,
                                            fontWeight = FontWeight.SemiBold,
                                            color = BrandColors.AmberText,
                                        )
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
    var selectedStoreId by remember { mutableStateOf(vm.stores.first().id) }

    ModalBottomSheet(
        onDismissRequest = vm::closeNearbyStores,
        containerColor = Color.White,
        shape = RoundedCornerShape(topStart = 24.dp, topEnd = 24.dp),
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp)
                .padding(bottom = 28.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            Text(
                text = "Nearby Grocery Stores",
                fontSize = 20.sp,
                fontWeight = FontWeight.ExtraBold,
                color = BrandColors.TextPrimary,
            )
            Text(
                text = "Matched with your shopping list & verified local deals",
                fontSize = 12.5.sp,
                color = BrandColors.TextSecondary,
            )

            StylizedStoreMapCanvas(
                stores = vm.stores,
                selectedStoreId = selectedStoreId,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(175.dp)
                    .border(1.dp, BrandColors.CardBorder, RoundedCornerShape(14.dp)),
            )

            vm.stores.forEach { store ->
                val isSelected = store.id == selectedStoreId
                DineCard(
                    borderColor = if (isSelected) BrandColors.GreenPrimary else BrandColors.CardBorder,
                    contentPadding = PaddingValues(13.dp),
                    onClick = { selectedStoreId = store.id },
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.Top,
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Text(
                                    text = store.name,
                                    fontSize = 15.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = BrandColors.TextPrimary,
                                )
                                if (store.isVerifiedPartner) {
                                    Spacer(Modifier.width(5.dp))
                                    Icon(
                                        Icons.Rounded.Verified,
                                        contentDescription = "Verified",
                                        tint = BrandColors.GreenPrimary,
                                        modifier = Modifier.size(16.dp),
                                    )
                                }
                            }
                            Spacer(Modifier.height(2.dp))
                            Text(
                                text = "${store.address} • ${store.distanceLabel}",
                                fontSize = 12.sp,
                                color = BrandColors.TextSecondary,
                            )
                            Spacer(Modifier.height(4.dp))
                            Text(
                                text = "${store.availableItems}/${store.totalNeeded} list items • Est. ₹${store.estimatedTotal} • ${store.openHours}",
                                fontSize = 12.sp,
                                fontWeight = FontWeight.Medium,
                                color = BrandColors.GreenDark,
                            )
                        }
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(Icons.Rounded.Star, null, tint = BrandColors.AmberIcon, modifier = Modifier.size(15.dp))
                            Spacer(Modifier.width(2.dp))
                            Text("${store.rating}", fontSize = 12.5.sp, fontWeight = FontWeight.Bold)
                        }
                    }

                    Spacer(Modifier.height(10.dp))
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        Button(
                            onClick = {
                                vm.showMessage("Navigation preview opened for ${store.name} (${store.distanceLabel})")
                                vm.closeNearbyStores()
                            },
                            colors = ButtonDefaults.buttonColors(containerColor = BrandColors.GreenPrimary),
                            shape = RoundedCornerShape(10.dp),
                            contentPadding = PaddingValues(horizontal = 14.dp, vertical = 6.dp),
                            modifier = Modifier.height(36.dp),
                        ) {
                            Icon(Icons.Outlined.LocationOn, null, modifier = Modifier.size(15.dp))
                            Spacer(Modifier.width(4.dp))
                            Text("Directions", fontSize = 12.5.sp, fontWeight = FontWeight.Bold)
                        }
                        OutlinedButton(
                            onClick = {
                                vm.showMessage("${store.activeDeals} verified discounts active at ${store.name}")
                                vm.closeNearbyStores()
                                vm.selectTab(MainTab.DEALS)
                            },
                            border = BorderStroke(1.dp, BrandColors.GreenPrimary),
                            shape = RoundedCornerShape(10.dp),
                            contentPadding = PaddingValues(horizontal = 12.dp, vertical = 6.dp),
                            modifier = Modifier.height(36.dp),
                        ) {
                            Text(
                                "${store.activeDeals} Active Deals",
                                fontSize = 12.sp,
                                color = BrandColors.GreenDark,
                                fontWeight = FontWeight.SemiBold,
                            )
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
    var scannerMode by remember { mutableStateOf(vm.startScannerMode) }
    var name by remember { mutableStateOf("") }
    var quantity by remember { mutableStateOf("500g") }
    var expiryText by remember { mutableStateOf("5") }
    var category by remember { mutableStateOf(PantryCategory.PRODUCE) }

    val infiniteTransition = rememberInfiniteTransition(label = "scan")
    val scanLineY by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(1400, easing = LinearEasing),
            repeatMode = RepeatMode.Reverse,
        ),
        label = "scanLine",
    )

    ModalBottomSheet(
        onDismissRequest = vm::closeAddItem,
        containerColor = Color.White,
        shape = RoundedCornerShape(topStart = 24.dp, topEnd = 24.dp),
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp)
                .padding(bottom = 28.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            Text(
                text = "Add to Pantry Inventory",
                fontSize = 20.sp,
                fontWeight = FontWeight.ExtraBold,
                color = BrandColors.TextPrimary,
            )

            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                FilterChip(
                    selected = scannerMode,
                    onClick = { scannerMode = true },
                    label = { Text("Quick Scan") },
                    leadingIcon = { Icon(Icons.Outlined.QrCodeScanner, null, Modifier.size(16.dp)) },
                )
                FilterChip(
                    selected = !scannerMode,
                    onClick = { scannerMode = false },
                    label = { Text("Manual Entry") },
                    leadingIcon = { Icon(Icons.Rounded.Edit, null, Modifier.size(16.dp)) },
                )
            }

            if (scannerMode) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(140.dp)
                        .clip(RoundedCornerShape(16.dp))
                        .background(Color(0xFF0F172A)),
                    contentAlignment = Alignment.Center,
                ) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth(0.75f)
                            .height(86.dp)
                            .border(2.dp, BrandColors.GreenPrimary, RoundedCornerShape(12.dp)),
                    )
                    Box(
                        modifier = Modifier
                            .fillMaxWidth(0.70f)
                            .height(2.5.dp)
                            .align(Alignment.TopCenter)
                            .offset(y = (28 + (scanLineY * 80)).dp)
                            .background(Color(0xFF4ADE80)),
                    )
                    Text(
                        text = "Demo Scanner • Point at barcode or tap preset",
                        color = Color.White.copy(alpha = 0.85f),
                        fontSize = 11.5.sp,
                        modifier = Modifier
                            .align(Alignment.BottomCenter)
                            .padding(bottom = 8.dp),
                    )
                }

                Text("Quick-fill sample scans:", fontSize = 12.5.sp, fontWeight = FontWeight.SemiBold, color = BrandColors.TextSecondary)
                FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    listOf(
                        Triple("Onions", PantryCategory.PRODUCE, "1 kg"),
                        Triple("Fresh Coriander", PantryCategory.PRODUCE, "1 bunch"),
                        Triple("Amul Paneer", PantryCategory.DAIRY, "200g"),
                        Triple("Toor Dal", PantryCategory.GRAINS_DAL, "1 kg"),
                    ).forEach { (itemName, cat, qty) ->
                        AssistChip(
                            onClick = {
                                name = itemName
                                category = cat
                                quantity = qty
                                scannerMode = false
                            },
                            label = { Text(itemName, fontSize = 12.sp) },
                        )
                    }
                }
            }

            OutlinedTextField(
                value = name,
                onValueChange = { name = it },
                label = { Text("Ingredient / Product Name") },
                placeholder = { Text("e.g., Fresh Spinach, Onions") },
                singleLine = true,
                modifier = Modifier.fillMaxWidth(),
            )

            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                OutlinedTextField(
                    value = quantity,
                    onValueChange = { quantity = it },
                    label = { Text("Quantity") },
                    singleLine = true,
                    modifier = Modifier.weight(1f),
                )
                OutlinedTextField(
                    value = expiryText,
                    onValueChange = { expiryText = it.filter { ch -> ch.isDigit() } },
                    label = { Text("Expiry (days)") },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                    singleLine = true,
                    modifier = Modifier.weight(1f),
                )
            }

            Text("Category", fontSize = 12.5.sp, fontWeight = FontWeight.SemiBold, color = BrandColors.TextSecondary)
            FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                listOf(
                    PantryCategory.PRODUCE,
                    PantryCategory.GRAINS_DAL,
                    PantryCategory.DAIRY,
                    PantryCategory.SPICES,
                ).forEach { cat ->
                    FilterChip(
                        selected = category == cat,
                        onClick = { category = cat },
                        label = { Text(cat.label, fontSize = 12.sp) },
                    )
                }
            }

            Button(
                onClick = {
                    val exp = expiryText.toIntOrNull()
                    vm.addPantryItem(name.ifBlank { "Fresh Onions" }, category, quantity, exp)
                    vm.closeAddItem()
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(50.dp),
                shape = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.buttonColors(containerColor = BrandColors.GreenPrimary),
            ) {
                Text("Save to Pantry Inventory", fontSize = 14.5.sp, fontWeight = FontWeight.Bold)
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MealDetailBottomSheet(meal: MealItem, vm: DineSheetonViewModel) {
    val missing = meal.ingredients.filter { !it.available }

    ModalBottomSheet(
        onDismissRequest = vm::closeMealDetail,
        containerColor = Color.White,
        shape = RoundedCornerShape(topStart = 24.dp, topEnd = 24.dp),
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp)
                .padding(bottom = 28.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Image(
                    painter = painterResource(id = meal.imageRes),
                    contentDescription = meal.title,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier
                        .size(76.dp)
                        .clip(RoundedCornerShape(14.dp)),
                )
                Spacer(Modifier.width(12.dp))
                Column(modifier = Modifier.weight(1f)) {
                    Text("${meal.slot} • ${meal.time}", fontSize = 12.sp, color = BrandColors.TextSecondary)
                    Text(meal.title, fontSize = 18.sp, fontWeight = FontWeight.ExtraBold, color = BrandColors.TextPrimary)
                    Text("${meal.calories} kcal • ${meal.proteinG}g protein • ${meal.carbsG}g carbs", fontSize = 12.sp, color = BrandColors.GreenDark)
                }
            }

            VerifiedGreenPill(text = meal.allergenNote)

            Text("Ingredient Check vs. Pantry", fontSize = 15.sp, fontWeight = FontWeight.Bold, color = BrandColors.TextPrimary)
            meal.ingredients.forEach { ing ->
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            imageVector = if (ing.available) Icons.Rounded.CheckCircle else Icons.Rounded.WarningAmber,
                            contentDescription = null,
                            tint = if (ing.available) BrandColors.GreenPrimary else BrandColors.AmberIcon,
                            modifier = Modifier.size(17.dp),
                        )
                        Spacer(Modifier.width(8.dp))
                        Text(ing.name, fontSize = 13.5.sp, color = BrandColors.TextPrimary)
                    }
                    Text(
                        text = if (ing.available) "${ing.quantity} • In Pantry" else "${ing.quantity} • Missing",
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Medium,
                        color = if (ing.available) BrandColors.GreenDark else BrandColors.AmberText,
                    )
                }
            }

            Text("Quick Prep Steps", fontSize = 15.sp, fontWeight = FontWeight.Bold, color = BrandColors.TextPrimary)
            meal.quickSteps.forEachIndexed { idx, step ->
                Text(
                    text = "${idx + 1}. $step",
                    fontSize = 13.sp,
                    color = BrandColors.TextSecondary,
                    lineHeight = 19.sp,
                )
            }

            if (missing.isNotEmpty()) {
                Button(
                    onClick = {
                        missing.forEach {
                            vm.addShoppingItem(it.name, it.quantity, "Required for ${meal.slot} (${meal.title})")
                        }
                        vm.closeMealDetail()
                        vm.selectTab(MainTab.LIST)
                    },
                    modifier = Modifier.fillMaxWidth().height(48.dp),
                    shape = RoundedCornerShape(12.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = BrandColors.GreenPrimary),
                ) {
                    Text("View ${missing.size} Missing on Shopping List", fontWeight = FontWeight.Bold)
                }
            } else {
                Button(
                    onClick = vm::closeMealDetail,
                    modifier = Modifier.fillMaxWidth().height(48.dp),
                    shape = RoundedCornerShape(12.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = BrandColors.GreenPrimary),
                ) {
                    Text("All Ingredients Ready!", fontWeight = FontWeight.Bold)
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DealDetailBottomSheet(deal: VerifiedDeal, vm: DineSheetonViewModel) {
    ModalBottomSheet(
        onDismissRequest = vm::closeDealDetail,
        containerColor = Color.White,
        shape = RoundedCornerShape(topStart = 24.dp, topEnd = 24.dp),
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp)
                .padding(bottom = 28.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Image(
                    painter = painterResource(id = deal.imageRes),
                    contentDescription = deal.productName,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier
                        .size(72.dp)
                        .clip(RoundedCornerShape(14.dp))
                        .border(1.dp, BrandColors.CardBorder, RoundedCornerShape(14.dp)),
                )
                Spacer(Modifier.width(12.dp))
                Column(modifier = Modifier.weight(1f)) {
                    Text(deal.productName, fontSize = 17.sp, fontWeight = FontWeight.ExtraBold, color = BrandColors.TextPrimary)
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text("₹${deal.price}", fontSize = 18.sp, fontWeight = FontWeight.ExtraBold, color = BrandColors.GreenDark)
                        Spacer(Modifier.width(6.dp))
                        Text("₹${deal.originalPrice}", fontSize = 13.5.sp, color = BrandColors.TextMuted, textDecoration = TextDecoration.LineThrough)
                        Text(" • ${deal.savingsLabel}", fontSize = 13.sp, color = BrandColors.OrangeAccent, fontWeight = FontWeight.Bold)
                    }
                    Text("${deal.storeName} • ${deal.distanceLabel}", fontSize = 12.sp, color = BrandColors.TextSecondary)
                }
            }

            VerifiedGreenPill(text = deal.badgeText)

            DineCard(contentPadding = PaddingValues(13.dp)) {
                Text("Batch & Product Safety Details", fontSize = 14.sp, fontWeight = FontWeight.Bold, color = BrandColors.TextPrimary)
                Spacer(Modifier.height(8.dp))
                SafetyInfoRow("Batch Number", deal.batchNumber)
                SafetyInfoRow("Mfg / Harvest", deal.mfgDate)
                SafetyInfoRow("Best Before / Expiry", deal.expiryDate)
                SafetyInfoRow("FSSAI Verification", deal.fssaiLicense)
                Spacer(Modifier.height(6.dp))
                AmberAlertBanner(text = deal.storageNote)
            }

            Button(
                onClick = { vm.claimDeal(deal) },
                modifier = Modifier.fillMaxWidth().height(50.dp),
                shape = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.buttonColors(containerColor = BrandColors.GreenPrimary),
            ) {
                Text("Claim Deal (₹${deal.price}) & Add to Pantry", fontWeight = FontWeight.Bold)
            }
        }
    }
}

@Composable
private fun SafetyInfoRow(label: String, value: String) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 3.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
    ) {
        Text(label, fontSize = 12.5.sp, color = BrandColors.TextSecondary)
        Text(value, fontSize = 12.5.sp, fontWeight = FontWeight.SemiBold, color = BrandColors.TextPrimary)
    }
}

@Composable
fun EditBudgetDialog(vm: DineSheetonViewModel) {
    var input by remember { mutableStateOf(vm.monthlyBudget.toString()) }
    AlertDialog(
        onDismissRequest = vm::closeBudgetDialog,
        containerColor = Color.White,
        title = { Text("Set Monthly Grocery Budget", fontWeight = FontWeight.Bold) },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text("Currently spent: ₹${formatInr(vm.monthlySpent)}", fontSize = 13.sp, color = BrandColors.TextSecondary)
                OutlinedTextField(
                    value = input,
                    onValueChange = { input = it.filter { ch -> ch.isDigit() } },
                    label = { Text("Budget limit (₹)") },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                    singleLine = true,
                )
            }
        },
        confirmButton = {
            TextButton(onClick = { vm.updateBudget(input.toIntOrNull() ?: vm.monthlyBudget) }) {
                Text("Save", color = BrandColors.GreenPrimary, fontWeight = FontWeight.Bold)
            }
        },
        dismissButton = {
            TextButton(onClick = vm::closeBudgetDialog) {
                Text("Cancel", color = BrandColors.TextSecondary)
            }
        },
    )
}

@Composable
fun ShareListDialog(vm: DineSheetonViewModel) {
    val context = LocalContext.current
    val clipboard = LocalClipboardManager.current
    val shareText = vm.buildShareText()

    AlertDialog(
        onDismissRequest = vm::closeShareDialog,
        containerColor = Color.White,
        title = { Text("Share Smart Shopping List", fontWeight = FontWeight.Bold) },
        text = {
            Surface(
                shape = RoundedCornerShape(12.dp),
                color = BrandColors.BackgroundLight,
                border = BorderStroke(1.dp, BrandColors.CardBorder),
            ) {
                Text(
                    text = shareText,
                    fontSize = 12.5.sp,
                    color = BrandColors.TextPrimary,
                    lineHeight = 18.sp,
                    modifier = Modifier.padding(12.dp),
                )
            }
        },
        confirmButton = {
            TextButton(
                onClick = {
                    val intent = Intent(Intent.ACTION_SEND).apply {
                        type = "text/plain"
                        putExtra(Intent.EXTRA_TEXT, shareText)
                    }
                    context.startActivity(Intent.createChooser(intent, "Share Shopping List"))
                    vm.closeShareDialog()
                },
            ) {
                Text("Share via App", color = BrandColors.GreenPrimary, fontWeight = FontWeight.Bold)
            }
        },
        dismissButton = {
            TextButton(
                onClick = {
                    clipboard.setText(AnnotatedString(shareText))
                    vm.showMessage("Shopping list copied to clipboard!")
                    vm.closeShareDialog()
                },
            ) {
                Text("Copy", color = BrandColors.TextSecondary)
            }
        },
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LoginBottomSheet(vm: DineSheetonViewModel) {
    var phone by remember { mutableStateOf("+91 98765 43210") }

    ModalBottomSheet(
        onDismissRequest = vm::closeLoginSheet,
        containerColor = Color.White,
        shape = RoundedCornerShape(topStart = 24.dp, topEnd = 24.dp),
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp)
                .padding(bottom = 28.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            Text("Welcome Back", fontSize = 21.sp, fontWeight = FontWeight.ExtraBold, color = BrandColors.TextPrimary)
            Text("Sign in to sync your Sharma Household meals & pantry list.", fontSize = 13.sp, color = BrandColors.TextSecondary)
            OutlinedTextField(
                value = phone,
                onValueChange = { phone = it },
                label = { Text("Mobile Number or Email") },
                singleLine = true,
                modifier = Modifier.fillMaxWidth(),
            )
            Button(
                onClick = {
                    vm.closeLoginSheet()
                    vm.completeOnboarding()
                    vm.showMessage("Signed in as Priya Sharma (Household Admin)")
                },
                modifier = Modifier.fillMaxWidth().height(50.dp),
                shape = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.buttonColors(containerColor = BrandColors.GreenPrimary),
            ) {
                Text("Continue to DineSheeton", fontWeight = FontWeight.Bold)
            }
        }
    }
}
