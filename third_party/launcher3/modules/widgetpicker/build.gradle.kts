// CaretLauncher: build file for Launcher3's modules/widgetpicker (android-17.0.0_r2), whose sources
// are copied as is. Written from upstream's Android.bp and build.gradle.kts (which needs the
// platform tree), tracked as ref= in UPSTREAM.md. Upstream builds each folder as its own library;
// here they are one module, as upstream's build.gradle.kts does. Dagger runs with KSP, as kapt
// does not work with AGP's built-in Kotlin. The aconfig flags (com_android_launcher3_flags_lib)
// come from the compat module's Flags.
plugins {
    alias(libs.plugins.android.library)
    alias(libs.plugins.compose.compiler)
    alias(libs.plugins.kotlin.parcelize)
    alias(libs.plugins.ksp)
}

android {
    namespace = "com.android.launcher3.widgetpicker"
    compileSdk { version = release(37) { minorApiLevel = 2 } }
    defaultConfig { minSdk = 37 }
    buildFeatures { compose = true }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
    sourceSets {
        named("main") {
            val dirs = listOf(
                "annotations/src",
                "component/src",
                "cui_reporter/src",
                "data/src",
                "domain/src",
                "event_listeners/src",
                "shared/src",
                "ui/src",
                "ui_components/src",
                "ui_data_types/src",
                "ui_theme/src",
            )
            java.setSrcDirs(dirs)
            kotlin.setSrcDirs(dirs)
            res.setSrcDirs(listOf("ui_components/res"))
            manifest.srcFile("AndroidManifest.xml")
        }
    }
}

dependencies {
    implementation(project(":launcher3-compat"))
    implementation(libs.androidx.core)
    implementation(libs.dagger)
    ksp(libs.dagger.compiler)

    // Compose UI dependencies
    implementation(libs.androidx.compose.ui)
    implementation(libs.androidx.compose.foundation)
    implementation(libs.androidx.compose.material3)
    implementation(libs.androidx.activity.compose)

    // Other UI dependencies
    implementation(libs.androidx.compose.material3.window.size.cls)
    implementation(libs.androidx.window)

    implementation(libs.androidx.compose.material.icons.extended)
    implementation(libs.androidx.compose.ui.tooling.preview)

    // Compose UI Components from main Launcher
    implementation(project(":launchercomposelib"))
}
