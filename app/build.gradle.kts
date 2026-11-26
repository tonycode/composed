import java.text.SimpleDateFormat
import java.util.Date
import java.util.TimeZone

plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.ksp)
    alias(libs.plugins.hilt)
    alias(libs.plugins.kotlin.compose)

    id("convention.git-info")
    id("convention.ktlint")
}

kotlin {
    jvmToolchain(
        libs.versions.java
            .get()
            .toInt(),
    )
}

android {
    namespace = "dev.tonycode.composed"

    defaultConfig {
        applicationId = "dev.tonycode.composed"
        versionCode = 1
        versionName = "1.0.0"
        base.archivesName = "composed-v$versionName-build_$versionCode"

        minSdk =
            libs.versions.minSdk
                .get()
                .toInt()
        targetSdk =
            libs.versions.targetSdk
                .get()
                .toInt()

        @Suppress("UnstableApiUsage")
        androidResources.localeFilters += listOf("en")

        // build info
        buildConfigField("String", "APP_NAME", "\"${ rootProject.name }\"")
        buildConfigField("String", "GIT_BRANCH_NAME", "\"${ gitInfo.branchName.get() }\"")
        buildConfigField("String", "GIT_COMMIT_ID", "\"${ gitInfo.commitId.get() }\"")
        buildConfigField(
            "String",
            "BUILD_TIME",
            "\"${
                SimpleDateFormat("yyyy.MM.dd EEE 'at' HH:mm:ss.SSS z")
                    .apply { timeZone = TimeZone.getTimeZone("GMT") }
                    .format(Date(System.currentTimeMillis()))
            }\"",
        )
        buildConfigField("long", "BUILD_TIME_MILLIS", "${ System.currentTimeMillis() }L")
    }

    compileSdk {
        version =
            release(
                libs.versions.compileSdk
                    .get()
                    .toInt(),
            ) {
                minorApiLevel =
                    libs.versions.compileSdkMinor
                        .get()
                        .toInt()
            }
    }
    buildToolsVersion = libs.versions.buildTools.get()

    val javaVersionString = libs.versions.java.get()
    val javaVersion = JavaVersion.toVersion(javaVersionString.toInt())
    compileOptions {
        sourceCompatibility = javaVersion
        targetCompatibility = javaVersion

        // java.time requires desugaring on minSdk < 26. Currently used by:
        // - :common:datetime:presentation - DatetimeFmt
        // - :demos:mbank-app:ui - TransactionCard
        // No dependency needs it, and no other desugared API (java.util.stream, java.util.Optional, ...) is used.
        // https://developer.android.com/studio/write/java8-support#library-desugaring
        isCoreLibraryDesugaringEnabled = true
    }

    buildFeatures {
        buildConfig = true
        compose = true
        resValues = true // for `resValue("string", "app_name", ...)` in build types
    }

    signingConfigs {
        create("release") {
            storeFile = file("../keystore/demo.jks")
            storePassword = "demo12345"
            keyAlias = "key0"
            keyPassword = "demo12345"
        }
    }

    buildTypes {
        debug {
            resValue("string", "app_name", "Composed dbg")
            applicationIdSuffix = ".debug"

            isDebuggable = true
            isMinifyEnabled = false
            isShrinkResources = false
        }

        release {
            resValue("string", "app_name", "Composed")
            signingConfig = signingConfigs.getByName("release")

            isDebuggable = false
            // https://developer.android.com/studio/build/shrink-code
            isMinifyEnabled = true
            isShrinkResources = true
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro",
            )
        }
    }
}

dependencies {
    // Core
    implementation(platform(libs.kotlin.bom)) // Align versions of all Kotlin components
    implementation(libs.kotlin.stdlib) // Use the Kotlin standard library
    implementation(libs.androidx.core.ktx)
    implementation(libs.hilt.android)
    ksp(libs.hilt.android.compiler)
    coreLibraryDesugaring(libs.desugar.jdkLibs)

    // UI
    implementation(projects.common.designsystem.ui)

    implementation(libs.androidx.core.splash)

    implementation(platform(libs.androidx.compose.bom))
    implementation(libs.androidx.activity.compose)
    implementation(libs.androidx.compose.ui)
    implementation(libs.androidx.compose.ui.tooling.preview)
    implementation(libs.android.material)
    implementation(libs.androidx.compose.material3)
    implementation(libs.androidx.compose.material.icons.extended)

    // Demos
    implementation(projects.demos.comidaApp)
    implementation(projects.demos.mbankApp.ui)

    // Debug
    debugImplementation(libs.androidx.compose.ui.tooling)
}
