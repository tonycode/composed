plugins {
    alias(libs.plugins.android.library)
    alias(libs.plugins.kotlin.compose)

    id("convention.ktlint")
}

kotlin {
    jvmToolchain(libs.versions.java.get().toInt())
}

android {
    defaultConfig {
        minSdk = libs.versions.minSdk.get().toInt()
        consumerProguardFile("consumer-rules.pro")

        // testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

    compileSdk {
        version =
            release(libs.versions.compileSdk.get().toInt()) {
                minorApiLevel = libs.versions.compileSdkMinor.get().toInt()
            }
    }
    buildToolsVersion = libs.versions.buildTools.get()

    val javaVersionString = libs.versions.java.get()
    val javaVersion = JavaVersion.toVersion(javaVersionString.toInt())
    compileOptions {
        sourceCompatibility = javaVersion
        targetCompatibility = javaVersion
        isCoreLibraryDesugaringEnabled = true // see the coreLibraryDesugaring dependency below
    }

    buildFeatures {
        compose = true
    }

    buildTypes {
        debug {
            isMinifyEnabled = false
            isShrinkResources = false
            enableUnitTestCoverage = true
            //enableAndroidTestCoverage = true
        }
    }

    // testOptions {
    //     unitTests {
    //         isIncludeAndroidResources = true
    //         isReturnDefaultValues = true
    //     }
    // }
    // testCoverage {
    //     jacocoVersion = libs.versions.jacoco.get()
    // }
}

dependencies {
    // Core
    implementation(platform(libs.kotlin.bom)) // Align versions of all Kotlin components
    implementation(libs.kotlin.stdlib)
    implementation(libs.androidx.core.ktx)
    // java.time requires desugaring on minSdk < 26, see docs/maintenance-notes.md
    coreLibraryDesugaring(libs.desugar.jdkLibs)

    // UI
    implementation(platform(libs.androidx.compose.bom))
    implementation(libs.androidx.compose.ui)
    implementation(libs.androidx.compose.ui.tooling.preview)
    implementation(libs.androidx.compose.material3)
}
