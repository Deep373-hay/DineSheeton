package com.dinesheeton.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.Crossfade
import androidx.compose.animation.core.tween
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Snackbar
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.lifecycle.viewmodel.compose.viewModel
import com.dinesheeton.app.data.DineSheetonViewModel
import com.dinesheeton.app.data.MainTab
import com.dinesheeton.app.ui.components.DineBottomBar
import com.dinesheeton.app.ui.screens.*
import com.dinesheeton.app.ui.theme.BrandColors
import com.dinesheeton.app.ui.theme.DineSheetonTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            DineSheetonTheme {
                DineSheetonApp()
            }
        }
    }
}

@Composable
fun DineSheetonApp(vm: DineSheetonViewModel = viewModel()) {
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
                onGetStarted = vm::completeOnboarding,
                onLoginClick = vm::openLoginSheet,
            )
            if (vm.showLoginSheet) {
                LoginBottomSheet(vm)
            }
        } else {
            Scaffold(
                containerColor = BrandColors.BackgroundLight,
                snackbarHost = {
                    SnackbarHost(hostState = snackbarHostState) { data ->
                        Snackbar(
                            snackbarData = data,
                            containerColor = Color(0xFF111827),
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
            ) { innerPadding ->
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .statusBarsPadding()
                        .padding(bottom = innerPadding.calculateBottomPadding()),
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

            // Modals & Bottom Sheets
            if (vm.showProfilesSheet) ProfilesBottomSheet(vm)
            if (vm.showNearbyStores) NearbyStoresBottomSheet(vm)
            if (vm.showAddItemSheet) AddItemBottomSheet(vm)
            vm.selectedMealDetail?.let { meal -> MealDetailBottomSheet(meal, vm) }
            vm.selectedDealDetail?.let { deal -> DealDetailBottomSheet(deal, vm) }
            if (vm.showBudgetDialog) EditBudgetDialog(vm)
            if (vm.showShareDialog) ShareListDialog(vm)
        }
    }
}
