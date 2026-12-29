package com.dinesheeton.app.data

import android.app.Application
import android.content.Context
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.dinesheeton.app.BuildConfig
import com.dinesheeton.app.R
import kotlinx.coroutines.launch
import org.json.JSONArray
import org.json.JSONObject

class DineSheetonViewModel(application: Application) : AndroidViewModel(application) {

    private val prefs = application.getSharedPreferences("dinecision_prefs", Context.MODE_PRIVATE)

    var showOnboarding by mutableStateOf(true)
        private set

    var activeTab by mutableStateOf(MainTab.HOME)
        private set

    var showProfilesSheet by mutableStateOf(false)
        private set

    var showTeamCreditsSheet by mutableStateOf(false)
        private set

    var showNearbyStores by mutableStateOf(false)
        private set

    var showAddItemSheet by mutableStateOf(false)
        private set

    var startScannerMode by mutableStateOf(false)
        private set

    var selectedDayIndex by mutableIntStateOf(0)
        private set

    var selectedPantryCategory by mutableStateOf(PantryCategory.ALL)
        private set

    var pantrySearchQuery by mutableStateOf("")
        private set

    var onlyExpiringFilter by mutableStateOf(false)
        private set

    var monthlyBudget by mutableIntStateOf(6000)
        private set

    var monthlySpent by mutableIntStateOf(4200)
        private set

    var selectedMealDetail by mutableStateOf<MealItem?>(null)
        private set

    var selectedDealDetail by mutableStateOf<VerifiedDeal?>(null)
        private set

    var showBudgetDialog by mutableStateOf(false)
        private set

    var showShareDialog by mutableStateOf(false)
        private set

    var showLoginSheet by mutableStateOf(false)
        private set

    var snackbarMessage by mutableStateOf<String?>(null)
        private set

    // Appearance & Per-Phone Wallpaper Palette State (Persisted!)
    var themeMode by mutableStateOf(
        runCatching {
            com.dinesheeton.app.ui.theme.AppThemeMode.valueOf(
                prefs.getString(KEY_THEME_MODE, com.dinesheeton.app.ui.theme.AppThemeMode.SYSTEM.name)
                    ?: com.dinesheeton.app.ui.theme.AppThemeMode.SYSTEM.name,
            )
        }.getOrDefault(com.dinesheeton.app.ui.theme.AppThemeMode.SYSTEM),
    )
        private set

    var accentStyle by mutableStateOf(
        runCatching {
            com.dinesheeton.app.ui.theme.AccentStyle.valueOf(
                prefs.getString(KEY_ACCENT_STYLE, com.dinesheeton.app.ui.theme.AccentStyle.WALLPAPER.name)
                    ?: com.dinesheeton.app.ui.theme.AccentStyle.WALLPAPER.name,
            )
        }.getOrDefault(com.dinesheeton.app.ui.theme.AccentStyle.WALLPAPER),
    )
        private set

    // Custom "Developed by" & 6-Member Group Presentation State (Persisted!)
    var customDeveloperName by mutableStateOf(
        prefs.getString(KEY_DEV_NAME, "Deep") ?: "Deep",
    )
        private set

    var showTeamBadgeMode by mutableStateOf(
        prefs.getBoolean(KEY_SHOW_TEAM_MODE, false),
    )
        private set

    val teamMembers = mutableStateListOf<TeamMemberCredit>()

    val developerCreditLabel: String
        get() = if (showTeamBadgeMode) {
            "Developed by Deep & Team · 6 Members"
        } else {
            "Developed by ${customDeveloperName.ifBlank { "Deep" }}"
        }

    // In-App GitHub Updater State
    var isCheckingUpdate by mutableStateOf(false)
        private set

    var isDownloadingUpdate by mutableStateOf(false)
        private set

    var downloadProgress by mutableFloatStateOf(0f)
        private set

    var availableUpdate by mutableStateOf<ReleaseUpdateInfo?>(null)
        private set

    var updateStatusText by mutableStateOf("Installed: v${BuildConfig.VERSION_NAME} • ${BuildConfig.APPLICATION_ID}")
        private set

    var showUpdateDialog by mutableStateOf(false)
        private set

    val activeFilters = mutableStateListOf("Nut-Free", "4 Servings")
    val filterOptions = listOf("Low-Oil", "Nut-Free", "Veg & Non-Veg Mixed", "4 Servings")

    val days = listOf(
        DayOption(0, "Today (Tue)", "Tuesday"),
        DayOption(1, "Wed", "Wednesday"),
        DayOption(2, "Thu", "Thursday"),
        DayOption(3, "Fri", "Friday"),
        DayOption(4, "Sat", "Saturday"),
        DayOption(5, "Sun", "Sunday"),
    )

