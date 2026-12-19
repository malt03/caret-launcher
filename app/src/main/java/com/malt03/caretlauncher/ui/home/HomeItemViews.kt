package com.malt03.caretlauncher.ui.home

import android.annotation.SuppressLint
import android.content.Context
import android.text.TextUtils
import android.util.TypedValue
import android.view.Gravity
import android.view.View
import com.android.launcher3.BubbleTextView
import com.android.launcher3.folder.FolderIcon
import com.android.launcher3.model.data.FolderInfo
import com.android.launcher3.model.data.ItemInfo
import com.android.launcher3.model.data.WorkspaceItemInfo
import com.android.launcher3.util.Themes
import com.android.launcher3.views.ActivityContext

/**
 * Keyboard focus as Launcher3's icons have it (docs/spec.md 2.6): the BaseIconUnBounded style
 * makes them focusable without the default focus highlight, and ItemInflater / FolderPagedView
 * set the container's focus outline as their focus listener.
 */
fun View.setFocusableAsLauncher3Icon(focusListener: View.OnFocusChangeListener) {
    isFocusable = true
    defaultFocusHighlightEnabled = false
    onFocusChangeListener = focusListener
}

/**
 * An app icon on the home screen ([DISPLAY_WORKSPACE]) or in an open folder ([DISPLAY_FOLDER]):
 * Launcher3's BubbleTextView draws the icon, with the app's name below it unless the names are
 * hidden (docs/spec.md 5.1; the device profile's maxIconTextLineCount / maxChildTextLineCount),
 * placed in the cell as Launcher3's (in a folder centered vertically, folder_application.xml; on
 * the home screen by the cell's top padding, ShortcutAndWidgetContainer, or centered vertically
 * where the profile says so, iconCenterVertically), and passes the pressed
 * state to it, so iconloaderlib's FastBitmapDrawable plays Launcher3's click feedback.
 */
@SuppressLint("ViewConstructor")
class AppIconView(context: Context, iconSizePx: Int, display: Int = DISPLAY_WORKSPACE) :
    BubbleTextView(context, iconSizePx, display) {
    private val maxTextLineCount: Int

    init {
        // BubbleTextView's constructor: the text size and the space below the icon of the device
        // profile.
        val deviceProfile = ActivityContext.lookupContext(context).deviceProfile
        if (display == DISPLAY_FOLDER) {
            val folderProfile = deviceProfile.folderProfile
            maxTextLineCount = folderProfile.maxChildTextLineCount
            setCenterVertically(true)
            setTextSize(TypedValue.COMPLEX_UNIT_PX, folderProfile.childTextSizePx.toFloat())
            compoundDrawablePadding = folderProfile.childDrawablePaddingPx
        } else {
            val workspaceProfile = deviceProfile.workspaceProfile
            maxTextLineCount = workspaceProfile.maxIconTextLineCount
            setCenterVertically(workspaceProfile.iconCenterVertically)
            setTextSize(TypedValue.COMPLEX_UNIT_PX, workspaceProfile.iconTextSizePx.toFloat())
            compoundDrawablePadding = workspaceProfile.iconDrawablePaddingPx
        }
        if (maxTextLineCount > 0) {
            // BaseIcon: one line, centered.
            gravity = Gravity.CENTER_HORIZONTAL
            setLines(1)
            ellipsize = TextUtils.TruncateAt.END
            if (display == DISPLAY_FOLDER) {
                // folder_application.xml
                setTextColor(Themes.getAttrColor(context, com.android.launcher3.R.attr.folderTextColor))
                includeFontPadding = false
            } else {
                // BaseIcon.Workspace.Shadows, over the wallpaper as the search results' names
                // (ResultIconView).
                setTextColor(Themes.getAttrColor(context, com.android.launcher3.R.attr.workspaceTextColor))
                setShadowLayer(
                    SHADOW_RADIUS, 0f, 0f,
                    Themes.getAttrColor(context, com.android.launcher3.R.attr.workspaceShadowColor),
                )
            }
        }
    }

    /** No line for a name when the names are hidden, so only the icon is centered. */
    override fun getCellSpecMaxTextLineCount(): Int = maxTextLineCount

    /**
     * BubbleTextView.applyLabel; without the text when the names are hidden: only the description,
     * which says "Disabled" for a disabled item as Launcher3's does.
     */
    override fun applyLabel(info: ItemInfo) {
        if (maxTextLineCount > 0) {
            super.applyLabel(info)
            return
        }
        val description = info.contentDescription ?: info.title ?: return
        contentDescription = if (info.isDisabled) {
            context.getString(com.android.launcher3.R.string.disabled_app_label, description)
        } else {
            description
        }
    }

    /** BubbleTextView.applyLabel for a folder's name (FolderIcon): no text when names are hidden. */
    override fun applyLabel(label: CharSequence?) {
        if (maxTextLineCount > 0) super.applyLabel(label)
    }

    private companion object {
        /** BaseIcon.Workspace.Shadows: android:shadowRadius. */
        const val SHADOW_RADIUS = 2f
    }
}

/**
 * A folder on the home screen. The background, the preview and the drop and create animations
 * come from the FolderIcon stand-in, which runs Launcher3's copied PreviewItemManager. Its name
 * view (folder_icon.xml's folder_icon_name) is a home screen icon's: the name's size and space
 * below the icon, empty while folders have no names (docs/spec.md 5.2).
 */
@SuppressLint("ViewConstructor")
class FolderIconView(
    context: Context,
    activityContext: ActivityContext,
    folderInfo: FolderInfo,
) : FolderIcon(
    context, activityContext, folderInfo,
    AppIconView(context, activityContext.deviceProfile.workspaceProfile.iconSizePx),
) {
    /** The apps and shortcuts in the folder, in order. */
    val contents: List<WorkspaceItemInfo> get() = folderInfo.getAppContents()
}
