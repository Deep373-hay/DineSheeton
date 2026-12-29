package com.dinesheeton.app.data

import androidx.annotation.DrawableRes

enum class MainTab(val label: String) {
    HOME("Home"),
    MEALS("Meals"),
    PANTRY("Pantry"),
    LIST("List"),
    DEALS("Deals"),
}

enum class PantryCategory(val label: String) {
    ALL("All"),
    PRODUCE("Produce"),
    GRAINS_DAL("Grains & Dal"),
    DAIRY("Dairy"),
    SPICES("Spices"),
}

data class TeamMemberCredit(
    val slot: Int,
    val name: String,
    val role: String,
    val colorHex: Long,
) {
    val initials: String
        get() = name.trim()
            .split(Regex("\\s+"))
            .take(2)
            .mapNotNull { it.firstOrNull()?.uppercase() }
            .joinToString("")
            .ifEmpty { "M$slot" }
}

data class HouseholdMember(
    val id: String,
    val name: String,
    val relation: String,
    val dietType: String,
    val preferences: List<String>,
    val allergies: List<String>,
    val avatarInitials: String,
    val avatarColorHex: Long,
)

data class MealIngredient(
    val name: String,
    val quantity: String,
    val available: Boolean,
)

data class MealItem(
    val id: String,
    val slot: String,
    val time: String,
    val title: String,
    val meta: String,
    @DrawableRes val imageRes: Int,
    val dayIndex: Int,
    val calories: Int,
    val proteinG: Int,
    val carbsG: Int,
    val tags: List<String>,
    val ingredients: List<MealIngredient>,
    val allergenNote: String,
    val quickSteps: List<String>,
)

data class PantryItem(
    val id: String,
    val name: String,
    val category: PantryCategory,
    val quantityLabel: String,
    val stockProgress: Float,
    val expiryDays: Int?,
    @DrawableRes val imageRes: Int,
    val isLowStock: Boolean = false,
)

data class ShoppingItem(
    val id: String,
    val name: String,
    val quantity: String,
    val reason: String,
    val isMealMissing: Boolean,
    val checked: Boolean,
    val estimatedPrice: Int,
)

data class VerifiedDeal(
    val id: String,
    val productName: String,
    val price: Int,
    val originalPrice: Int,
    val savingsLabel: String,
    val badgeText: String,
    val storeName: String,
    val distanceLabel: String,
    val shelfLifeLabel: String,
    val batchNumber: String,
    val mfgDate: String,
    val expiryDate: String,
    val fssaiLicense: String,
    val storageNote: String,
    @DrawableRes val imageRes: Int,
    val category: PantryCategory,
)

data class GroceryStore(
    val id: String,
    val name: String,
    val distanceLabel: String,
    val distanceMeters: Int,
    val rating: Double,
    val availableItems: Int,
    val totalNeeded: Int,
    val estimatedTotal: Int,
    val activeDeals: Int,
    val address: String,
    val openHours: String,
    val isVerifiedPartner: Boolean,
    val mapX: Float,
    val mapY: Float,
)

data class DayOption(
    val index: Int,
    val shortLabel: String,
    val fullLabel: String,
)