    val members = mutableStateListOf(
        HouseholdMember(
            id = "m1",
            name = "Priya Sharma",
            relation = "Household Admin",
            dietType = "Vegetarian",
            preferences = listOf("Low-Oil", "Home-Style", "High Fiber"),
            allergies = emptyList(),
            avatarInitials = "PS",
            avatarColorHex = 0xFF16A34A,
        ),
        HouseholdMember(
            id = "m2",
            name = "Rahul Sharma",
            relation = "Partner",
            dietType = "Non-Veg",
            preferences = listOf("High Protein", "Medium Spice"),
            allergies = listOf("Peanuts"),
            avatarInitials = "RS",
            avatarColorHex = 0xFF2563EB,
        ),
        HouseholdMember(
            id = "m3",
            name = "Aarav Sharma",
            relation = "Child (8 yrs)",
            dietType = "Vegetarian",
            preferences = listOf("Mild Spice", "Calcium Rich"),
            allergies = listOf("Tree Nuts"),
            avatarInitials = "AS",
            avatarColorHex = 0xFFF59E0B,
        ),
        HouseholdMember(
            id = "m4",
            name = "Kamla Devi",
            relation = "Grandmother",
            dietType = "Pure Veg",
            preferences = listOf("Low-Sugar", "Low-Sodium", "Easy Digest"),
            allergies = emptyList(),
            avatarInitials = "KD",
            avatarColorHex = 0xFF7C3AED,
        ),
    )

    val pantryItems = mutableStateListOf(
        PantryItem("p1", "Fresh Tomatoes", PantryCategory.PRODUCE, "1.2 kg", 0.30f, 2, R.drawable.prod_tomatoes),
        PantryItem("p2", "Whole Wheat Atta", PantryCategory.GRAINS_DAL, "4.5 kg", 0.65f, null, R.drawable.prod_atta),
        PantryItem("p3", "Paneer", PantryCategory.DAIRY, "200g", 0.42f, 1, R.drawable.prod_paneer),
        PantryItem("p4", "Amul Fresh Milk", PantryCategory.DAIRY, "1L", 0.25f, 2, R.drawable.prod_milk),
        PantryItem("p5", "Mustard Oil", PantryCategory.SPICES, "800 ml", 0.48f, null, R.drawable.prod_oil, isLowStock = true),
        PantryItem("p6", "Ripe Bananas", PantryCategory.PRODUCE, "6 pcs", 0.55f, 3, R.drawable.prod_bananas),
        PantryItem("p7", "Bhindi (Okra)", PantryCategory.PRODUCE, "400g", 0.62f, 3, R.drawable.meal_dal_tadka),
        PantryItem("p8", "Potatoes", PantryCategory.PRODUCE, "2 kg", 0.80f, 12, R.drawable.prod_tomatoes),
        PantryItem("p9", "Green Chillies", PantryCategory.PRODUCE, "100g", 0.70f, 5, R.drawable.meal_poha),
        PantryItem("p10", "Ginger & Garlic", PantryCategory.PRODUCE, "250g", 0.68f, 9, R.drawable.prod_tomatoes),
        PantryItem("p11", "Lemon", PantryCategory.PRODUCE, "4 pcs", 0.50f, 6, R.drawable.prod_bananas),
        PantryItem("p12", "Moong Sprouts", PantryCategory.PRODUCE, "200g", 0.72f, 3, R.drawable.meal_poha),
        PantryItem("p13", "Basmati Rice", PantryCategory.GRAINS_DAL, "3 kg", 0.75f, null, R.drawable.prod_atta),
        PantryItem("p14", "Toor Dal", PantryCategory.GRAINS_DAL, "1 kg", 0.60f, null, R.drawable.prod_atta),
        PantryItem("p15", "Poha (Flattened Rice)", PantryCategory.GRAINS_DAL, "500g", 0.52f, null, R.drawable.meal_poha),
        PantryItem("p16", "Moong Dal", PantryCategory.GRAINS_DAL, "750g", 0.64f, null, R.drawable.prod_atta),
        PantryItem("p17", "Chana Dal", PantryCategory.GRAINS_DAL, "500g", 0.58f, null, R.drawable.prod_atta),
        PantryItem("p18", "Fresh Curd (Dahi)", PantryCategory.DAIRY, "400g", 0.60f, 3, R.drawable.prod_milk),
        PantryItem("p19", "Dairy Butter", PantryCategory.DAIRY, "100g", 0.45f, 14, R.drawable.prod_butter),
        PantryItem("p20", "Turmeric Powder", PantryCategory.SPICES, "200g", 0.85f, null, R.drawable.prod_oil),
        PantryItem("p21", "Cumin Seeds (Jeera)", PantryCategory.SPICES, "150g", 0.78f, null, R.drawable.prod_oil),
        PantryItem("p22", "Garam Masala", PantryCategory.SPICES, "100g", 0.70f, null, R.drawable.prod_oil),
        PantryItem("p23", "Coriander Powder", PantryCategory.SPICES, "200g", 0.82f, null, R.drawable.prod_oil),
        PantryItem("p24", "Red Chilli Powder", PantryCategory.SPICES, "150g", 0.66f, null, R.drawable.prod_oil),
        PantryItem("p25", "Rock Salt", PantryCategory.SPICES, "1 kg", 0.90f, null, R.drawable.prod_atta),
        PantryItem("p26", "Mustard Seeds", PantryCategory.SPICES, "100g", 0.75f, null, R.drawable.prod_oil),
        PantryItem("p27", "Kasuri Methi", PantryCategory.SPICES, "50g", 0.55f, null, R.drawable.meal_paneer_masala),
        PantryItem("p28", "Desi Ghee", PantryCategory.SPICES, "500 ml", 0.62f, null, R.drawable.prod_butter),
    )

