package com.dinesheeton.app

import android.graphics.Color as AndroidColor
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.SystemBarStyle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.Crossfade
import androidx.compose.animation.core.tween
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Snackbar
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.lifecycle.viewmodel.compose.viewModel
import com.dinesheeton.app.data.DineSheetonViewModel
import com.dinesheeton.app.data.MainTab
import com.dinesheeton.app.ui.components.DineBottomBar
import com.dinesheeton.app.ui.components.GlassAmbientBackground
import com.dinesheeton.app.ui.screens.*
import com.dinesheeton.app.ui.theme.DineSheetonTheme
import com.dinesheeton.app.ui.theme.GlassTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val vm: DineSheetonViewModel = viewModel()
            DineSheetonTheme(
                themeMode = vm.themeMode,
                accentStyle = vm.accentStyle,
            ) {
                val isDark = GlassTheme.palette.isDark
                DisposableEffect(isDark) {
                    enableEdgeToEdge(
                        statusBarStyle = if (isDark) {
                            SystemBarStyle.dark(AndroidColor.TRANSPARENT)
                        } else {
                            SystemBarStyle.light(AndroidColor.TRANSPARENT, AndroidColor.TRANSPARENT)
                        },
                        navigationBarStyle = if (isDark) {
                            SystemBarStyle.dark(AndroidColor.TRANSPARENT)
                        } else {
                            SystemBarStyle.light(AndroidColor.TRANSPARENT, AndroidColor.TRANSPARENT)
                        },
                    )
                    onDispose {}
                }
                DinecisionApp(vm)
            }
        }
    }
}

@Composable
fun DinecisionApp(vm: DineSheetonViewModel) {
    val p = GlassTheme.palette
    val snackbarHostState = remember { SnackbarHostState() }

    LaunchedEffect(vm.snackbarMessage) {
        vm.snackbarMessage?.let { msg ->
            snackbarHostState.showSnackbar(msg)
            vm.clearSnackbar()
        }
    }

    AnimatedContent(
        targetState = vm.showOnboarding,
        label = "root_flow",
    ) { showOnboarding ->
        if (showOnboarding) {
            OnboardingScreen(
                developerLabel = vm.developerCreditLabel,
                themeMode = vm.themeMode,
                onCycleTheme = vm::cycleThemeMode,
                onDeveloperClick = vm::openTeamCredits,
                onGetStarted = vm::completeOnboarding,
                onLoginClick = vm::openLoginSheet,
            )
            if (vm.showLoginSheet) LoginBottomSheet(vm)
            if (vm.showTeamCreditsSheet) TeamCreditsBottomSheet(vm)
            if (vm.showUpdateDialog) InAppUpdateDialog(vm)
        } else {
            GlassAmbientBackground {
                Scaffold(
                    containerColor = Color.Transparent,
                    snackbarHost = {
                        SnackbarHost(hostState = snackbarHostState) { data ->
                            Snackbar(
                                snackbarData = data,
                                containerColor = if (p.isDark) Color(0xE61F2D27) else Color(0xE60F1814),
                                contentColor = Color.White,
                            )
                        }
                    },
                    bottomBar = {
                        DineBottomBar(
                            activeTab = vm.activeTab,
                            onSelect = vm::selectTab,
                        )
                    },
                ) { _ ->
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .statusBarsPadding(),
                    ) {
                        Crossfade(
                            targetState = vm.activeTab,
                            animationSpec = tween(180),
                            label = "tab_crossfade",
                        ) { tab ->
                            when (tab) {
                                MainTab.HOME -> HomeScreen(vm)
                                MainTab.MEALS -> MealPlannerScreen(vm)
                                MainTab.PANTRY -> PantryScreen(vm)
                                MainTab.LIST -> ShoppingListScreen(vm)
                                MainTab.DEALS -> BudgetDealsScreen(vm)
                            }
                        }
                    }
                }
            }

            if (vm.showProfilesSheet) ProfilesBottomSheet(vm)
            if (vm.showTeamCreditsSheet) TeamCreditsBottomSheet(vm)
            if (vm.showNearbyStores) NearbyStoresBottomSheet(vm)
            if (vm.showAddItemSheet) AddItemBottomSheet(vm)
            vm.selectedMealDetail?.let { meal -> MealDetailBottomSheet(meal, vm) }
            vm.selectedDealDetail?.let { deal -> DealDetailBottomSheet(deal, vm) }
            if (vm.showBudgetDialog) EditBudgetDialog(vm)
            if (vm.showShareDialog) ShareListDialog(vm)
            if (vm.showUpdateDialog) InAppUpdateDialog(vm)
        }
    }
}
