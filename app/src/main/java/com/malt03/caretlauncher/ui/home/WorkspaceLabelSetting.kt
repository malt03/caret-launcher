package com.malt03.caretlauncher.ui.home

import android.content.Context
import android.content.SharedPreferences
import androidx.core.content.edit

/**
 * Whether the home screen's items hide their names (docs/spec.md 5.1): Launcher3's
 * WORKSPACE_ITEMS_LABEL_HIDDEN, which the system "Wallpaper & style" app changes through
 * [com.malt03.caretlauncher.provider.CustomizationProvider]. CaretLauncher: hidden unless that app
 * turns them on (Launcher3 shows them by default).
 */
class WorkspaceLabelSetting(context: Context) {
    private val prefs: SharedPreferences =
        context.getSharedPreferences("workspace_labels", Context.MODE_PRIVATE)
    private val listeners = mutableListOf<() -> Unit>()
    private val prefListener = SharedPreferences.OnSharedPreferenceChangeListener { _, _ ->
        listeners.toList().forEach { it() }
    }

    init {
        prefs.registerOnSharedPreferenceChangeListener(prefListener)
    }

    var isHidden: Boolean
        get() = prefs.getBoolean(KEY_HIDDEN, true)
        set(value) = prefs.edit { putBoolean(KEY_HIDDEN, value) }

    /** Called on the main thread after a change. */
    fun addListener(listener: () -> Unit) {
        listeners += listener
    }

    fun removeListener(listener: () -> Unit) {
        listeners -= listener
    }

    private companion object {
        /** LauncherPrefs.WORKSPACE_ITEMS_LABEL_HIDDEN */
        const val KEY_HIDDEN = "pref_workspace_items_label_hidden"
    }
}
