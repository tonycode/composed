rootProject.name = "plugins"

plugins {
    id("dev.panuszewski.typesafe-conventions") version "0.12.2" // https://github.com/radoslaw-panuszewski/typesafe-conventions-gradle-plugin
}

@Suppress("UnstableApiUsage")
dependencyResolutionManagement {
    repositoriesMode = RepositoriesMode.FAIL_ON_PROJECT_REPOS

    repositories {
        gradlePluginPortal() // https://plugins.gradle.org
        google() // https://maven.google.com/web/index.html - Android-specific artifacts
    }

    // `libs` version catalog is inherited from the root build by typesafe-conventions
}

// https://docs.gradle.org/current/userguide/declaring_dependencies.html#sec:type-safe-project-accessors
enableFeaturePreview("TYPESAFE_PROJECT_ACCESSORS")

include(":checks")
include(":git-info")
include(":convention-module-data")
include(":convention-module-domain")
include(":convention-module-presentation")
include(":convention-module-ui")
