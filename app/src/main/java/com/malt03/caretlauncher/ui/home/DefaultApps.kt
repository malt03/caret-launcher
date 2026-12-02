package com.malt03.caretlauncher.ui.home

import android.content.ComponentName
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
import com.malt03.caretlauncher.data.ShareTargetStore

/**
 * What a new install starts with, found by the roles' intents as Launcher3's default workspace finds
 * its apps (AutoInstallsLayout.ResolveParser), since no app is on every device: the app on the home
 * screen (docs/spec.md 5.1) and the share button (docs/spec.md 2.7).
 */
internal object DefaultApps {
    private val BROWSER = Intent.makeMainSelectorActivity(Intent.ACTION_MAIN, Intent.CATEGORY_APP_BROWSER)

    /** The home screen's app: the first role the device has an app for. Settings, which the CDD requires, is the last. */
    private val ROLES = listOf(
        BROWSER,
        Intent(MediaStore.INTENT_ACTION_STILL_IMAGE_CAMERA),
        Intent(Intent.ACTION_DIAL),
        Intent(Settings.ACTION_SETTINGS),
    )

    /** The app the home screen starts with: the launcher activity of the first role's app. */
    fun findHomeApp(context: Context): LauncherActivityInfo? {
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
     * The share button a new install starts with: the default browser's first activity that takes
     * shared text (ShareTargetStore.sendIntent), or null when it takes none.
     */
    fun findShareTarget(context: Context): ComponentName? {
        val pm = context.packageManager
        val browser = defaultPackage(pm, BROWSER)?.takeIf { it != context.packageName } ?: return null
        return pm.queryIntentActivities(ShareTargetStore.sendIntent().setPackage(browser), PackageManager.MATCH_DEFAULT_ONLY)
            .firstOrNull { it.activityInfo.exported }
            ?.activityInfo?.let { ComponentName(it.packageName, it.name) }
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