    val shoppingItems = mutableStateListOf(
        ShoppingItem("s1", "Onions", "250g", "Required for Dinner (Paneer Butter Masala)", true, true, 15),
        ShoppingItem("s2", "Fresh Coriander", "1 bunch", "Required for Dinner (Paneer Butter Masala)", true, true, 10),
        ShoppingItem("s3", "Mustard Oil", "1L", "Restock Alert • Low pantry stock", false, false, 145),
        ShoppingItem("s4", "Aashirvaad Atta", "5kg", "Restock Alert • Out of stock soon", false, false, 210),
    )

    val meals = mutableStateListOf(
        MealItem(
            id = "meal_tue_b",
            slot = "Breakfast",
            time = "08:30 AM",
            title = "Poha & Sprouts",
            meta = "15 mins • Light • Rich in Fiber",
            imageRes = R.drawable.meal_poha,
            dayIndex = 0,
            calories = 380,
            proteinG = 14,
            carbsG = 58,
            tags = listOf("Low-Oil", "Nut-Free", "Veg"),
            ingredients = listOf(
                MealIngredient("Poha (Flattened Rice)", "200g", true),
                MealIngredient("Moong Sprouts", "100g", true),
                MealIngredient("Lemon", "1 pc", true),
                MealIngredient("Mustard Seeds", "1 tsp", true),
            ),
            allergenNote = "Safe for all 4 members (Skip peanut garnish for Rahul).",
            quickSteps = listOf(
                "Rinse poha lightly and drain for 5 minutes.",
                "Temper mustard seeds & green chillies in 1 tsp oil.",
                "Toss poha, turmeric, salt, steamed sprouts & finish with lemon.",
            ),
        ),
        MealItem(
            id = "meal_tue_l",
            slot = "Lunch",
            time = "01:30 PM",
            title = "Dal Tadka, Jeera Rice & Bhindi Masala",
            meta = "35 mins • Traditional Indian • 4 Servings",
            imageRes = R.drawable.meal_dal_tadka,
            dayIndex = 0,
            calories = 690,
            proteinG = 22,
            carbsG = 94,
            tags = listOf("Low-Oil", "Nut-Free", "Veg"),
            ingredients = listOf(
                MealIngredient("Toor Dal", "200g", true),
                MealIngredient("Basmati Rice", "300g", true),
                MealIngredient("Bhindi (Okra)", "400g", true),
                MealIngredient("Cumin Seeds (Jeera)", "1 tbsp", true),
                MealIngredient("Fresh Tomatoes", "2 pcs", true),
            ),
            allergenNote = "100% safe & nut-free for all household members.",
            quickSteps = listOf(
                "Pressure cook toor dal with turmeric and salt for 3 whistles.",
                "Prepare light ghee-jeera tadka with tomatoes and cumin.",
                "Cook fluffy jeera rice and crisp dry bhindi masala in parallel.",
            ),
        ),
        MealItem(
            id = "meal_tue_d",
            slot = "Dinner",
            time = "08:30 PM",
            title = "Paneer Butter Masala & Roti",
            meta = "30 mins • Nut-Free • Veg",
            imageRes = R.drawable.meal_paneer_masala,
            dayIndex = 0,
            calories = 780,
            proteinG = 26,
            carbsG = 58,
            tags = listOf("Nut-Free", "Veg"),
            ingredients = listOf(
                MealIngredient("Paneer", "200g", true),
                MealIngredient("Fresh Tomatoes", "3 pcs", true),
                MealIngredient("Whole Wheat Atta", "300g", true),
                MealIngredient("Dairy Butter", "2 tbsp", true),
                MealIngredient("Onions", "250g", false),
                MealIngredient("Fresh Coriander", "1 bunch", false),
            ),
            allergenNote = "Made nut-free (uses melon/tomato base instead of cashews for Aarav).",
            quickSteps = listOf(
                "Simmer onion-tomato gravy with turmeric, mild chilli & kasuri methi.",
                "Blend smoothly and finish with butter and soft paneer cubes.",
                "Serve hot with soft whole wheat phulka rotis & fresh coriander.",
            ),
        ),
        MealItem(
            id = "meal_wed_b",
            slot = "Breakfast",
            time = "08:30 AM",
            title = "Moong Dal Chilla & Mint Chutney",
            meta = "20 mins • High Protein • Low-Oil",
            imageRes = R.drawable.meal_poha,
            dayIndex = 1,
            calories = 340,
            proteinG = 18,
            carbsG = 42,
            tags = listOf("Low-Oil", "Nut-Free", "Veg"),
            ingredients = listOf(
                MealIngredient("Moong Dal", "200g", true),
                MealIngredient("Ginger & Garlic", "20g", true),
                MealIngredient("Fresh Coriander", "1 bunch", false),
            ),
            allergenNote = "Diabetic-friendly & safe for Kamla Devi.",
            quickSteps = listOf("Blend soaked moong dal with ginger.", "Cook thin golden crepes on a non-stick tawa."),
        ),
        MealItem(
            id = "meal_wed_l",
            slot = "Lunch",
            time = "01:30 PM",
            title = "Home-Style Dal, Steamed Rice & Aloo Jeera",
            meta = "30 mins • Traditional • 4 Servings",
            imageRes = R.drawable.meal_dal_tadka,
            dayIndex = 1,
            calories = 640,
            proteinG = 19,
            carbsG = 98,
            tags = listOf("Low-Oil", "Nut-Free", "Veg"),
            ingredients = listOf(
                MealIngredient("Toor Dal", "200g", true),
                MealIngredient("Basmati Rice", "300g", true),
                MealIngredient("Potatoes", "400g", true),
            ),
            allergenNote = "Safe for all 4 members.",
            quickSteps = listOf("Boil dal with light tadka.", "Toss boiled potatoes with roasted jeera."),
        ),
        MealItem(
            id = "meal_wed_d",
            slot = "Dinner",
            time = "08:30 PM",
            title = "Light Kadhai Paneer & Phulka",
            meta = "25 mins • Nut-Free • Veg",
            imageRes = R.drawable.meal_paneer_masala,
            dayIndex = 1,
            calories = 610,
            proteinG = 24,
            carbsG = 52,
            tags = listOf("Nut-Free", "Low-Oil", "Veg"),
            ingredients = listOf(
                MealIngredient("Paneer", "200g", true),
                MealIngredient("Whole Wheat Atta", "300g", true),
                MealIngredient("Fresh Tomatoes", "3 pcs", true),
            ),
            allergenNote = "Nut-free & mild spice option included.",
            quickSteps = listOf("Saute fresh paneer & tomatoes with garam masala.", "Serve with hot phulkas."),
        ),
        MealItem(
            id = "meal_thu_b",
            slot = "Breakfast",
            time = "08:30 AM",
            title = "Sprouts Bowl & Banana Smoothie",
            meta = "10 mins • No-Cook • Energy Rich",
            imageRes = R.drawable.meal_poha,
            dayIndex = 2,
            calories = 360,
            proteinG = 15,
            carbsG = 60,
            tags = listOf("Low-Oil", "Nut-Free", "Veg"),
            ingredients = listOf(
                MealIngredient("Moong Sprouts", "150g", true),
                MealIngredient("Ripe Bananas", "2 pcs", true),
                MealIngredient("Amul Fresh Milk", "400 ml", true),
            ),
            allergenNote = "Safe for all 4 household members.",
            quickSteps = listOf("Toss sprouts with lemon and rock salt.", "Blend chilled milk and ripe bananas."),
        ),
        MealItem(
            id = "meal_thu_l",
            slot = "Lunch",
            time = "01:30 PM",
            title = "Chana Dal Tadka, Jeera Rice & Roti",
            meta = "35 mins • High Fiber • 4 Servings",
            imageRes = R.drawable.meal_dal_tadka,
            dayIndex = 2,
            calories = 670,
            proteinG = 23,
            carbsG = 92,
            tags = listOf("Low-Oil", "Nut-Free", "Veg"),
            ingredients = listOf(
                MealIngredient("Chana Dal", "250g", true),
                MealIngredient("Basmati Rice", "250g", true),
                MealIngredient("Whole Wheat Atta", "250g", true),
            ),
            allergenNote = "Safe & low-glycemic for all members.",
            quickSteps = listOf("Cook chana dal till creamy.", "Serve hot with steamed jeera rice and rotis."),
        ),
        MealItem(
            id = "meal_thu_d",
            slot = "Dinner",
            time = "08:30 PM",
            title = "Bhindi Masala, Dal & Soft Roti",
            meta = "25 mins • Light Dinner • Veg",
            imageRes = R.drawable.meal_dal_tadka,
            dayIndex = 2,
            calories = 540,
            proteinG = 18,
            carbsG = 66,
            tags = listOf("Low-Oil", "Nut-Free", "Veg"),
            ingredients = listOf(
                MealIngredient("Bhindi (Okra)", "350g", true),
                MealIngredient("Whole Wheat Atta", "250g", true),
            ),
            allergenNote = "Safe for everyone.",
            quickSteps = listOf("Stir-fry okra in mustard oil with spices.", "Pair with warm whole wheat rotis."),
        ),
    )

