package com.malt03.caretlauncher.ui.home

import android.appwidget.AppWidgetHostView
import android.appwidget.AppWidgetManager
import android.view.LayoutInflater
import android.view.View
import com.android.launcher3.BubbleTextView
import com.android.launcher3.LauncherSettings.Favorites.DESKTOP_ICON_FLAG
import com.android.launcher3.folder.FolderIcon
import com.android.launcher3.model.data.FolderInfo
import com.android.launcher3.model.data.ItemInfo
import com.android.launcher3.model.data.WorkspaceItemInfo
import com.android.launcher3.touch.ItemClickHandler
import com.android.launcher3.widget.LauncherAppWidgetProviderInfo
import com.android.launcher3.model.data.LauncherAppWidgetInfo
import com.malt03.caretlauncher.data.isApp
import com.malt03.caretlauncher.data.isAvailable
import com.malt03.caretlauncher.data.isDeepShortcut

/**
 * ItemInflater of the home screen: makes the views of the home model's items, with their icons
 * (loaded as Launcher3's IconCache does for LoaderTask). Clicks go to Launcher3's ItemClickHandler.
 */
internal class HomeItemInflater(private val home: HomeController) {
    private val context = home.context
    private val app = home.app
    private val scrollView = home.scrollView

    /**
     * BubbleTextView.verifyHighRes: an available app whose item has a lesser icon than the home
     * screen's (DESKTOP_ICON_FLAG) gets it looked up (IconCache.getTitleAndIcon), then [onLoaded]
     * is called. LoaderTask binds the items with their icons, and an app shortcut's icon is loaded
     * with the shortcut (WorkspaceItemProcessor), so its item already has it.
     */
    private fun loadIcon(info: WorkspaceItemInfo, onLoaded: () -> Unit) {
        if (!info.isApp || !info.isAvailable) return
        if (!info.bitmap.matchingLookupFlag.isVisuallyLessThan(DESKTOP_ICON_FLAG)) return
        app.iconLoader.getTitleAndIcon(info, DESKTOP_ICON_FLAG, onLoaded)
    }

    /**
     * BubbleTextView.applyFromWorkspaceItem: the icon, now or once it is loaded, drawn disabled
     * when the item is.
     */
    fun bindIcon(info: WorkspaceItemInfo, view: BubbleTextView) {
        view.applyFromWorkspaceItem(info)
        loadIcon(info) { view.applyFromWorkspaceItem(info) }
    }

    /** ItemInflater.inflateItem: the item's view, or null for an item that cannot be shown. */
    fun inflateItem(item: ItemInfo): View? = when {
        item is WorkspaceItemInfo && item.isApp -> createItemView(item)
        item is WorkspaceItemInfo && item.isDeepShortcut -> createItemView(item)
        item is FolderInfo -> createFolderView(item)
        item is LauncherAppWidgetInfo -> createWidgetView(item)
        else -> null
    }

    /**
     * WidgetInflater.inflateAppWidget and ItemInflater.prepareAppWidget: the widget's view from
     * the host. A widget whose provider is gone has no view (LoaderTask deletes it). As in
     * Launcher3, Workspace.addInScreen sets the long-click listener of the page's items.
     */
    private fun createWidgetView(info: LauncherAppWidgetInfo): View? {
        val providerInfo = AppWidgetManager.getInstance(context).getAppWidgetInfo(info.appWidgetId) ?: return null
        // WorkspaceItemProcessor: the widget's features (LauncherAppWidgetInfo.isReconfigurable).
        info.updateWidgetFeatures(LauncherAppWidgetProviderInfo.fromProviderInfo(context, providerInfo))
        val view = home.widgetHost.createView(context, info.appWidgetId, providerInfo)
        prepareAppWidget(view, info)
        return view
    }

    /** ItemInflater.prepareAppWidget: Workspace.addInScreen reads the item from the view's tag. */
    private fun prepareAppWidget(hostView: AppWidgetHostView, item: LauncherAppWidgetInfo) {
        hostView.tag = item
        hostView.isFocusable = true
        hostView.onFocusChangeListener = scrollView.focusIndicatorHelper
    }

    /** ItemInflater.createShortcut */
    private fun createItemView(info: WorkspaceItemInfo): BubbleTextView {
        val parent = home.cellLayout
        val favorite = LayoutInflater.from(parent.context)
            .inflate(com.android.launcher3.R.layout.app_icon, parent, false) as BubbleTextView
        bindIcon(info, favorite)
        favorite.setOnClickListener(ItemClickHandler.INSTANCE)
        // ItemInflater: the item's focus listener is Launcher.getFocusHandler.
        favorite.onFocusChangeListener = scrollView.focusIndicatorHelper
        return favorite
    }

    /** FolderIcon.inflateFolderAndIcon */
    private fun createFolderView(folderInfo: FolderInfo): FolderIcon =
        FolderIcon.inflateIcon(
            com.android.launcher3.R.layout.folder_icon, home.activityContext, home.cellLayout, folderInfo,
        ).apply {
            HomeFolder(context, home.activityContext, home.launcherDelegate, home.host::onFolderNameEditingEnded)
                .bindToIcon(this)
            onFocusChangeListener = scrollView.focusIndicatorHelper
            for (item in folderInfo.getAppContents()) {
                loadIcon(item) { updatePreviewItems { it === item } }
            }
        }
}
