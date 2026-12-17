import java.util.Properties

plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.plugin.compose")
    id("ing.fuyaoskyrocket.ui.apk") version "27.0.0"
}

val productVersion = "27.0.1"
val appBuildTrain = "1A"
val androidVersionBase = 270

fuyaoApk {
    marketingVersion.set(productVersion)
    train.set(appBuildTrain)
    codeBase.set(androidVersionBase)
}

val signingProperties = Properties()
val signingPropertiesFile = rootProject.file("signing.properties")

if (signingPropertiesFile.isFile) {
    signingPropertiesFile.inputStream().use(signingProperties::load)
}

val hasPrivateSigningProperties = listOf(
    "storeFile",
    "storePassword",
    "keyAlias",
    "keyPassword",
).all { key -> !signingProperties.getProperty(key).isNullOrBlank() }

android {
    namespace = "ing.fuyaoskyrocket.colorpicker"
    compileSdk = 37
    compileSdkMinor = 2

    defaultConfig {
        applicationId = "ing.fuyaoskyrocket.colorpicker"
        minSdk = 26
        targetSdk = 37
        versionCode = "${androidVersionBase}001".toInt()
        versionName = "${appBuildTrain}1"
        manifestPlaceholders["appLabel"] = "Fuyao Color"
    }

    val releaseSigningConfig = if (hasPrivateSigningProperties) {
        signingConfigs.create("privateRelease") {
            storeFile = rootProject.file(signingProperties.getProperty("storeFile"))
            storePassword = signingProperties.getProperty("storePassword")
            keyAlias = signingProperties.getProperty("keyAlias")
            keyPassword = signingProperties.getProperty("keyPassword")
        }
    } else {
        // Keep the normal release configuration usable on a new checkout.
        // A private keystore from signing.properties replaces this fallback.
        signingConfigs.getByName("debug")
    }

    buildTypes {
        getByName("debug") {
            applicationIdSuffix = ".debug"
            versionNameSuffix = "-debug"
            signingConfig = signingConfigs.getByName("debug")
            manifestPlaceholders["appLabel"] = "Fuyao Color Debug"
        }

        create("debugUnsigned") {
            isDebuggable = true
            applicationIdSuffix = ".debug.unsigned"
            versionNameSuffix = "-debug-unsigned"
            signingConfig = null
            manifestPlaceholders["appLabel"] = "Fuyao Color Debug Unsigned"
        }

        release {
            signingConfig = releaseSigningConfig
            isMinifyEnabled = true
            isShrinkResources = true
        }

        create("releaseUnsigned") {
            initWith(getByName("release"))
            applicationIdSuffix = ".unsigned"
            versionNameSuffix = "-unsigned"
            signingConfig = null
            manifestPlaceholders["appLabel"] = "Fuyao Color Release Unsigned"
        }
    }

    buildFeatures {
        compose = true
        buildConfig = false
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }

}

dependencies {
    debugImplementation("ing.fuyaoskyrocket.ui:diagnostics:27.0.0")
    add("debugUnsignedImplementation", "ing.fuyaoskyrocket.ui:diagnostics:27.0.0")
    implementation("ing.fuyaoskyrocket.ui:liquidglass:27.0.0")
    implementation("androidx.core:core-ktx:1.16.0")
    implementation("androidx.lifecycle:lifecycle-viewmodel-compose:2.11.0")
    implementation("androidx.activity:activity-compose:1.11.0")
    implementation("androidx.window:window:1.3.0")

    implementation(platform("androidx.compose:compose-bom:2026.06.01"))
    implementation("androidx.compose.ui:ui")
    implementation("androidx.compose.ui:ui-graphics")
    implementation("androidx.compose.material3:material3")
    implementation("androidx.compose.material3:material3-window-size-class")
}