    val deals = mutableStateListOf(
        VerifiedDeal(
            id = "d1",
            productName = "Fresh Tomatoes (1kg)",
            price = 28,
            originalPrice = 45,
            savingsLabel = "Save 37%",
            badgeText = "Verified Safe • 3 days shelf life",
            storeName = "Gupta Kirana Store",
            distanceLabel = "320m away",
            shelfLifeLabel = "Exp: 3 days",
            batchNumber = "TM-2026-1229A",
            mfgDate = "28 Dec 2026 (Farm Harvest)",
            expiryDate = "01 Jan 2027",
            fssaiLicense = "FSSAI 22826014000812",
            storageNote = "Firm red tomatoes inspected at store. Store cool or refrigerate to extend freshness by 2 extra days.",
            imageRes = R.drawable.prod_tomatoes,
            category = PantryCategory.PRODUCE,
        ),
        VerifiedDeal(
            id = "d2",
            productName = "Whole Wheat Atta (5kg)",
            price = 210,
            originalPrice = 260,
            savingsLabel = "Save ₹50",
            badgeText = "Verified Batch • Best Deal",
            storeName = "Gupta Kirana Store",
            distanceLabel = "320m away",
            shelfLifeLabel = "Exp: 4 months",
            batchNumber = "AT-2026-B441",
            mfgDate = "12 Dec 2026",
            expiryDate = "12 Apr 2027",
            fssaiLicense = "FSSAI 10025011004291",
            storageNote = "Sealed multi-layer bag stored in dry elevated shelf. Zero moisture damage verified.",
            imageRes = R.drawable.prod_atta,
            category = PantryCategory.GRAINS_DAL,
        ),
        VerifiedDeal(
            id = "d3",
            productName = "Dairy Butter (100g)",
            price = 42,
            originalPrice = 52,
            savingsLabel = "Save ₹10",
            badgeText = "Best Offer • Safe Expiry",
            storeName = "Super Mart",
            distanceLabel = "450m away",
            shelfLifeLabel = "Exp: 18 days",
            batchNumber = "BT-2026-908",
            mfgDate = "05 Dec 2026",
            expiryDate = "16 Jan 2027",
            fssaiLicense = "FSSAI 10024022001955",
            storageNote = "Continuous cold-chain verified at 4°C inside retail chiller.",
            imageRes = R.drawable.prod_butter,
            category = PantryCategory.DAIRY,
        ),
        VerifiedDeal(
            id = "d4",
            productName = "Fresh Bananas (1 dozen)",
            price = 38,
            originalPrice = 55,
            savingsLabel = "Save 31%",
            badgeText = "Verified Safe • 2 days shelf life",
            storeName = "FreshMart Organic",
            distanceLabel = "780m away",
            shelfLifeLabel = "Exp: 2 days",
            batchNumber = "BN-2026-129",
            mfgDate = "27 Dec 2026",
            expiryDate = "31 Dec 2026",
            fssaiLicense = "FSSAI 22826018000511",
            storageNote = "Naturally ripened, ideal for breakfast smoothies or baking.",
            imageRes = R.drawable.prod_bananas,
            category = PantryCategory.PRODUCE,
        ),
        VerifiedDeal(
            id = "d5",
            productName = "Fresh Dairy Milk (1L)",
            price = 56,
            originalPrice = 68,
            savingsLabel = "Save ₹12",
            badgeText = "Verified Batch • Safe Expiry",
            storeName = "Super Mart",
            distanceLabel = "450m away",
            shelfLifeLabel = "Exp: 4 days",
            batchNumber = "ML-2026-77C",
            mfgDate = "28 Dec 2026",
            expiryDate = "02 Jan 2027",
            fssaiLicense = "FSSAI 10024022001955",
            storageNote = "Pasteurized & homogenized Tetra pack kept chilled at 3°C.",
            imageRes = R.drawable.prod_milk,
            category = PantryCategory.DAIRY,
        ),
    )

