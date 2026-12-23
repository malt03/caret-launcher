package com.malt03.caretlauncher.ui.home

import android.app.Activity
import android.appwidget.AppWidgetHost
import android.appwidget.AppWidgetProviderInfo
import android.content.Context
import android.content.ContextWrapper
import android.content.Intent
import android.graphics.Point
import android.graphics.Rect
import android.content.pm.ShortcutInfo
import android.util.TypedValue
import android.view.View
import com.android.launcher3.BubbleTextView
import com.android.launcher3.DeviceProfile
import com.android.launcher3.InvariantDeviceProfile
import com.android.launcher3.Launcher
import com.android.launcher3.LauncherModel
import com.android.launcher3.PendingAddItemInfo
import com.android.launcher3.ShortcutAndWidgetContainer
import com.android.launcher3.Utilities
import com.android.launcher3.dagger.ActivityComponent
import com.android.launcher3.dragndrop.ItemDeleteHandler
import com.android.launcher3.dagger.LauncherComponentProvider
import com.android.launcher3.deviceprofile.DropTargetProfile
import com.android.launcher3.dragndrop.DragController
import com.android.launcher3.model.IModelWriter
import com.android.launcher3.touch.AllAppsSwipeController
import com.android.launcher3.model.data.AppInfo
import com.android.launcher3.model.data.ItemInfo
import com.android.launcher3.model.data.WorkspaceItemInfo
import com.android.launcher3.pm.UserCache
import com.android.launcher3.AbstractFloatingView
import com.android.launcher3.popup.PopupCategory
import com.android.launcher3.popup.PopupData
import com.android.launcher3.popup.PopupDataProvider
import com.malt03.caretlauncher.R
import com.android.launcher3.shortcuts.ShortcutKey
import com.android.launcher3.states.RotationHelper
import com.android.launcher3.touch.ItemClickHandler
import com.android.launcher3.util.LauncherBindableItemsContainer
import com.android.launcher3.util.RunnableList
import com.android.launcher3.util.TouchController
import com.android.launcher3.views.ActivityContext
import com.android.launcher3.widget.LauncherAppWidgetProviderInfo
import com.malt03.caretlauncher.data.isApp
import com.malt03.caretlauncher.data.isAvailable
import com.malt03.caretlauncher.data.isDeepShortcut
import com.android.launcher3.CellLayout
import com.android.launcher3.DropTargetBar
import com.android.launcher3.Workspace
import com.android.launcher3.folder.FolderIcon
import com.android.launcher3.popup.SystemShortcut
import com.android.launcher3.widget.LauncherAppWidgetHostView
import java.util.stream.Stream
import com.malt03.caretlauncher.ui.GridSpec
import com.android.launcher3.LauncherState
import com.android.launcher3.statemanager.StateManager
import com.android.launcher3.statemanager.StateManager.StateHandler
import com.android.launcher3.states.StateAnimationConfig
import kotlin.math.max

/**
 * Launcher of the home screen, which is also the ActivityContext of the copied code as in
 * Launcher3: the device profile, the drag layer and controller, the item click handler, and the
 * model the long-press menu's shortcut rows use.
 */
