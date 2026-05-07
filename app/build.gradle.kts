import org.jetbrains.kotlin.gradle.dsl.JvmTarget

plugins {
    alias(libs.plugins.ksp)
    alias(libs.plugins.hilt.android)
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.android)
    alias(libs.plugins.kotlin.compose)
}

android {
    namespace = "com.khorosho.proddraft"
    compileSdk {
        version = release(androidConfig.versions.compileSdk.get().toInt())
    }

    defaultConfig {
        applicationId = "com.khorosho.proddraft"
        minSdk = androidConfig.versions.minSdk.get().toInt()
        targetSdk = androidConfig.versions.targetSdk.get().toInt()
        versionCode = androidConfig.versions.versionCode.get().toInt()
        versionName = androidConfig.versions.versionName.get()

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

    buildTypes {
        release {
            isMinifyEnabled = false
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
        }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.toVersion(androidConfig.versions.java.get())
        targetCompatibility = JavaVersion.toVersion(androidConfig.versions.java.get())
    }
    buildFeatures {
        compose = true
    }
}

kotlin {
    compilerOptions {
        jvmTarget.set(JvmTarget.valueOf(androidConfig.versions.kotlinJvmTargetName.get()))
    }
}

dependencies {
    // Internal
    implementation(projects.sources.core.uikit)
    implementation(projects.sources.core.network)
    implementation(projects.sources.core.vibration)
    implementation(projects.sources.feature.navigation)

    // Logcat View
    implementation(libs.logcatviewer) {
        exclude(group = "com.android.support", module = "support-v4")
    }

    // Dagger Hilt
    implementation(libs.hilt.android)
    ksp(libs.hilt.android.compiler)
    implementation(libs.androidx.hilt.navigation.compose)

    // Core
    implementation(libs.androidx.activity.compose)
    implementation(platform(libs.androidx.compose.bom))
    implementation(libs.androidx.compose.ui)
    implementation(libs.androidx.compose.material3)
}