    val stores = listOf(
        GroceryStore("st1", "Gupta Kirana Store", "320m away", 320, 4.6, 4, 4, 185, 2, "14 Lake Road Market, Near Bus Stop", "Open till 10:30 PM", true, 0.48f, 0.46f),
        GroceryStore("st2", "Super Mart", "450m away", 450, 4.5, 4, 4, 204, 2, "Block B, Station Avenue", "Open till 11:00 PM", true, 0.72f, 0.34f),
        GroceryStore("st3", "FreshMart Organic", "780m away", 780, 4.8, 3, 4, 230, 1, "Green Park Main Lane", "Open till 9:30 PM", true, 0.25f, 0.62f),
        GroceryStore("st4", "Bharat Daily Needs", "1.1 km away", 1100, 4.2, 4, 4, 192, 3, "Central Plaza Ground Floor", "Open 24 hrs", false, 0.78f, 0.70f),
    )

    init {
        loadTeamCredits()
        // Silently check GitHub Releases for newer APK on startup
        checkForUpdates(silent = true)
    }

    private fun defaultTeam(): List<TeamMemberCredit> = listOf(
        TeamMemberCredit(1, "Deep", "Lead Developer & Concept", 0xFF16A34A),
        TeamMemberCredit(2, "Member 2", "Android & Jetpack Compose", 0xFF0EA5E9),
        TeamMemberCredit(3, "Member 3", "UI/UX & Glassy Design", 0xFF8B5CF6),
        TeamMemberCredit(4, "Member 4", "Meal Planning & Data", 0xFFF59E0B),
        TeamMemberCredit(5, "Member 5", "Budget & Grocery Flow", 0xFFEC4899),
        TeamMemberCredit(6, "Member 6", "Research, QA & Pitch", 0xFF14B8A6),
    )

