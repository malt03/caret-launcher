package com.malt03.caretlauncher.ui

import android.app.Activity
import android.app.AlertDialog
import android.app.role.RoleManager
import android.content.ActivityNotFoundException
import android.content.Context
import android.content.Intent
import android.os.SystemClock
import android.provider.Settings
import androidx.core.content.edit
import com.malt03.caretlauncher.R

/**
 * docs/spec.md 1.5: opened from its icon in another launcher while it is not the default home app,
 * the home screen asks to become it, at the opens [asksOn] picks. "Set as default" asks the system
 * for the home role; "Just try it" closes the dialog. The framework's dialog, as SearchTermsDialog's.
 */
object DefaultHomeDialog {
    /** LauncherActivity's request code for the home role, apart from Launcher3's (LauncherConstants). */
    const val REQUEST_HOME_ROLE = 100

    /**
     * A role request that comes back denied sooner than this showed no dialog: the user chose
     * "Don't ask again" before, or the device does not offer one.
     */
    private const val AUTO_DENIED_MS = 500L

    private var requestedAt = 0L

    private const val PREFS = "default_home_dialog"
    private const val KEY_ICON_OPENS = "icon_opens"

    /**
     * Whether the [open]-th icon open (counted from 1) asks: the 1st, 3rd, 7th, 15th and so on
     * (2^k - 1), so that the opens between two asks double.
     */
    fun asksOn(open: Int): Boolean = open >= 1 && open and (open + 1) == 0

    /** Counts an icon open while the app is not the default home app; whether this one asks. */
    fun countIconOpen(context: Context): Boolean {
        val prefs = context.getSharedPreferences(PREFS, Context.MODE_PRIVATE)
        val open = prefs.getInt(KEY_ICON_OPENS, 0) + 1
        prefs.edit { putInt(KEY_ICON_OPENS, open) }
        return asksOn(open)
    }

    /** While the app is the default home app, the count starts over: leaving it asks at the next open. */
    fun resetIconOpens(context: Context) {
        val prefs = context.getSharedPreferences(PREFS, Context.MODE_PRIVATE)
        if (prefs.contains(KEY_ICON_OPENS)) prefs.edit { remove(KEY_ICON_OPENS) }
    }

    /** The intent is the app icon's (the activity-alias's MAIN and LAUNCHER). */
    fun isFromIcon(intent: Intent?): Boolean =
        intent?.action == Intent.ACTION_MAIN && intent.hasCategory(Intent.CATEGORY_LAUNCHER)

    fun isDefaultHome(context: Context): Boolean =
        context.getSystemService(RoleManager::class.java).isRoleHeld(RoleManager.ROLE_HOME)

    /**
     * Shows the dialog. [onRequest] runs as "Set as default" opens the system's request over the
     * home screen, whose result goes to [onRoleResult]. [onDismiss] gets whether "Set as default" closed it:
     * then the home screen gets the focus back when it resumes.
     */
    fun show(activity: Activity, onRequest: () -> Unit, onDismiss: (requested: Boolean) -> Unit): AlertDialog {
        var requested = false
        val dialog = AlertDialog.Builder(activity)
            .setTitle(activity.getString(R.string.default_home_title, activity.getString(R.string.app_name)))
            .setPositiveButton(R.string.default_home_set) { _, _ ->
                requested = true
                requestHomeRole(activity, onRequest)
            }
            .setNegativeButton(R.string.default_home_try, null)
            .setOnDismissListener { onDismiss(requested) }
            .create()
        dialog.show()
        return dialog
    }

    /**
     * RoleManager's request for the home role, which the system shows as its own dialog; where it
     * is not available, the system's "Default home app" settings.
     */
    @Suppress("DEPRECATION")
    private fun requestHomeRole(activity: Activity, onRequest: () -> Unit) {
        val roleManager = activity.getSystemService(RoleManager::class.java)
        if (!roleManager.isRoleAvailable(RoleManager.ROLE_HOME)) {
            openHomeSettings(activity)
            return
        }
        requestedAt = SystemClock.uptimeMillis()
        onRequest()
        // The framework's activity has no ActivityResultLauncher; Launcher3's requests go the same
        // way (Launcher.startActivityForResult).
        activity.startActivityForResult(roleManager.createRequestRoleIntent(RoleManager.ROLE_HOME), REQUEST_HOME_ROLE)
    }

    /**
     * LauncherActivity.onActivityResult for [REQUEST_HOME_ROLE]: a request the system denied at once,
     * without asking, opens the settings instead, where the user can still choose this app.
     */
    fun onRoleResult(activity: Activity, resultCode: Int) {
        if (resultCode == Activity.RESULT_OK || isDefaultHome(activity)) return
        if (SystemClock.uptimeMillis() - requestedAt < AUTO_DENIED_MS) openHomeSettings(activity)
    }

    private fun openHomeSettings(activity: Activity) {
        try {
            activity.startActivity(Intent(Settings.ACTION_HOME_SETTINGS))
        } catch (e: ActivityNotFoundException) {
            try {
                activity.startActivity(Intent(Settings.ACTION_MANAGE_DEFAULT_APPS_SETTINGS))
            } catch (e: ActivityNotFoundException) {
                // No settings to open; the home screen stays as it is.
            }
        }
    }
}
