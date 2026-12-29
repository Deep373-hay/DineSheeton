# Dinecision 🍽️✨

**Smart Food & Grocery Management App for Indian Households**  
Developed by **Deep** (with editable 6-Member Presentation Group credits) • Built with **Kotlin 2.0 + Jetpack Compose + Material 3**.

- **App Name:** `Dinecision`
- **Package ID:** `com.deep.dinecision`
- **Current Version:** `v1.2.0` (`versionCode = 3`)

---

## ✨ What's New in v1.2.0

1. **Default Credit: `Developed by Deep`** — Shows `Developed by Deep` out of the box (and Slot 1 = `Deep`), while still letting any of the 6 team members customize their presenter name inside the Team sheet (`SharedPreferences` persisted).
2. **Play Protect Minimum-Permissions Cleanup** — Removed the restricted `REQUEST_INSTALL_PACKAGES` permission and `FileProvider` self-installer (following [Google Play Protect Developer Guidance](https://developers.google.com/android/play-protect/warning-dev-guidance)), leaving only `INTERNET` so the app checks GitHub Releases cleanly and never acts like an APK dropper.
3. **v2 + v3 APK Signing & In-Place Updates** — Signed with persistent keystore (`app/dinecision-release.jks`) with v2 + v3 signature schemes enabled so every future release updates right over the installed app **without uninstalling** or losing saved data.
4. **Glassy Premium UI** — Ambient mint/emerald backdrop, translucent frosted cards, floating glass dock navigation bar, and glossy gradient CTAs.

> **Why Google Play Protect may still warn on sideloaded APKs:** Any brand-new APK distributed outside Google Play with a self-signed certificate can still show an unknown-developer / Play Protect prompt on some phones. For 100% warning-free installs for everyone, publish to **Google Play Console** (Internal/Closed Testing) or submit an official appeal in Play Console after removing sensitive permissions.

---

## 📦 Download & Future Updates

- Download **`Dinecision-v1.2.0.apk`** from [Releases](https://github.com/Deep373-hay/DineSheeton/releases) (or Actions → `Dinecision-Android-APK`).
- For future updates, push a new tag (e.g., `git tag v1.3.0 && git push origin v1.3.0`) — GitHub Actions builds the signed APK with a higher `versionCode` and publishes it automatically.
