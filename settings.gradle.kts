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
plugins {
    id("org.gradle.toolchains.foojay-resolver-convention") version "1.0.0"
}
dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        google()
        mavenCentral()
    }
}

rootProject.name = "Caret Launcher"
include(":app")

// Code copied from AOSP (docs/launcher3-porting.md)
include(":launcher3")
project(":launcher3").projectDir = file("third_party/launcher3")
include(":iconloaderlib")
project(":iconloaderlib").projectDir = file("third_party/systemui/iconloaderlib")
include(":msdllib")
// CaretLauncher: Launcher3's own Gradle module for the widget picker.
include(":widgetpicker")
project(":widgetpicker").projectDir = file("third_party/launcher3/modules/widgetpicker")
// CaretLauncher: Launcher3's Compose components the widget picker uses (modules/composelib).
include(":launchercomposelib")
project(":launchercomposelib").projectDir = file("third_party/launcher3/modules/composelib")
project(":msdllib").projectDir = file("third_party/systemui/msdllib")
// The share sheet's grid item and stacked app dialog (docs/spec.md 2.7)
include(":intentresolver")
project(":intentresolver").projectDir = file("third_party/intentresolver")

// Stand-ins for the parts of AOSP the copied code depends on
include(":launcher3-compat")
project(":launcher3-compat").projectDir = file("compat/launcher3")

// The store screenshots' helper APK (scripts/store-screenshots.py)
include(":store-tools")
project(":store-tools").projectDir = file("store/tools")
