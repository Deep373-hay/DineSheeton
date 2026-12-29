package com.dinesheeton.app.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.dinesheeton.app.BuildConfig
import com.dinesheeton.app.data.DineSheetonViewModel
import com.dinesheeton.app.data.TeamMemberCredit
import com.dinesheeton.app.ui.components.BrandMark
import com.dinesheeton.app.ui.components.DineCard
import com.dinesheeton.app.ui.components.GlossyGreenButton
import com.dinesheeton.app.ui.theme.AccentStyle
import com.dinesheeton.app.ui.theme.AppThemeMode
import com.dinesheeton.app.ui.theme.GlassTheme

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TeamCreditsBottomSheet(vm: DineSheetonViewModel) {
    val p = GlassTheme.palette
    val context = LocalContext.current
    var devInput by remember(vm.customDeveloperName) { mutableStateOf(vm.customDeveloperName) }
    var editingMember by remember { mutableStateOf<TeamMemberCredit?>(null) }

    ModalBottomSheet(
        onDismissRequest = vm::closeTeamCredits,
        containerColor = p.sheetBg,
        shape = RoundedCornerShape(topStart = 28.dp, topEnd = 28.dp),
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 18.dp)
                .padding(bottom = 30.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            // Top Identity Card
            DineCard(contentPadding = PaddingValues(14.dp), strong = true) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    BrandMark(size = 50.dp)
                    Spacer(Modifier.width(12.dp))
                    Column(modifier = Modifier.weight(1f)) {
                        Text("Dinecision", fontSize = 20.sp, fontWeight = FontWeight.ExtraBold, color = p.textPrimary)
                        Text("v${BuildConfig.VERSION_NAME} · ${BuildConfig.APPLICATION_ID}", fontSize = 11.sp, color = p.textSecondary)
                        Spacer(Modifier.height(2.dp))
                        Text(vm.developerCreditLabel, fontSize = 12.5.sp, fontWeight = FontWeight.Bold, color = p.accent)
                    }
                }
            }

            // Live Appearance & Per-Phone Wallpaper Sync Card!
            DineCard(contentPadding = PaddingValues(14.dp)) {
                Text("Appearance & Glass Theme", fontSize = 14.sp, fontWeight = FontWeight.Bold, color = p.textPrimary)
                Text(
                    "Changes instantly between Light & Dark glass. \"Phone\" syncs with each phone's own wallpaper color.",
                    fontSize = 11.5.sp,
                    color = p.textSecondary,
                    lineHeight = 16.sp,
                )
                Spacer(Modifier.height(10.dp))

                // Auto / Light / Dark segmented glass control
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(14.dp))
                        .background(p.trackBg)
                        .padding(3.dp),
                    horizontalArrangement = Arrangement.spacedBy(4.dp),
                ) {
                    AppThemeMode.entries.forEach { mode ->
                        val selected = vm.themeMode == mode
                        Box(
                            modifier = Modifier
                                .weight(1f)
                                .clip(RoundedCornerShape(11.dp))
                                .background(if (selected) p.accent else Color.Transparent)
                                .clickable { vm.updateThemeMode(mode) }
                                .padding(vertical = 8.dp),
                            contentAlignment = Alignment.Center,
                        ) {
                            Text(
                                text = mode.label,
                                fontSize = 12.5.sp,
                                fontWeight = if (selected) FontWeight.Bold else FontWeight.Medium,
                                color = if (selected) p.onAccent else p.textPrimary,
                            )
                        }
                    }
                }

                Spacer(Modifier.height(10.dp))
                Text("Glass Color Tint", fontSize = 11.5.sp, fontWeight = FontWeight.SemiBold, color = p.textSecondary)
                Spacer(Modifier.height(6.dp))
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    AccentStyle.entries.forEach { style ->
                        val selected = vm.accentStyle == style
                        val swatch = when (style) {
                            AccentStyle.WALLPAPER -> p.orbTwo
                            AccentStyle.BOTANICAL -> Color(0xFF15803D)
                            AccentStyle.TERRACOTTA -> Color(0xFFC2410C)
                            AccentStyle.COASTAL -> Color(0xFF0369A1)
                        }
                        Column(
                            modifier = Modifier
                                .weight(1f)
                                .clip(RoundedCornerShape(12.dp))
                                .background(if (selected) p.accentSoftBg else p.trackBg)
                                .border(
                                    1.2.dp,
                                    if (selected) p.accent else Color.Transparent,
                                    RoundedCornerShape(12.dp),
                                )
                                .clickable { vm.updateAccentStyle(style) }
                                .padding(vertical = 8.dp),
                            horizontalAlignment = Alignment.CenterHorizontally,
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(16.dp)
                                    .clip(CircleShape)
                                    .background(swatch)
                                    .border(1.5.dp, Color.White.copy(alpha = 0.7f), CircleShape),
                            )
                            Spacer(Modifier.height(4.dp))
                            Text(
                                text = style.label,
                                fontSize = 11.sp,
                                fontWeight = if (selected) FontWeight.Bold else FontWeight.Medium,
                                color = p.textPrimary,
                            )
                        }
                    }
                }
            }

            // Custom "Developed by" Editor
            DineCard(contentPadding = PaddingValues(14.dp)) {
                Text("Presenter Credit", fontSize = 14.sp, fontWeight = FontWeight.Bold, color = p.textPrimary)
                Text(
                    "Default is \"Deep\". Any teammate can type their own name — saved on this device.",
                    fontSize = 11.5.sp,
                    color = p.textSecondary,
                )
                Spacer(Modifier.height(10.dp))
                OutlinedTextField(
                    value = devInput,
                    onValueChange = { devInput = it },
                    label = { Text("Developer / Presenter Name") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp),
                )
                Spacer(Modifier.height(8.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween,
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier.clickable { vm.toggleTeamBadgeMode(!vm.showTeamBadgeMode) },
                    ) {
                        Checkbox(
                            checked = vm.showTeamBadgeMode,
                            onCheckedChange = vm::toggleTeamBadgeMode,
                            colors = CheckboxDefaults.colors(checkedColor = p.accent, checkmarkColor = p.onAccent),
                        )
                        Text("Show \"Team · 6\"", fontSize = 12.5.sp, color = p.textPrimary)
                    }
                    Button(
                        onClick = { vm.updateCustomDeveloperName(devInput, setTeamMode = false) },
                        colors = ButtonDefaults.buttonColors(containerColor = p.accent),
                        shape = RoundedCornerShape(10.dp),
                        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp),
                    ) {
                        Text("Save", fontWeight = FontWeight.Bold, fontSize = 13.sp, color = p.onAccent)
                    }
                }
            }

            // 6-Member Group Roster
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Column {
                    Text("Presentation Team (6)", fontSize = 15.sp, fontWeight = FontWeight.ExtraBold, color = p.textPrimary)
                    Text("Tap a member to set active presenter", fontSize = 11.5.sp, color = p.textSecondary)
                }
                TextButton(onClick = vm::resetTeamDefaults) {
                    Text("Reset", fontSize = 12.sp, color = p.textSecondary)
                }
            }

            vm.teamMembers.forEach { member ->
                val isActive = !vm.showTeamBadgeMode && vm.customDeveloperName.equals(member.name, ignoreCase = true)
                DineCard(
                    cornerRadius = 14.dp,
                    borderColor = if (isActive) p.accent else null,
                    contentPadding = PaddingValues(horizontal = 12.dp, vertical = 10.dp),
                    onClick = {
                        devInput = member.name
                        vm.updateCustomDeveloperName(member.name, setTeamMode = false)
                    },
                ) {
                    Row(modifier = Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
                        Box(
                            modifier = Modifier
                                .size(38.dp)
                                .clip(CircleShape)
                                .background(Color(member.colorHex)),
                            contentAlignment = Alignment.Center,
                        ) {
                            Text(member.initials, fontSize = 13.sp, fontWeight = FontWeight.Bold, color = Color.White)
                        }
                        Spacer(Modifier.width(10.dp))
                        Column(modifier = Modifier.weight(1f)) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Text(member.name, fontSize = 14.sp, fontWeight = FontWeight.Bold, color = p.textPrimary)
                                if (isActive) {
                                    Spacer(Modifier.width(6.dp))
                                    Box(
                                        modifier = Modifier
                                            .clip(RoundedCornerShape(8.dp))
                                            .background(p.accentSoftBg)
                                            .padding(horizontal = 6.dp, vertical = 1.5.dp),
                                    ) {
                                        Text("Active", fontSize = 10.sp, fontWeight = FontWeight.Bold, color = p.accentDeep)
                                    }
                                }
                            }
                            Text("Slot ${member.slot} · ${member.role}", fontSize = 11.5.sp, color = p.textSecondary)
                        }
                        IconButton(onClick = { editingMember = member }, modifier = Modifier.size(34.dp)) {
                            Icon(Icons.Rounded.Edit, "Edit Member", tint = p.accent, modifier = Modifier.size(17.dp))
                        }
                    }
                }
            }

            // App Updates Card
            DineCard(contentPadding = PaddingValues(14.dp)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Box(
                        modifier = Modifier
                            .size(36.dp)
                            .clip(RoundedCornerShape(10.dp))
                            .background(Brush.linearGradient(listOf(p.accentStrong, p.accent))),
                        contentAlignment = Alignment.Center,
                    ) {
                        Icon(Icons.Rounded.SystemUpdate, null, tint = p.onAccent, modifier = Modifier.size(19.dp))
                    }
                    Spacer(Modifier.width(10.dp))
                    Column {
                        Text("App Updates", fontSize = 14.sp, fontWeight = FontWeight.Bold, color = p.textPrimary)
                        Text("Safe GitHub check · Keeps your data intact", fontSize = 11.sp, color = p.textSecondary)
                    }
                }
                Spacer(Modifier.height(8.dp))
                Text(
                    text = vm.updateStatusText,
                    fontSize = 12.sp,
                    color = if (vm.availableUpdate != null) p.dealOrange else p.textSecondary,
                )
                Spacer(Modifier.height(10.dp))
                if (vm.availableUpdate != null) {
                    GlossyGreenButton(
                        text = "Download ${vm.availableUpdate!!.tagName}",
                        leadingIcon = Icons.Rounded.Download,
                        onClick = { vm.startInAppUpdate(context) },
                        height = 46.dp,
                    )
                } else {
                    OutlinedButton(
                        onClick = { vm.checkForUpdates(silent = false) },
                        enabled = !vm.isCheckingUpdate,
                        modifier = Modifier.fillMaxWidth().height(44.dp),
                        shape = RoundedCornerShape(12.dp),
                        border = BorderStroke(1.2.dp, p.accentBorder),
                    ) {
                        if (vm.isCheckingUpdate) {
                            CircularProgressIndicator(modifier = Modifier.size(16.dp), strokeWidth = 2.dp, color = p.accent)
                            Spacer(Modifier.width(8.dp))
                            Text("Checking…", color = p.textPrimary, fontWeight = FontWeight.Bold)
                        } else {
                            Icon(Icons.Rounded.Refresh, null, tint = p.accent, modifier = Modifier.size(18.dp))
                            Spacer(Modifier.width(6.dp))
                            Text("Check for Updates", color = p.textPrimary, fontWeight = FontWeight.Bold)
                        }
                    }
                }
            }
        }
    }

    editingMember?.let { member ->
        var editName by remember(member) { mutableStateOf(member.name) }
        var editRole by remember(member) { mutableStateOf(member.role) }
        AlertDialog(
            onDismissRequest = { editingMember = null },
            containerColor = p.sheetBg,
            title = { Text("Edit Member ${member.slot}", fontWeight = FontWeight.Bold, color = p.textPrimary) },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    OutlinedTextField(value = editName, onValueChange = { editName = it }, label = { Text("Full Name") }, singleLine = true)
                    OutlinedTextField(value = editRole, onValueChange = { editRole = it }, label = { Text("Role") }, singleLine = true)
                }
            },
            confirmButton = {
                TextButton(onClick = { vm.updateTeamMember(member.slot, editName, editRole); editingMember = null }) {
                    Text("Save", color = p.accent, fontWeight = FontWeight.Bold)
                }
            },
            dismissButton = {
                TextButton(onClick = { editingMember = null }) {
                    Text("Cancel", color = p.textSecondary)
                }
            },
        )
    }
}