internal class HomeActivityContext(private val home: HomeController) :
    Launcher(home.root.overlay, home.root.hotseat, home.root.scrim) {
    private val context = home.context
    private val activityComponent = ActivityComponent().apply {
        // PopupDataProvider: the long-press menu's app shortcuts and the notification dots
        // (NotificationRepository, filled by NotificationListener).
        setPopupDataProvider(
            PopupDataProvider(
                context, this@HomeActivityContext,
                LauncherComponentProvider.get(context).notificationRepository, appsStore,
            ),
        )
        // ItemDeleteHandler: removes items from the home screen and the model (drop target, menu).
        setItemDeleteHandler(ItemDeleteHandler(this@HomeActivityContext))
    }

    /** Launcher.getContent (Workspace): the home screen's items, for the notification dots. */
    override fun getContent(): LauncherBindableItemsContainer =
        LauncherBindableItemsContainer { op -> home.mapOverItems(op) }

    /** Launcher.mDeviceProfile: of the app's IDP, which GridSpec inits. */
    override fun getDeviceProfile(): DeviceProfile = home.gridSpec.deviceProfile

    override fun initDeviceProfile(idp: InvariantDeviceProfile): Boolean = home.initDeviceProfile(idp)

    override fun dispatchInsets() = home.root.dispatchInsets()

    override fun createTouchControllers(): Array<TouchController> = home.host.createTouchControllers()

    override fun getActivityComponent(): ActivityComponent = activityComponent

    /** ItemClickHandler, for the items in folders and the long-press menu's app shortcuts. */
    override fun getItemOnClickListener(): View.OnClickListener = ItemClickHandler.INSTANCE

    /**
     * Launcher.startActivitySafely for ItemClickHandler: starts the app, or the app shortcut with
     * LauncherApps.startShortcut (ActivityContext.startShortcutIntentSafely).
     */
    override fun startActivitySafely(v: View, intent: Intent, item: ItemInfo?): RunnableList? {
        when {
            item is WorkspaceItemInfo && item.isApp -> if (item.isAvailable) home.host.launch(item, v)
            item is AppInfo -> home.host.launch(item, v)
            item != null && item.isDeepShortcut -> {
                val key = ShortcutKey.fromItemInfo(item)
                home.host.startShortcut(key.packageName, key.id, v, item.user)
            }
        }
        return null
    }
    override fun asContext() = context

    override fun isStarted(): Boolean = home.isStarted

    override fun isWorkspaceLoading(): Boolean = home.isWorkspaceLoading

    /** Edit mode hides the keyboard once the drag starts (docs/spec.md 5.4), not at the long press. */
    override fun hideKeyboard() = Unit

    override fun getDragController(): DragController = home.dragController

    /**
     * Launcher.getFolderBoundingBox, the page's cells (Workspace.getPageAreaRelativeToDragLayer).
     * The page scrolls and goes on behind the search field and the keyboard, so this is the home
     * screen seen above the search field, inside the page's padding (docs/spec.md 5.2). An open
     * folder that does not fit is scaled down (Folder.centerAboutIcon). It is laid out as in the
     * normal state: the home screen's scale and translation while editing (spring loaded) are left
     * out, as the folder is not placed again during a drag (HomeFolder).
     */
    override fun getFolderBoundingBox(): Rect {
        val scrollView = home.scrollView
        val box = Rect(0, 0, scrollView.width, scrollView.height)
        var view: View = scrollView
        while (view !== home.root) {
            val parent = view.parent as? View ?: break
            box.offset(view.left - parent.scrollX, view.top - parent.scrollY)
            view = parent
        }
        box.offset(-dragLayer.left, -dragLayer.top)
        val page = home.cellLayout
        box.left += page.paddingLeft
        box.top += page.paddingTop
        box.right -= page.paddingRight
        box.bottom -= page.paddingBottom
        return box
    }

    /**
     * Launcher.updateOpenFolderPosition, without the open folder bounds
     * (DeviceProfile.getAbsoluteOpenFolderBounds) the stand-in DeviceProfile does not have: the
     * folder fits in the bounding box.
     */
    override fun updateOpenFolderPosition(inOutPosition: IntArray, bounds: Rect, width: Int, height: Int) {
        var left = inOutPosition[0]
        var top = inOutPosition[1]
        val distFromEdgeOfScreen = deviceProfile.workspaceProfile.workspacePadding.left
        val availableWidth = deviceProfile.deviceProperties.availableWidthPx
        if (deviceProfile.deviceProperties.isPhone && availableWidth - width < 4 * distFromEdgeOfScreen) {
            // Center the folder if it is very close to being centered anyway.
            left = (availableWidth - width) / 2
        } else if (width >= bounds.width()) {
            left = bounds.left + (bounds.width() - width) / 2
        }
        if (height >= bounds.height()) {
            top = bounds.top + (bounds.height() - height) / 2
        }
        inOutPosition[0] = left
        inOutPosition[1] = top
    }

    override fun getWorkspace(): Workspace<*> = home.workspace

    override fun isTouchInProgress(): Boolean = home.root.isTouchInProgress

    override fun addFolder(layout: CellLayout, container: Int, screenId: Int, cellX: Int, cellY: Int): FolderIcon =
        home.addFolder(container, screenId, cellX, cellY)

    override fun getDropTargetBar(): DropTargetBar = home.dropTargetBar

    override fun inflateItem(info: ItemInfo, parent: CellLayout, container: Int): View =
        home.itemInflater.inflateItem(info)!!

    /** Launcher.getSupportedShortcuts: the long-press menu's options (docs/spec.md 5.3). */
    override fun getSupportedShortcuts(itemInfo: ItemInfo): Stream<SystemShortcut.Factory<*>> =
        home.systemShortcuts.getSupportedShortcuts()

    /** The widget's spans on the home grid, for the resize frame (LauncherAppWidgetProviderInfo). */
    override fun getLauncherAppWidgetInfo(info: AppWidgetProviderInfo?): LauncherAppWidgetProviderInfo? =
        info?.let { LauncherAppWidgetProviderInfo.fromProviderInfo(context, it) }

    /** Launcher.getModelWriter: the home screen's writer (LauncherModel.getWriter). */
    override fun getModelWriter(): IModelWriter = home.modelWriter

    override fun getAppWidgetHolder(): AppWidgetHost = home.widgetHost

    override fun onWidgetResizeFrameOpenChanged(open: Boolean) = home.onWidgetResizeFrameOpenChanged(open)

    override fun getRotationHelper(): RotationHelper = home.host.rotationHelper

    override fun getIntent(): Intent = (context as Activity).intent

    override fun setIntent(intent: Intent) {
        (context as Activity).intent = intent
    }

    override fun collectStateHandlers(out: MutableList<StateHandler<LauncherState>>) = home.host.collectStateHandlers(out)

    /**
     * CaretLauncher: the state the last transition went to, which the next one comes from (the
     * state manager's state before it changes), and the stable state the last one ended in.
     */
    private var transitionState: LauncherState = LauncherState.NORMAL
    private var stableState: LauncherState = LauncherState.NORMAL

    override fun onStateSetStart(state: LauncherState) {
        super.onStateSetStart(state)
        val fromState = transitionState
        transitionState = state
        // Animated unless the handlers are set to the state at once (StateManager.goToState).
        val animated = stateManager.isInTransition
        home.onStateSetStart(state)
        home.host.onStateSetStart(fromState, state, animated)
    }

    override fun onStateSetEnd(state: LauncherState) {
        val lastStableState = stableState
        stableState = state
        home.onStateSetEnd(state)
        home.host.onStateSetEnd(state, lastStableState)
    }

    /**
     * QuickstepAtomicAnimationFactory.prepareForAtomicAnimation: the interpolators of the all apps
     * transitions.
     */
    override fun createAtomicAnimationFactory() = object : StateManager.AtomicAnimationFactory<LauncherState>(0) {
        override fun prepareForAtomicAnimation(fromState: LauncherState, toState: LauncherState, config: StateAnimationConfig) {
            // RecentsAtomicAnimationFactory passes isDesktop; CaretLauncher has no desktop mode.
            if (fromState == LauncherState.ALL_APPS && toState == LauncherState.NORMAL) {
                AllAppsSwipeController.applyAllAppsToNormalConfig(config, false)
            } else if (fromState == LauncherState.NORMAL && toState == LauncherState.ALL_APPS) {
                AllAppsSwipeController.applyNormalToAllAppsAnimConfig(config, false)
            }
        }
    }

    /** StateManager.goToState(NORMAL): the home screen, without the search results or all apps. */
    override fun goToNormalState(animated: Boolean, onDone: Runnable?) =
        home.host.showHome { onDone?.run() }

    /** The root view, which holds the empty space's menu (Launcher.showDefaultOptions). */
    override fun getRootView(): View = home.root

    /** The NORMAL state, with no drag (WorkspaceTouchListener.canHandleLongPress). */
    override fun isInNormalState(): Boolean = home.host.canShowOptions() && !home.isDragging

    override fun canOpenAllApps(): Boolean = home.host.openAllApps != null

    override fun openAllApps() {
        home.host.openAllApps?.invoke()
    }

    override fun showNotificationAccessConfirmation() = NotificationAccessConfirmation.show(context)

    /** docs/spec.md 2.7: the empty space's menu's "Share text", in place of "Home settings". */
    override fun getShareTextOption(): PopupData =
        PopupData(R.drawable.ic_share_text, R.string.share_text_title, PopupCategory.SYSTEM_SHORTCUT) { ac, _, _ ->
            // Shown over the home screen, like "Notification dots"' dialog.
            AbstractFloatingView.closeAllOpenViews(ac)
            home.host.editShareTargets()
        }

    /** Launcher.runWhenResumed: the widget picker's add waits for the home screen to be resumed. */
    override fun runWhenResumed(runnable: Runnable) = home.runWhenResumed(runnable)
}

/**
 * InvariantDeviceProfile's grid before the home screen inits it, e.g. for a widget picker made
 * again before the home screen after the process ended: the grid and the profiles of the device's
 * displays (GridSpec). InvariantDeviceProfile.onConfigChanged inits it again with it.
 */
internal object HomeGridInitializer : InvariantDeviceProfile.GridInitializer {
    override fun initGrid(context: Context, idp: InvariantDeviceProfile) {
        GridSpec.initGrid(context, idp)
    }
}

/**
 * A context that gives [launcher] to ActivityContext.lookupContext (Launcher.getLauncher), for the
 * Launcher3 views the home screen makes before the activity holds it (the drop target bar, which
 * Launcher3 inflates in the launcher's own context).
 */
internal class LauncherContextWrapper(base: Context, private val launcher: Launcher) :
    ContextWrapper(base), ActivityContext.Provider {
    override fun getActivityContext(): ActivityContext = launcher
}
