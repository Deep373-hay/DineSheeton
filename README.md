# Dinecision 🍽️✨

**Smart Food & Grocery Management App for Indian Households**  
Built with **Kotlin 2.0 + Jetpack Compose + Material 3** featuring a **Glassy Premium UI**, **customizable 6-Member Team Credits**, **consistent signing for in-place updates**, and a built-in **GitHub Releases In-App Auto-Updater**.

- **App Name:** `Dinecision`
- **Package ID:** `com.deep.dinecision`
- **Current Version:** `v1.1.0`

---

## ✨ What's New in v1.1.0

1. **Official `Dinecision` Name, Custom Logo & Package ID (`com.deep.dinecision`)**
2. **Glassy & Premium UI** — Ambient emerald/mint mesh glow backdrop, translucent frosted glass cards with specular gradient borders, floating glass dock navigation bar, and glossy gradient CTAs.
3. **Custom "Developed by" & 6-Member Group Credits (Persisted!)** — Tap the top-right **Team** icon or the **`Developed by …`** pill on Onboarding/Home to customize your presenter name or edit all 6 group member slots (saved automatically via `SharedPreferences`).
4. **Update Without Uninstalling** — Persistent release keystore (`app/dinecision-release.jks`) + auto-incrementing `versionCode` in GitHub Actions guarantees seamless in-place APK upgrades keeping all saved data intact.
5. **In-App Auto-Updater** — Automatically checks GitHub Releases (`Check for Updates` button inside Team sheet), downloads the latest APK with live progress, and launches Android's installer via `FileProvider`.

> **Note:** `app/dinecision-release.jks` is a shared **presentation-only** signing keystore so every teammate and GitHub Actions run produces compatible APKs that upgrade smoothly without uninstalling. Replace it with a private GitHub Secret keystore before any Play Store / production release.

---

## 📦 Download & Future Updates

- Download **`Dinecision-v1.1.0.apk`** from the [Releases](https://github.com/Deep373-hay/DineSheeton/releases) page (or Actions → `Dinecision-Android-APK`).
- For future updates, simply push a new git tag (e.g., `git tag v1.2.0 && git push origin v1.2.0`). GitHub Actions builds the signed APK and users can update **directly inside the app** without uninstalling!
