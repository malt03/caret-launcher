package com.malt03.caretlauncher.ui

import android.content.Context
import android.graphics.Rect
import android.hardware.display.DisplayManager
import android.view.Display
import android.view.Surface
import android.view.WindowManager
import com.android.launcher3.DeviceProfile
import com.android.launcher3.InvariantDeviceProfile
import com.android.launcher3.deviceprofile.AllAppsProfile
import com.android.launcher3.deviceprofile.DeviceProfileBuilder
import com.android.launcher3.deviceprofile.FolderProfile
import com.android.launcher3.deviceprofile.WorkspaceProfile
import com.android.launcher3.display.LauncherDisplayInfo
import com.android.launcher3.responsive.ResponsiveCellSpecsProvider
import com.android.launcher3.responsive.ResponsiveSpec.Companion.ResponsiveSpecType
import com.android.launcher3.responsive.ResponsiveSpec.DimensionType
import com.android.launcher3.responsive.ResponsiveSpecsProvider
import com.android.launcher3.testing.shared.ResourceUtils
import com.android.launcher3.util.ResourceHelper
import com.android.launcher3.util.WindowBounds
import com.android.launcher3.util.window.WindowManagerProxy
import com.malt03.caretlauncher.CaretLauncherApplication
import com.malt03.caretlauncher.R
import com.malt03.caretlauncher.ui.home.GridSizeMigration
import kotlin.math.min

/**
 * The home screen's grid and its dimensions (docs/spec.md 5.1): Launcher3's InvariantDeviceProfile
 * (the derived copy in compat) chooses the grid from res/xml/device_profiles.xml for the device's
 * displays (LauncherDisplayInfo), with the columns of the grid the items were placed in
 * (DeviceGridState), and Launcher3's DeviceProfileBuilder (derived) works out the window's
 * dimensions from the responsive grid's specs (spec_fallback_*.xml), as in Launcher3, with the
 * search field as the hotseat's bar.
 *
 * CaretLauncher: the rows are counted here ([countRows]) instead of taken from the display option,
 * and the window's height is the display's without the split screen (see [from]). No grid is
 * remembered (Launcher3's GRID_NAME preference and the grid picker); it is worked out again each
 * time from the displays.
 *
 * Two specs are equal when the home screen would look the same; [deviceProfile] is not compared.
 */
