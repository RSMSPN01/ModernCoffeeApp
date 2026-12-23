
plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.compose)
    alias(libs.plugins.kotlin.serialization)
}

// Read private signing credentials from Gradle properties.
val coffeeStoreFile = providers.gradleProperty("COFFEE_STORE_FILE").orNull
val coffeeStorePassword = providers.gradleProperty("COFFEE_STORE_PASSWORD").orNull
val coffeeKeyAlias = providers.gradleProperty("COFFEE_KEY_ALIAS").orNull
val coffeeKeyPassword = providers.gradleProperty("COFFEE_KEY_PASSWORD").orNull

val hasReleaseCredentials = listOf(
    coffeeStoreFile,
    coffeeStorePassword,
    coffeeKeyAlias,
    coffeeKeyPassword
).all { !it.isNullOrBlank() }

android {
    namespace = "com.example.coffeeapp"

    compileSdk {
        version = release(37)
    }

    defaultConfig {
        applicationId = "com.rsmspn.coffeeapp"
        minSdk = 26
        targetSdk = 37
        versionCode = 1
        versionName = "1.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

    // Reuse the existing release signing key.
    signingConfigs {
        if (hasReleaseCredentials) {
            create("release") {
                storeFile = file(requireNotNull(coffeeStoreFile))
                storePassword = coffeeStorePassword
                keyAlias = coffeeKeyAlias
                keyPassword = coffeeKeyPassword
            }
        }
    }

    buildTypes {
        release {
            isMinifyEnabled = true
            isShrinkResources = true

            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )

            if (hasReleaseCredentials) {
                signingConfig = signingConfigs.getByName("release")
            }
        }
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }

    buildFeatures {
        compose = true
    }
}

dependencies {
    implementation(platform(libs.androidx.compose.bom))

    // Jetpack Compose
    implementation(libs.androidx.activity.compose)
    implementation(libs.androidx.compose.material3)
    implementation(libs.androidx.compose.material.icons.extended)
    implementation(libs.androidx.compose.ui)
    implementation(libs.androidx.compose.ui.graphics)
    implementation(libs.androidx.compose.ui.tooling.preview)

    // Android Core and Lifecycle
    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.lifecycle.runtime.ktx)
    implementation(libs.androidx.lifecycle.viewmodel.compose)

    // Navigation and Serialization
    implementation(libs.androidx.navigation.compose)
    implementation(libs.kotlinx.serialization.json)

    // Testing
    testImplementation(libs.junit)
    androidTestImplementation(platform(libs.androidx.compose.bom))
    androidTestImplementation(libs.androidx.compose.ui.test.junit4)
    androidTestImplementation(libs.androidx.espresso.core)
    androidTestImplementation(libs.androidx.junit)

    // Debug-only dependencies
    debugImplementation(libs.androidx.compose.ui.tooling)
    debugImplementation(libs.androidx.compose.ui.test.manifest)
}