    private fun loadTeamCredits() {
        teamMembers.clear()
        val savedJson = prefs.getString(KEY_TEAM_JSON, null)
        if (savedJson.isNullOrBlank()) {
            teamMembers.addAll(defaultTeam())
            return
        }
        try {
            val arr = JSONArray(savedJson)
            val loaded = mutableListOf<TeamMemberCredit>()
            for (i in 0 until arr.length()) {
                val obj = arr.getJSONObject(i)
                loaded.add(
                    TeamMemberCredit(
                        slot = obj.optInt("slot", i + 1),
                        name = obj.optString("name", "Member ${i + 1}"),
                        role = obj.optString("role", "Team Member"),
                        colorHex = obj.optLong("color", 0xFF16A34A),
                    ),
                )
            }
            if (loaded.size == 6) {
                teamMembers.addAll(loaded)
            } else {
                teamMembers.addAll(defaultTeam())
            }
        } catch (_: Exception) {
            teamMembers.addAll(defaultTeam())
        }
    }

    private fun persistTeamCredits() {
        val arr = JSONArray()
        teamMembers.forEach { m ->
            arr.put(
                JSONObject().apply {
                    put("slot", m.slot)
                    put("name", m.name)
                    put("role", m.role)
                    put("color", m.colorHex)
                },
            )
        }
        prefs.edit().putString(KEY_TEAM_JSON, arr.toString()).apply()
    }

    fun updateCustomDeveloperName(name: String, setTeamMode: Boolean = false) {
        val clean = name.trim().ifEmpty { "Deep" }
        customDeveloperName = clean
        showTeamBadgeMode = setTeamMode
        prefs.edit()
            .putString(KEY_DEV_NAME, clean)
            .putBoolean(KEY_SHOW_TEAM_MODE, setTeamMode)
            .apply()
        snackbarMessage = "Updated: $developerCreditLabel"
    }

    fun toggleTeamBadgeMode(enabled: Boolean) {
        showTeamBadgeMode = enabled
        prefs.edit().putBoolean(KEY_SHOW_TEAM_MODE, enabled).apply()
    }

    fun updateTeamMember(slot: Int, name: String, role: String) {
        val idx = teamMembers.indexOfFirst { it.slot == slot }
        if (idx >= 0) {
            val old = teamMembers[idx]
            teamMembers[idx] = old.copy(
                name = name.trim().ifEmpty { "Member $slot" },
                role = role.trim().ifEmpty { old.role },
            )
            persistTeamCredits()
            snackbarMessage = "Saved Member $slot: ${teamMembers[idx].name}"
        }
    }

    fun resetTeamDefaults() {
        teamMembers.clear()
        teamMembers.addAll(defaultTeam())
        persistTeamCredits()
        updateCustomDeveloperName("Deep", setTeamMode = false)
    }

    // Safe In-App Update Checker (opens official GitHub Release download without REQUEST_INSTALL_PACKAGES)
    fun checkForUpdates(silent: Boolean = false) {
        if (isCheckingUpdate) return
        viewModelScope.launch {
            isCheckingUpdate = true
            if (!silent) {
                updateStatusText = "Checking GitHub Releases..."
            }
            when (val result = AppUpdater.checkLatestRelease()) {
                is UpdateCheckResult.Available -> {
                    availableUpdate = result.info
                    updateStatusText = "Update available: ${result.info.tagName} (installed v${BuildConfig.VERSION_NAME})"
                    showUpdateDialog = true
                }
                is UpdateCheckResult.UpToDate -> {
                    availableUpdate = null
                    updateStatusText = "You are on the latest version (v${result.currentVersion}) ✓"
                    if (!silent) {
                        snackbarMessage = "Dinecision v${result.currentVersion} is already up to date!"
                    }
                }
                is UpdateCheckResult.Error -> {
                    updateStatusText = "Installed v${BuildConfig.VERSION_NAME} • ${result.message}"
                    if (!silent) {
                        snackbarMessage = result.message
                    }
                }
            }
            isCheckingUpdate = false
        }
    }

    fun startInAppUpdate(context: Context) {
        val info = availableUpdate ?: return
        try {
            AppUpdater.openReleaseDownload(context, info)
            showUpdateDialog = false
            snackbarMessage = "Downloading ${info.assetName} — tap it to update without uninstalling!"
        } catch (e: Exception) {
            snackbarMessage = "Could not open update link: ${e.localizedMessage ?: "No browser found"}"
        }
    }

    // Derived properties
    val totalPantryCount: Int get() = pantryItems.size
    val expiringSoonCount: Int get() = pantryItems.count { it.expiryDays != null && it.expiryDays <= 2 }
    val mealMissingNames: List<String> get() = shoppingItems.filter { it.isMealMissing }.map { it.name }
    val budgetRatio: Float get() = if (monthlyBudget > 0) (monthlySpent.toFloat() / monthlyBudget).coerceIn(0f, 1f) else 0f
    val budgetPercent: Int get() = (budgetRatio * 100).toInt()
    val budgetRemaining: Int get() = (monthlyBudget - monthlySpent).coerceAtLeast(0)

