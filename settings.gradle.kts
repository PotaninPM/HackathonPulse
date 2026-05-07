pluginManagement {
    repositories {
        google {
            content {
                includeGroupByRegex("com\\.android.*")
                includeGroupByRegex("com\\.google.*")
                includeGroupByRegex("androidx.*")
            }
        }
        mavenCentral()
        gradlePluginPortal()
    }
}
dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        google()
        mavenCentral()
        maven("https://jitpack.io")
    }
    versionCatalogs {
        create("androidConfig") {
            from(files("gradle/android.versions.toml"))
        }
    }
}

enableFeaturePreview("TYPESAFE_PROJECT_ACCESSORS")

rootProject.name = "Pulse"
include(":app")
include(":sources")
include(":sources:core")
include(":sources:common")
include(":sources:feature")
include(":sources:core:utils")
include(":sources:core:uikit")
include(":sources:core:vibration")
include(":sources:core:preferences")
//include(":sources:core:network")
include(":sources:feature:auth")
include(":sources:feature:home")
include(":sources:feature:navigation")
include(":sources:common:auth")
include(":sources:common:user")
include(":sources:common:gamification")
include(":sources:common:feed")
include(":sources:core:network")
include(":sources:feature:profile")
include(":sources:feature:author_details")
include(":sources:feature:debug_menu")
