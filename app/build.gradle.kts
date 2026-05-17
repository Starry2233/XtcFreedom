plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
    id("org.jetbrains.kotlin.plugin.compose")
}

android {
    namespace = "com.xtc.freedom"
    compileSdk = 37

    defaultConfig {
        applicationId = "com.xtc.freedom"
        minSdk = 26
        targetSdk = 34
        versionCode = 3
        versionName = "1.2.2"
    }

    buildTypes {
        release {
            isMinifyEnabled = false
            proguardFiles(getDefaultProguardFile("proguard-android-optimize.txt"), "proguard-rules.pro")
        }
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }

    buildFeatures {
        compose = true
    }
}

dependencies {
    // Compose BOM
    val composeBom = platform("androidx.compose:compose-bom:2024.10.01")
    implementation(composeBom)
    implementation("androidx.compose.material3:material3")
    implementation("androidx.compose.ui:ui")
    implementation("androidx.compose.ui:ui-tooling-preview")
    implementation("androidx.compose.foundation:foundation")
    implementation("androidx.activity:activity-compose:1.9.3")
    debugImplementation("androidx.compose.ui:ui-tooling")

    // MIUIX KMP — 纯 Compose MIUI 风格组件库
    implementation("top.yukonga.miuix.kmp:miuix-core-android:0.9.1")
    implementation("top.yukonga.miuix.kmp:miuix-ui-android:0.9.1")
    implementation("top.yukonga.miuix.kmp:miuix-preference-android:0.9.1")
    implementation("top.yukonga.miuix.kmp:miuix-navigation3-ui-android:0.9.1")

    // NavigationEvent — MIUIX SpinnerPreference 依赖
    implementation("androidx.navigationevent:navigationevent:1.1.1")
    implementation("androidx.navigationevent:navigationevent-compose:1.1.1")
    implementation("androidx.navigation3:navigation3-runtime:1.1.1")

    // AppCompat — 仅用于 Activity 主题
    implementation("androidx.appcompat:appcompat:1.6.1")

    // Xposed API (provided scope — 不打包进 APK)
    compileOnly("de.robv.android.xposed:api:82")
    compileOnly("de.robv.android.xposed:api:82:sources")
}

kotlin {
    compilerOptions {
        jvmTarget.set(org.jetbrains.kotlin.gradle.dsl.JvmTarget.JVM_17)
    }
}