    val mealsForSelectedDay: List<MealItem>
        get() {
            val dayMeals = meals.filter { it.dayIndex == selectedDayIndex }
            return if (dayMeals.isNotEmpty()) dayMeals else meals.filter { it.dayIndex == selectedDayIndex % 3 }
        }

    val filteredPantryItems: List<PantryItem>
        get() = pantryItems.filter { item ->
            val matchesCat = selectedPantryCategory == PantryCategory.ALL || item.category == selectedPantryCategory
            val matchesQuery = pantrySearchQuery.isBlank() || item.name.contains(pantrySearchQuery, ignoreCase = true)
            val matchesExp = !onlyExpiringFilter || (item.expiryDays != null && item.expiryDays <= 2)
            matchesCat && matchesQuery && matchesExp
        }

    fun categoryCount(category: PantryCategory): Int =
        if (category == PantryCategory.ALL) pantryItems.size else pantryItems.count { it.category == category }

    // App Actions
    fun completeOnboarding() { showOnboarding = false }
    fun selectTab(tab: MainTab) { activeTab = tab }
    fun selectDay(index: Int) { selectedDayIndex = index }

    fun toggleFilter(filter: String) {
        if (activeFilters.contains(filter)) activeFilters.remove(filter) else activeFilters.add(filter)
    }

    fun selectPantryCategory(category: PantryCategory) {
        selectedPantryCategory = category
        onlyExpiringFilter = false
    }

    fun updatePantrySearch(query: String) { pantrySearchQuery = query }

    fun toggleExpiringFilter() {
        onlyExpiringFilter = !onlyExpiringFilter
        if (onlyExpiringFilter) selectedPantryCategory = PantryCategory.ALL
    }

    fun toggleShoppingItem(id: String) {
        val idx = shoppingItems.indexOfFirst { it.id == id }
        if (idx >= 0) shoppingItems[idx] = shoppingItems[idx].copy(checked = !shoppingItems[idx].checked)
    }

    fun addShoppingItem(name: String, quantity: String, reason: String = "Manual household addition") {
        val trimmed = name.trim()
        if (trimmed.isEmpty()) return
        if (shoppingItems.any { it.name.equals(trimmed, ignoreCase = true) }) {
            snackbarMessage = "$trimmed is already in your shopping list"
            return
        }
        shoppingItems.add(
            0,
            ShoppingItem("s_${System.currentTimeMillis()}", trimmed, quantity.ifBlank { "1 unit" }, reason, false, false, 40),
        )
        snackbarMessage = "Added $trimmed to Smart Shopping List"
    }

    fun moveCheckedToPantry() {
        val checked = shoppingItems.filter { it.checked }
        if (checked.isEmpty()) return
        checked.forEach { s ->
            pantryItems.add(
                0,
                PantryItem("p_${System.currentTimeMillis()}_${s.id}", s.name, PantryCategory.PRODUCE, s.quantity, 0.85f, 5, R.drawable.prod_tomatoes),
            )
            monthlySpent += s.estimatedPrice
        }
        shoppingItems.removeAll { it.checked }
        snackbarMessage = "Moved ${checked.size} items to Pantry & updated budget"
    }

    fun addPantryItem(name: String, category: PantryCategory, quantity: String, expiryDays: Int?) {
        val trimmed = name.trim()
        if (trimmed.isEmpty()) return
        val img = when (category) {
            PantryCategory.PRODUCE -> R.drawable.prod_tomatoes
            PantryCategory.GRAINS_DAL -> R.drawable.prod_atta
            PantryCategory.DAIRY -> R.drawable.prod_milk
            PantryCategory.SPICES -> R.drawable.prod_oil
            PantryCategory.ALL -> R.drawable.prod_tomatoes
        }
        pantryItems.add(
            0,
            PantryItem("p_${System.currentTimeMillis()}", trimmed, if (category == PantryCategory.ALL) PantryCategory.PRODUCE else category, quantity.ifBlank { "1 pack" }, 0.85f, expiryDays, img),
        )
        snackbarMessage = "Added $trimmed to Pantry Inventory"
    }

    fun consumePantryItem(item: PantryItem) {
        pantryItems.remove(item)
        addShoppingItem(item.name, item.quantityLabel, "Restock Alert • Marked finished from Pantry")
    }

    fun claimDeal(deal: VerifiedDeal) {
        monthlySpent += deal.price
        pantryItems.add(
            0,
            PantryItem(
                id = "p_deal_${System.currentTimeMillis()}",
                name = deal.productName.substringBefore(" ("),
                category = deal.category,
                quantityLabel = "1 pack",
                stockProgress = 0.90f,
                expiryDays = when {
                    deal.shelfLifeLabel.contains("2 days") -> 2
                    deal.shelfLifeLabel.contains("3 days") -> 3
                    deal.shelfLifeLabel.contains("4 days") -> 4
                    else -> null
                },
                imageRes = deal.imageRes,
            ),
        )
        selectedDealDetail = null
        snackbarMessage = "Claimed ${deal.productName} for ₹${deal.price}! Budget & pantry updated."
    }

