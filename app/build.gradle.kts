plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
    id("org.jetbrains.kotlin.plugin.compose")
}

val releaseVersionCode = (project.findProperty("appVersionCode") as? String)?.toIntOrNull() ?: 4
val releaseVersionName = (project.findProperty("appVersionName") as? String) ?: "1.3.0"

android {
    namespace = "com.dinesheeton.app"
    compileSdk = 35

    defaultConfig {
        applicationId = "com.deep.dinecision"
        minSdk = 24
        targetSdk = 35
        versionCode = releaseVersionCode
        versionName = releaseVersionName

        buildConfigField("String", "GITHUB_REPO", "\"Deep373-hay/DineSheeton\"")

        vectorDrawables {
            useSupportLibrary = true
        }
    }

    signingConfigs {
        create("releaseStable") {
            storeFile = file("dinecision-release.jks")
            storePassword = System.getenv("DINECISION_STORE_PASSWORD") ?: "dinecision2026"
            keyAlias = System.getenv("DINECISION_KEY_ALIAS") ?: "dinecision"
            keyPassword = System.getenv("DINECISION_KEY_PASSWORD") ?: "dinecision2026"
            enableV1Signing = true
            enableV2Signing = true
            enableV3Signing = true
        }
    }

    buildTypes {
        release {
            isMinifyEnabled = false
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
            signingConfig = signingConfigs.getByName("releaseStable")
        }
        debug {
            isDebuggable = true
            signingConfig = signingConfigs.getByName("releaseStable")
        }
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }

    kotlinOptions {
        jvmTarget = "17"
    }

    buildFeatures {
        compose = true
        buildConfig = true
    }

    packaging {
        resources {
            excludes += "/META-INF/{AL2.0,LGPL2.1}"
        }
    }
}

dependencies {
    implementation("androidx.core:core-ktx:1.13.1")
    implementation("androidx.lifecycle:lifecycle-runtime-ktx:2.8.3")
    implementation("androidx.lifecycle:lifecycle-viewmodel-compose:2.8.3")
    implementation("androidx.activity:activity-compose:1.9.0")

    val composeBom = platform("androidx.compose:compose-bom:2024.06.00")
    implementation(composeBom)
    implementation("androidx.compose.ui:ui")
    implementation("androidx.compose.ui:ui-graphics")
    implementation("androidx.compose.ui:ui-tooling-preview")
    implementation("androidx.compose.material3:material3")
    implementation("androidx.compose.material:material-icons-extended")
    implementation("androidx.compose.animation:animation")
}
