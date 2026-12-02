package com.malt03.caretlauncher.ui.home

import android.content.Context
import android.content.Intent
import android.content.pm.ApplicationInfo
import android.content.pm.LauncherActivityInfo
import android.content.pm.LauncherApps
import android.content.pm.PackageManager
import android.content.pm.ResolveInfo
import android.os.Process
import android.provider.MediaStore
import android.provider.Settings

/**
 * The app the home screen starts with (docs/spec.md 5.1): the first role of [ROLES] that the device
 * has an app for, found by its intent as Launcher3's default workspace finds its apps
 * (AutoInstallsLayout.ResolveParser), since no app is on every device. Settings is the last, which
 * the CDD requires.
 */
internal object DefaultHomeApp {
    private val ROLES = listOf(
        Intent.makeMainSelectorActivity(Intent.ACTION_MAIN, Intent.CATEGORY_APP_BROWSER),
        Intent(MediaStore.INTENT_ACTION_STILL_IMAGE_CAMERA),
        Intent(Intent.ACTION_DIAL),
        Intent(Settings.ACTION_SETTINGS),
    )

    fun find(context: Context): LauncherActivityInfo? {
        val pm = context.packageManager
        val launcherApps = context.getSystemService(LauncherApps::class.java)
        for (role in ROLES) {
            val packageName = defaultPackage(pm, role) ?: continue
            if (packageName == context.packageName) continue
            // AutoInstallsLayout: the package's launcher activity, not the one handling the role.
            launcherApps.getActivityList(packageName, Process.myUserHandle()).firstOrNull()?.let { return it }
        }
        return null
    }

    /**
     * The package the role opens. AutoInstallsLayout.ResolveParser: with no default (the system's
     * chooser would open), the one system app among the choices, or none.
     */
    private fun defaultPackage(pm: PackageManager, intent: Intent): String? {
        val resolved = pm.resolveActivity(intent, PackageManager.MATCH_DEFAULT_ONLY) ?: return null
        val choices = pm.queryIntentActivities(intent, PackageManager.MATCH_DEFAULT_ONLY)
        if (choices.any { it.isSameActivity(resolved) }) return resolved.activityInfo.packageName
        return choices
            .filter { it.activityInfo.applicationInfo.flags and ApplicationInfo.FLAG_SYSTEM != 0 }
            .map { it.activityInfo.packageName }
            .distinct()
            .singleOrNull()
    }

    private fun ResolveInfo.isSameActivity(other: ResolveInfo) =
        activityInfo.packageName == other.activityInfo.packageName && activityInfo.name == other.activityInfo.name
}