    fun updateBudget(newBudget: Int) {
        if (newBudget in 500..200000) {
            monthlyBudget = newBudget
            snackbarMessage = "Monthly grocery budget updated to ₹$newBudget"
        }
        showBudgetDialog = false
    }

    fun addMember(name: String, relation: String, dietType: String, allergy: String) {
        val cleanName = name.trim()
        if (cleanName.isEmpty()) return
        val initials = cleanName.split(" ").take(2).mapNotNull { it.firstOrNull()?.uppercase() }.joinToString("").ifEmpty { "M" }
        members.add(
            HouseholdMember("m_${System.currentTimeMillis()}", cleanName, relation.ifBlank { "Family Member" }, dietType, listOf("Balanced", "Home-Style"), if (allergy.isBlank()) emptyList() else listOf(allergy.trim()), initials, 0xFF0D9488),
        )
        snackbarMessage = "Added $cleanName to household profile"
    }

    fun buildShareText(): String {
        val lines = shoppingItems.mapIndexed { idx, item ->
            val mark = if (item.checked) "✅" else "⬜"
            "${idx + 1}. $mark ${item.name} — ${item.quantity} (est. ₹${item.estimatedPrice})"
        }
        return buildString {
            appendLine("🛒 Dinecision — Smart Shopping List")
            appendLine("Household • ${members.size} Members")
            appendLine()
            lines.forEach { appendLine(it) }
            appendLine()
            appendLine("Recommended Store: Gupta Kirana Store (320m away)")
            appendLine("Estimated Total: ₹${shoppingItems.sumOf { it.estimatedPrice }.coerceAtLeast(185)}")
            appendLine(developerCreditLabel)
        }
    }

    // Modal controls
    fun openProfiles() { showProfilesSheet = true }
    fun closeProfiles() { showProfilesSheet = false }
    fun openTeamCredits() { showTeamCreditsSheet = true }
    fun closeTeamCredits() { showTeamCreditsSheet = false }
    fun openNearbyStores() { showNearbyStores = true }
    fun closeNearbyStores() { showNearbyStores = false }
    fun openAddItem(scanner: Boolean = false) { startScannerMode = scanner; showAddItemSheet = true }
    fun closeAddItem() { showAddItemSheet = false }
    fun openMealDetail(meal: MealItem) { selectedMealDetail = meal }
    fun closeMealDetail() { selectedMealDetail = null }
    fun openDealDetail(deal: VerifiedDeal) { selectedDealDetail = deal }
    fun closeDealDetail() { selectedDealDetail = null }
    fun openBudgetDialog() { showBudgetDialog = true }
    fun closeBudgetDialog() { showBudgetDialog = false }
    fun openShareDialog() { showShareDialog = true }
    fun closeShareDialog() { showShareDialog = false }
    fun openLoginSheet() { showLoginSheet = true }
    fun closeLoginSheet() { showLoginSheet = false }
    fun updateThemeMode(mode: com.dinesheeton.app.ui.theme.AppThemeMode) {
        themeMode = mode
        prefs.edit().putString(KEY_THEME_MODE, mode.name).apply()
        snackbarMessage = "Appearance: ${mode.label} mode"
    }

    fun cycleThemeMode() {
        val next = when (themeMode) {
            com.dinesheeton.app.ui.theme.AppThemeMode.SYSTEM -> com.dinesheeton.app.ui.theme.AppThemeMode.DARK
            com.dinesheeton.app.ui.theme.AppThemeMode.DARK -> com.dinesheeton.app.ui.theme.AppThemeMode.LIGHT
            com.dinesheeton.app.ui.theme.AppThemeMode.LIGHT -> com.dinesheeton.app.ui.theme.AppThemeMode.SYSTEM
        }
        updateThemeMode(next)
    }

    fun updateAccentStyle(style: com.dinesheeton.app.ui.theme.AccentStyle) {
        accentStyle = style
        prefs.edit().putString(KEY_ACCENT_STYLE, style.name).apply()
        snackbarMessage = if (style == com.dinesheeton.app.ui.theme.AccentStyle.WALLPAPER) {
            "Synced glass tint with your phone wallpaper!"
        } else {
            "Glass palette: ${style.label}"
        }
    }

    fun dismissUpdateDialog() { showUpdateDialog = false }
    fun clearSnackbar() { snackbarMessage = null }
    fun showMessage(msg: String) { snackbarMessage = msg }

    companion object {
        private const val KEY_DEV_NAME = "custom_developer_name"
        private const val KEY_SHOW_TEAM_MODE = "show_team_badge_mode"
        private const val KEY_TEAM_JSON = "team_members_json"
        private const val KEY_THEME_MODE = "app_theme_mode"
        private const val KEY_ACCENT_STYLE = "app_accent_style"
    }
}
