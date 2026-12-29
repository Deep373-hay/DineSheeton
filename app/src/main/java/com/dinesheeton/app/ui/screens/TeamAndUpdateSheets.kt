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
import com.dinesheeton.app.ui.components.DineProgressBar
import com.dinesheeton.app.ui.components.GlossyGreenButton
import com.dinesheeton.app.ui.theme.BrandColors

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TeamCreditsBottomSheet(vm: DineSheetonViewModel) {
    val context = LocalContext.current
    var devInput by remember(vm.customDeveloperName) { mutableStateOf(vm.customDeveloperName) }
    var editingMember by remember { mutableStateOf<TeamMemberCredit?>(null) }

    ModalBottomSheet(
        onDismissRequest = vm::closeTeamCredits,
        containerColor = Color(0xFFF6FBF8),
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
            // Top Brand Identity Card
            DineCard(contentPadding = PaddingValues(14.dp)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    BrandMark(size = 52.dp)
                    Spacer(Modifier.width(12.dp))
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = "Dinecision",
                            fontSize = 20.sp,
                            fontWeight = FontWeight.ExtraBold,
                            color = BrandColors.GreenDeep,
                        )
                        Text(
                            text = "v${BuildConfig.VERSION_NAME} • ${BuildConfig.APPLICATION_ID}",
                            fontSize = 11.5.sp,
                            color = BrandColors.TextSecondary,
                        )
                        Spacer(Modifier.height(3.dp))
                        Text(
                            text = vm.developerCreditLabel,
                            fontSize = 12.5.sp,
                            fontWeight = FontWeight.Bold,
                            color = BrandColors.GreenPrimary,
                        )
                    }
                }
            }

            // Custom "Developed by" Name Editor (Persisted in SharedPreferences!)
            DineCard(contentPadding = PaddingValues(14.dp)) {
                Text(
                    text = "Custom \"Developed by\" Credit",
                    fontSize = 14.5.sp,
                    fontWeight = FontWeight.Bold,
                    color = BrandColors.TextPrimary,
                )
                Text(
                    text = "Any of the 6 presenters can set their own name here — saved automatically on this phone!",
                    fontSize = 12.sp,
                    color = BrandColors.TextSecondary,
                    lineHeight = 17.sp,
                )
                Spacer(Modifier.height(10.dp))
                OutlinedTextField(
                    value = devInput,
                    onValueChange = { devInput = it },
                    label = { Text("Enter presenter / developer name") },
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
                        modifier = Modifier.clickable {
                            vm.toggleTeamBadgeMode(!vm.showTeamBadgeMode)
                        },
                    ) {
                        Checkbox(
                            checked = vm.showTeamBadgeMode,
                            onCheckedChange = vm::toggleTeamBadgeMode,
                            colors = CheckboxDefaults.colors(checkedColor = BrandColors.GreenPrimary),
                        )
                        Text("Show \"Team (6 Members)\"", fontSize = 12.5.sp, color = BrandColors.TextPrimary)
                    }
                    Button(
                        onClick = { vm.updateCustomDeveloperName(devInput, setTeamMode = false) },
                        colors = ButtonDefaults.buttonColors(containerColor = BrandColors.GreenPrimary),
                        shape = RoundedCornerShape(10.dp),
                        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp),
                    ) {
                        Text("Save", fontWeight = FontWeight.Bold, fontSize = 13.sp)
                    }
                }
            }

            // 6-Member Presentation Group Roster
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Column {
                    Text(
                        text = "Presentation Team (6 Members)",
                        fontSize = 15.5.sp,
                        fontWeight = FontWeight.ExtraBold,
                        color = BrandColors.TextPrimary,
                    )
                    Text(
                        text = "Tap a name to set as active presenter, or edit icon to rename",
                        fontSize = 11.5.sp,
                        color = BrandColors.TextSecondary,
                    )
                }
                TextButton(onClick = vm::resetTeamDefaults) {
                    Text("Reset", fontSize = 12.sp, color = BrandColors.TextSecondary)
                }
            }

            vm.teamMembers.forEach { member ->
                val isActivePresenter = !vm.showTeamBadgeMode && vm.customDeveloperName.equals(member.name, ignoreCase = true)
                DineCard(
                    cornerRadius = 14.dp,
                    borderColor = if (isActivePresenter) BrandColors.GreenPrimary else null,
                    contentPadding = PaddingValues(horizontal = 12.dp, vertical = 10.dp),
                    onClick = {
                        devInput = member.name
                        vm.updateCustomDeveloperName(member.name, setTeamMode = false)
                    },
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        Box(
                            modifier = Modifier
                                .size(38.dp)
                                .clip(CircleShape)
                                .background(Color(member.colorHex)),
                            contentAlignment = Alignment.Center,
                        ) {
                            Text(
                                text = member.initials,
                                fontSize = 13.sp,
                                fontWeight = FontWeight.Bold,
                                color = Color.White,
                            )
                        }
                        Spacer(Modifier.width(10.dp))
                        Column(modifier = Modifier.weight(1f)) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Text(
                                    text = member.name,
                                    fontSize = 14.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = BrandColors.TextPrimary,
                                )
                                if (isActivePresenter) {
                                    Spacer(Modifier.width(6.dp))
                                    Box(
                                        modifier = Modifier
                                            .clip(RoundedCornerShape(8.dp))
                                            .background(BrandColors.GreenPillBg)
                                            .padding(horizontal = 6.dp, vertical = 1.5.dp),
                                    ) {
                                        Text(
                                            text = "Active",
                                            fontSize = 10.sp,
                                            fontWeight = FontWeight.Bold,
                                            color = BrandColors.GreenDeep,
                                        )
                                    }
                                }
                            }
                            Text(
                                text = "Slot ${member.slot} • ${member.role}",
                                fontSize = 11.5.sp,
                                color = BrandColors.TextSecondary,
                            )
                        }
                        IconButton(
                            onClick = { editingMember = member },
                            modifier = Modifier.size(34.dp),
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.Edit,
                                contentDescription = "Edit Member",
                                tint = BrandColors.GreenPrimary,
                                modifier = Modifier.size(18.dp),
                            )
                        }
                    }
                }
            }

            // In-App GitHub Releases Auto-Updater Card
            DineCard(contentPadding = PaddingValues(14.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Box(
                            modifier = Modifier
                                .size(36.dp)
                                .clip(RoundedCornerShape(10.dp))
                                .background(
                                    Brush.linearGradient(listOf(BrandColors.GreenBright, BrandColors.GreenDark)),
                                ),
                            contentAlignment = Alignment.Center,
                        ) {
                            Icon(Icons.Rounded.SystemUpdate, null, tint = Color.White, modifier = Modifier.size(20.dp))
                        }
                        Spacer(Modifier.width(10.dp))
                        Column {
                            Text("In-App Updates", fontSize = 14.5.sp, fontWeight = FontWeight.Bold, color = BrandColors.TextPrimary)
                            Text("Updates keep your app & saved names intact", fontSize = 11.sp, color = BrandColors.TextSecondary)
                        }
                    }
                }
                Spacer(Modifier.height(8.dp))
                Text(
                    text = vm.updateStatusText,
                    fontSize = 12.sp,
                    color = if (vm.availableUpdate != null) BrandColors.OrangeAccent else BrandColors.TextSecondary,
                    fontWeight = if (vm.availableUpdate != null) FontWeight.SemiBold else FontWeight.Normal,
                )

                if (vm.isDownloadingUpdate) {
                    Spacer(Modifier.height(10.dp))
                    DineProgressBar(progress = vm.downloadProgress, height = 8.dp)
                    Spacer(Modifier.height(4.dp))
                    Text(
                        text = "Downloading update… ${(vm.downloadProgress * 100).toInt()}%",
                        fontSize = 11.5.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = BrandColors.GreenDeep,
                    )
                }

                Spacer(Modifier.height(10.dp))
                if (vm.availableUpdate != null && !vm.isDownloadingUpdate) {
                    GlossyGreenButton(
                        text = "Update to ${vm.availableUpdate!!.tagName} Now",
                        leadingIcon = Icons.Rounded.Download,
                        onClick = { vm.startInAppUpdate(context) },
                        height = 46.dp,
                    )
                } else {
                    OutlinedButton(
                        onClick = { vm.checkForUpdates(silent = false) },
                        enabled = !vm.isCheckingUpdate && !vm.isDownloadingUpdate,
                        modifier = Modifier.fillMaxWidth().height(44.dp),
                        shape = RoundedCornerShape(12.dp),
                        border = BorderStroke(1.2.dp, BrandColors.GreenPrimary.copy(alpha = 0.7f)),
                    ) {
                        if (vm.isCheckingUpdate) {
                            CircularProgressIndicator(
                                modifier = Modifier.size(16.dp),
                                strokeWidth = 2.dp,
                                color = BrandColors.GreenPrimary,
                            )
                            Spacer(Modifier.width(8.dp))
                            Text("Checking…", color = BrandColors.GreenDeep, fontWeight = FontWeight.Bold)
                        } else {
                            Icon(Icons.Rounded.Refresh, null, tint = BrandColors.GreenPrimary, modifier = Modifier.size(18.dp))
                            Spacer(Modifier.width(6.dp))
                            Text("Check for Updates", color = BrandColors.GreenDeep, fontWeight = FontWeight.Bold)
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
            containerColor = Color.White,
            title = { Text("Edit Team Member ${member.slot}", fontWeight = FontWeight.Bold) },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    OutlinedTextField(
                        value = editName,
                        onValueChange = { editName = it },
                        label = { Text("Full Name") },
                        singleLine = true,
                    )
                    OutlinedTextField(
                        value = editRole,
                        onValueChange = { editRole = it },
                        label = { Text("Role / Responsibility") },
                        singleLine = true,
                    )
                }
            },
            confirmButton = {
                TextButton(
                    onClick = {
                        vm.updateTeamMember(member.slot, editName, editRole)
                        editingMember = null
                    },
                ) {
                    Text("Save", color = BrandColors.GreenPrimary, fontWeight = FontWeight.Bold)
                }
            },
            dismissButton = {
                TextButton(onClick = { editingMember = null }) {
                    Text("Cancel", color = BrandColors.TextSecondary)
                }
            },
        )
    }
}