@Composable
fun InAppUpdateDialog(vm: DineSheetonViewModel) {
    val p = GlassTheme.palette
    val info = vm.availableUpdate ?: return
    val context = LocalContext.current
    val sizeMb = if (info.sizeBytes > 0) String.format("%.1f MB", info.sizeBytes / (1024f * 1024f)) else ""

    AlertDialog(
        onDismissRequest = vm::dismissUpdateDialog,
        containerColor = p.sheetBg,
        title = {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(Icons.Rounded.SystemUpdate, null, tint = p.accent)
                Spacer(Modifier.width(8.dp))
                Text("Update · ${info.tagName}", fontWeight = FontWeight.ExtraBold, fontSize = 17.sp, color = p.textPrimary)
            }
        },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text(
                    "New Dinecision build available ($sizeMb). Download and install right over your existing app — saved names stay intact.",
                    fontSize = 13.sp,
                    color = p.textSecondary,
                )
                if (info.notes.isNotBlank()) {
                    Surface(
                        color = p.accentSoftBg,
                        shape = RoundedCornerShape(10.dp),
                        border = BorderStroke(0.8.dp, p.accentBorder),
                    ) {
                        Text(info.notes.take(260), fontSize = 11.5.sp, color = p.accentDeep, modifier = Modifier.padding(10.dp))
                    }
                }
            }
        },
        confirmButton = {
            TextButton(onClick = { vm.startInAppUpdate(context) }) {
                Text("Download Update", color = p.accent, fontWeight = FontWeight.ExtraBold)
            }
        },
        dismissButton = {
            TextButton(onClick = vm::dismissUpdateDialog) {
                Text("Later", color = p.textSecondary)
            }
        },
    )
}