data class GridSpec(
    val columns: Int,
    /** The home page's rows (InvariantDeviceProfile.numRows), counted by [countRows]. */
    val rows: Int,
    val workspace: WorkspaceProfile,
    val folder: FolderProfile,
    val allApps: AllAppsProfile,
    /**
     * The page's padding around its cells, in the page from below the status bar to above the
     * search field: Launcher3's workspace padding and the CellLayout's padding, less the hotseat.
     */
    val pagePadding: Rect,
    /**
     * DeviceProperties.isTwoPanels: the window is a large screen on a device that also has a phone
     * sized display (a foldable's inner screen). Launcher3 shows two pages side by side;
     * CaretLauncher shows the all apps list on the left and the home page on the right
     * (docs/spec.md 5.5).
     */
    val isTwoPanels: Boolean,
    /** DeviceProperties.isLargeScreen. */
    val isLargeScreen: Boolean,
) {
    /** The profile the dimensions are from (Launcher.getDeviceProfile). */
    lateinit var deviceProfile: DeviceProfile
        private set

    /** WorkspaceProfile.iconSizePx: the home items' icons. */
    val iconSizePx: Int get() = workspace.iconSizePx

    /** WorkspaceProfile.isItemsLabelHidden. */
    val isItemsLabelHidden: Boolean get() = workspace.isItemsLabelHidden

    companion object {
        /**
         * [itemsLabelHidden] is the preview's (the "Wallpaper & style" app's request); otherwise
         * the setting is read. The grid is set up on [idp]: the home screen passes the app's
         * (LauncherAppState.getIDP), so that, as in Launcher3, the profile's IDP is the one the
         * copied code reads (the widget sizes, WidgetSizeHandler); the preview and the checks for
         * a changed grid use one of their own, which leaves the app's as it is.
         */
        fun from(
            context: Context,
            itemsLabelHidden: Boolean? = null,
            idp: InvariantDeviceProfile = InvariantDeviceProfile(),
        ): GridSpec {
            // DisplayInfoContainer.getNewInfo: the display info of a window context, with the
            // estimated bounds of the internal displays.
            val windowContext = windowContext(context)
            val wmProxy = WindowManagerProxy.INSTANCE
            val displayInfo = LauncherDisplayInfo(
                windowContext,
                wmProxy,
                perDisplayBoundsCache = wmProxy.estimateInternalDisplayBounds(windowContext),
            )
            idp.initGrid(displayInfo, GridSizeMigration.getColumns(context), ::countRows)

            // CaretLauncher: the window's width, and the height of the window it has without the
            // split screen on this display in this orientation (realBounds, the maximum window), so
            // that in the split screen the cells keep their full screen height and the page
            // scrolls, as under the keyboard; Launcher3 fits the rows in the window. In full screen
            // the two are the same.
            val real = displayInfo.realBounds
            val currentWidth = windowContext.getSystemService(WindowManager::class.java)
                .currentWindowMetrics.bounds.width()
            val windowBounds = WindowBounds(
                Rect(0, 0, currentWidth, real.bounds.height()), Rect(real.insets), real.rotationHint,
            )
            val labelsHidden = itemsLabelHidden
                ?: (context.applicationContext as CaretLauncherApplication).workspaceLabels.isHidden
            val searchBarHeight = searchBarHeight(windowContext)
            val deviceProfile = DeviceProfileBuilder(idp, displayInfo, wmProxy)
                .setWindowBounds(windowBounds)
                .setIsMultiDisplay(idp.deviceType == InvariantDeviceProfile.TYPE_MULTI_DISPLAY)
                .setIsWorkspaceItemsLabelHidden(labelsHidden)
                .setHotseatBarSize(searchBarHeight + windowBounds.insets.bottom)
                .build()
            val workspace = deviceProfile.workspaceProfile
            val properties = deviceProfile.deviceProperties
            // The page is below the status bar and above the search field; the workspace's
            // padding is from the window's top inset and includes the hotseat's bar.
            val padding = Rect(
                workspace.workspacePadding.left + workspace.cellLayoutPaddingPx.left,
                workspace.workspacePadding.top + workspace.cellLayoutPaddingPx.top,
                workspace.workspacePadding.right + workspace.cellLayoutPaddingPx.right,
                workspace.workspacePadding.bottom + workspace.cellLayoutPaddingPx.bottom - searchBarHeight,
            )
            if (properties.isTwoPanels) {
                // The home page is the right panel: on its left, the space between two panels.
                padding.left = workspace.cellLayoutPaddingPx.left
            }
            return GridSpec(
                columns = idp.numColumns,
                rows = idp.numRows,
                workspace = workspace,
                folder = deviceProfile.folderProfile,
                allApps = deviceProfile.allAppsProfile,
                pagePadding = padding,
                isTwoPanels = properties.isTwoPanels,
                isLargeScreen = properties.isLargeScreen,
            ).also { it.deviceProfile = deviceProfile }
        }

        /** The search field's container: the hotseat's bar above the navigation bar. */
        private fun searchBarHeight(context: Context): Int {
            val res = context.resources
            return res.getDimensionPixelSize(R.dimen.search_bar_height) +
                res.getDimensionPixelSize(R.dimen.search_bar_margin_vertical) * 2
        }

        /**
         * CaretLauncher: the home grid's rows, in place of the display option's numRows
         * (docs/spec.md 5.1). As many as Launcher3's responsive grid lays out with a row pitch (the
         * cell height and the space between the rows) of at least the cell spec's icon and 12dp
         * above and below it, in the smallest window of the displays (keyboard down) above the
         * search field. Launcher3 takes the rows from the display option, which leaves a phone 5
         * rows.
         */
        private fun countRows(displayInfo: LauncherDisplayInfo, idp: InvariantDeviceProfile): Int {
            val context = displayInfo.context
            val isMultiDisplay = idp.deviceType == InvariantDeviceProfile.TYPE_MULTI_DISPLAY
            val (minWidthPx, minHeightPx) = minAvailableSize(displayInfo, isMultiDisplay)
            // DeviceProfileBuilder: availableResponsiveHeight, the height less the top inset and
            // the hotseat (here, the search field above the bottom inset).
            val availableHeightPx = minHeightPx - searchBarHeight(context)
            val aspectRatio = minWidthPx.toFloat() / minHeightPx
            val spec = idp.displayOptionSpec
            val workspaceSpecs = ResponsiveSpecsProvider.create(
                ResourceHelper(context, spec.workspaceSpecsId), ResponsiveSpecType.Workspace,
            )
            val cellSpec = ResponsiveCellSpecsProvider.create(ResourceHelper(context, spec.workspaceCellSpecsId))
                .getCalculatedSpec(aspectRatio, availableHeightPx)
            val minPitchPx = cellSpec.iconSize +
                ResourceUtils.pxFromDp(ROW_ICON_MARGIN_DP, context.resources.displayMetrics) * 2
            var rows = 1
            while (true) {
                val height = workspaceSpecs.getCalculatedSpec(
                    aspectRatio, DimensionType.HEIGHT, rows + 1, availableHeightPx,
                )
                if (height.cellSizePx + height.gutterPx < minPitchPx) return rows
                rows++
            }
        }

        /** The space above and below an icon in a row (docs/spec.md 5.1). */
        private const val ROW_ICON_MARGIN_DP = 12f

        /**
         * DisplayControllerImpl: a window context of the context's display, as the app's context
         * (the widget picker's repositories ask with it) has no display.
         */
        private fun windowContext(context: Context): Context {
            if (context.isUiContext) return context
            val display = context.getSystemService(DisplayManager::class.java).getDisplay(Display.DEFAULT_DISPLAY)
            return context.createWindowContext(display, WindowManager.LayoutParams.TYPE_APPLICATION, null)
        }

        /**
         * The smallest available width and height over the windows the home screen is shown in
         * (docs/spec.md 5.1): a large screen in each rotation, as
         * InvariantDeviceProfile.invDistWeightedInterpolate (a device with several displays shows
         * two panels there, so a panel has half its width); a phone only upright, as RotationHelper
         * keeps the home there (SCREEN_ORIENTATION_NOSENSOR). Upside down, a phone's cutout is at
         * the bottom and its window is smaller (817dp, not 845dp, on a Pixel 10), which would cost
         * it a row it never shows.
         */
        private fun minAvailableSize(displayInfo: LauncherDisplayInfo, isMultiDisplay: Boolean): Pair<Int, Int> {
            var minWidthPx = Int.MAX_VALUE
            var minHeightPx = Int.MAX_VALUE
            for (bounds in displayInfo.supportedBounds) {
                val isLargeScreen = displayInfo.isLargeScreen(bounds)
                if (isLargeScreen && isMultiDisplay) {
                    // For split displays, take half width per page
                    minWidthPx = min(minWidthPx, bounds.availableSize.x / 2)
                    minHeightPx = min(minHeightPx, bounds.availableSize.y)
                } else if (!isLargeScreen && bounds.rotationHint != Surface.ROTATION_0) {
                    continue
                } else {
                    minWidthPx = min(minWidthPx, bounds.availableSize.x)
                    minHeightPx = min(minHeightPx, bounds.availableSize.y)
                }
            }
            return minWidthPx to minHeightPx
        }
    }
}