@Composable
fun InAppUpdateDialog(vm: DineSheetonViewModel) {
    val info = vm.availableUpdate ?: return
    val context = LocalContext.current
    val sizeMb = if (info.sizeBytes > 0) String.format("%.1f MB", info.sizeBytes / (1024f * 1024f)) else ""

    AlertDialog(
        onDismissRequest = { if (!vm.isDownloadingUpdate) vm.dismissUpdateDialog() },
        containerColor = Color.White,
        title = {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(Icons.Rounded.SystemUpdate, null, tint = BrandColors.GreenPrimary)
                Spacer(Modifier.width(8.dp))
                Text("Update Available • ${info.tagName}", fontWeight = FontWeight.ExtraBold, fontSize = 17.sp)
            }
        },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text(
                    text = "A newer version of Dinecision is ready ($sizeMb). Update right inside the app without uninstalling — your custom name and data stay safe!",
                    fontSize = 13.sp,
                    color = BrandColors.TextSecondary,
                )
                if (info.notes.isNotBlank()) {
                    Surface(
                        color = BrandColors.GreenSoftBg,
                        shape = RoundedCornerShape(10.dp),
                        border = BorderStroke(0.8.dp, BrandColors.GreenBorder),
                    ) {
                        Text(
                            text = info.notes.take(260),
                            fontSize = 11.5.sp,
                            color = BrandColors.GreenDeep,
                            modifier = Modifier.padding(10.dp),
                        )
                    }
                }
                if (vm.isDownloadingUpdate) {
                    DineProgressBar(progress = vm.downloadProgress, height = 8.dp)
                    Text(
                        text = "Downloading… ${(vm.downloadProgress * 100).toInt()}%",
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Bold,
                        color = BrandColors.GreenPrimary,
                    )
                }
            }
        },
        confirmButton = {
            TextButton(
                enabled = !vm.isDownloadingUpdate,
                onClick = { vm.startInAppUpdate(context) },
            ) {
                Text(
                    text = if (vm.isDownloadingUpdate) "Downloading…" else "Update Now",
                    color = BrandColors.GreenPrimary,
                    fontWeight = FontWeight.ExtraBold,
                )
            }
        },
        dismissButton = {
            TextButton(
                enabled = !vm.isDownloadingUpdate,
                onClick = vm::dismissUpdateDialog,
            ) {
                Text("Later", color = BrandColors.TextSecondary)
            }
        },
    )
}
