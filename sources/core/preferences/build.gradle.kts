import org.jetbrains.kotlin.gradle.dsl.JvmTarget

plugins {
    alias(libs.plugins.ksp)
    alias(libs.plugins.hilt.android)
    alias(libs.plugins.android.library)
    alias(libs.plugins.kotlin.android)
}

android {
    namespace = "com.khorosho.core.preferences"
    compileSdk {
        version = release(androidConfig.versions.compileSdk.get().toInt())
    }

    defaultConfig {
        minSdk = androidConfig.versions.minSdk.get().toInt()

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
        consumerProguardFiles("consumer-rules.pro")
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
}

kotlin {
    compilerOptions {
        jvmTarget.set(JvmTarget.valueOf(androidConfig.versions.kotlinJvmTargetName.get()))
    }
}

dependencies {
    // Internal
    implementation(projects.sources.core.utils)

    // Dagger Hilt
    implementation(libs.hilt.android)
    ksp(libs.hilt.android.compiler)

    // Core
    implementation(libs.androidx.core.ktx)
}
