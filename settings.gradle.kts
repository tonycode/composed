rootProject.name = "composed"

@Suppress("UnstableApiUsage")
pluginManagement {
    repositories {
        google { // https://maven.google.com/web/index.html
            mavenContent {
                includeGroupAndSubgroups("android")
                includeGroupAndSubgroups("androidx")
                includeGroupAndSubgroups("com.android")
                includeGroupAndSubgroups("com.google")
            }
        }
        gradlePluginPortal() // https://plugins.gradle.org
        mavenCentral() // https://repo.maven.apache.org/maven2/
    }
}

plugins {
    id("org.gradle.toolchains.foojay-resolver-convention") version "1.0.0"
}

@Suppress("UnstableApiUsage")
dependencyResolutionManagement {
    repositoriesMode = RepositoriesMode.FAIL_ON_PROJECT_REPOS

    repositories {
        // https://mvnrepository.com/ - find repository & artifact version for a given package

        google { // https://maven.google.com/web/index.html - Android-specific artifacts
            mavenContent {
                includeGroupAndSubgroups("android")
                includeGroupAndSubgroups("androidx")
                includeGroupAndSubgroups("com.android")
                includeGroupAndSubgroups("com.google")
            }
        }
        mavenCentral() // https://repo.maven.apache.org/maven2/
        // maven("https://jitpack.io")

        // mavenLocal()  // ~/.m2/repository
    }
}

// https://github.com/radoslaw-panuszewski/typesafe-conventions-gradle-plugin#usage - must not be inside `pluginManagement {}`
includeBuild("gradle/plugins")

// https://docs.gradle.org/current/userguide/declaring_dependencies.html#sec:type-safe-project-accessors
enableFeaturePreview("TYPESAFE_PROJECT_ACCESSORS")
// https://docs.gradle.org/current/userguide/configuration_cache_enabling.html#config_cache:stable
enableFeaturePreview("STABLE_CONFIGURATION_CACHE")

include("app")
include("common:currency:domain")
include("common:currency:presentation")
include("common:datetime:domain")
include("common:datetime:presentation")
include("common:designsystem:presentation")
include("common:designsystem:ui")
include("common:strings:presentation")
include("demos:comida-app")
include("demos:mbank-app:data")
include("demos:mbank-app:domain")
include("demos:mbank-app:presentation")
include("demos:mbank-app:ui")
