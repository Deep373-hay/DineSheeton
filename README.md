# DineSheeton 🍽️🛒

**Smart Food & Grocery Management App for Indian Households**  
Built with **Kotlin + Jetpack Compose + Material 3** for Android presentation & demo.

---

## 📱 Features Implemented

1. **Onboarding & Welcome Carousel** — Illustrated introduction to meal planning, pantry tracking, family allergy safety, and budget deals, plus quick login preview.
2. **Home Dashboard** — Monthly grocery budget progress (`₹4,200 / ₹6,000`), pantry expiry summary, today’s dinner plan with missing-ingredient alerts, 2×2 quick actions (`Scan / Add Item`, `Smart List`, `Nearby Stores`, `Weekly Menu`), and nearby budget deal highlights.
3. **Personalized Meal Planner** — Weekly day switcher (`Today (Tue)` → `Sun`), dietary filter chips (`Low-Oil`, `Nut-Free`, `Veg & Non-Veg Mixed`, `4 Servings`), Indian meal cards with custom photos, dynamic missing-ingredient alerts, ingredient-vs-pantry detail sheet, allergen safety notes, and daily nutrition ring summary (Calories, Protein, Carbs).
4. **Pantry Inventory Management** — Live ingredient search, category chips with live counts (`All`, `Produce`, `Grains & Dal`, `Dairy`, `Spices`), 48-hour expiry warning filter, stock level bars, mark-finished auto-restock flow, and floating `+ Add Item` button with quick barcode scanner simulation.
5. **Smart Shopping List** — Auto-generated missing ingredients & low-stock restock alerts with toggleable checkboxes, inline quick-add, move-checked-to-pantry action (auto-updates monthly budget), Smart Store Recommendation card (`Gupta Kirana Store • 320m`), and Share Shopping List (clipboard & Android share sheet).
6. **Budget & Verified Deals** — Editable monthly grocery budget, verified discounted product cards with strikethrough MRP, savings tags, batch number, manufacturing/expiry date, FSSAI license info, storage notes, one-tap deal claiming, and interactive neighborhood store map preview.
7. **Multiple Household User Profiles** — Manage individual family members (`Priya`, `Rahul`, `Aarav`, `Kamla Devi`) with dietary preferences & allergies, plus add new household members dynamically.
8. **Nearby Grocery Stores** — Stylized neighborhood map with pins and partner store cards showing distance, rating, shopping-list match count, estimated total, active deals, and open hours.

---

## 🛠️ Tech Stack

- **Language:** Kotlin 2.0.0
- **UI Toolkit:** Jetpack Compose (BOM `2024.06.00`) + Material 3
- **Architecture:** Single-activity Compose app with reactive `ViewModel` state (`DineSheetonViewModel`)
- **Build System:** Gradle 8.8 + Android Gradle Plugin 8.5.2
- **Android Target:** `minSdk 24` • `targetSdk 35` • `compileSdk 35`
- **CI/CD:** GitHub Actions (`.github/workflows/build-apk.yml`) automatically builds both Debug & Release APKs on push.

---

## 📦 Download Presentation APK

1. Open the **Releases** tab on this GitHub repository to download `DineSheeton-v1.0.0.apk`, **or**
2. Open the **Actions** tab → latest **Build DineSheeton APK** run → download **DineSheeton-Android-APK**.

### Local Build

```bash
gradle assembleRelease
# Output: app/build/outputs/apk/release/app-release.apk
```

*(Developed as a presentation prototype with realistic offline sample data — no backend or API keys required!)*
