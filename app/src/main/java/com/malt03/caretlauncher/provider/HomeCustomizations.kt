package com.malt03.caretlauncher.provider

import android.content.Context
import android.widget.Toast
import com.android.launcher3.LauncherModel
import com.android.launcher3.graphics.GridCustomizationsProxy
import com.android.launcher3.preview.LauncherPreviewRenderer
import com.malt03.caretlauncher.R
import com.malt03.caretlauncher.icons.IconSettings
import com.malt03.caretlauncher.ui.home.HomePreviewRenderer
import com.malt03.caretlauncher.ui.home.WorkspaceLabelSetting

/**
 * What GridCustomizationsProxy asks of the app in place of Launcher3's preferences and preview
 * context: the icon settings (ThemeManager's PREF_ICON_SHAPE and ThemePreference's themed icons),
 * the hidden names (LauncherPrefs.WORKSPACE_ITEMS_LABEL_HIDDEN) and the home screen's preview
 * ([HomePreviewRenderer]).
 */
internal class HomeCustomizations(
    private val context: Context,
    private val settings: IconSettings,
    private val labels: WorkspaceLabelSetting,
) : GridCustomizationsProxy.Delegate {
    /** The listeners as the setting has them, so that they can be removed. */
    private val labelListeners = mutableMapOf<Runnable, () -> Unit>()

    override fun getIconShape(): String = settings.shape.key

    override fun setIconShape(key: String) {
        settings.setShape(key)
    }

    override fun isIconThemed(): Boolean = settings.isThemed

    override fun setIconThemed(themed: Boolean) {
        settings.isThemed = themed
    }

    override fun onCustomIconsApplied() {
        Toast.makeText(context, R.string.custom_icons_unsupported, Toast.LENGTH_LONG).show()
    }

    override fun isWorkspaceItemsLabelHidden(): Boolean = labels.isHidden

    override fun setWorkspaceItemsLabelHidden(hidden: Boolean) {
        labels.isHidden = hidden
    }

    override fun addWorkspaceItemsLabelHiddenListener(listener: Runnable) {
        val wrapped = { listener.run() }
        labelListeners[listener] = wrapped
        labels.addListener(wrapped)
    }

    override fun removeWorkspaceItemsLabelHiddenListener(listener: Runnable) {
        labelListeners.remove(listener)?.let(labels::removeListener)
    }

    override fun newPreviewRenderer(
        context: Context,
        workspaceScreenId: Int,
        model: LauncherModel,
        themeRes: Int,
        workspaceItemsLabelHidden: Boolean,
    ): LauncherPreviewRenderer =
        HomePreviewRenderer(context, workspaceScreenId, model, themeRes, workspaceItemsLabelHidden)
}
