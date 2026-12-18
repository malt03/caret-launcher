/*
 * Copyright (C) 2008 The Android Open Source Project
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *      http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
/*
 * Modified for CaretLauncher: a stand-in that keeps only what CaretLauncher uses.
 * See docs/launcher3-porting.md and third_party/launcher3/UPSTREAM.md.
 */
package com.android.launcher3

import android.annotation.SuppressLint
import android.content.Context
import android.graphics.PointF
import android.graphics.Rect
import com.android.launcher3.CellLayout.ContainerType
import com.android.launcher3.deviceprofile.AllAppsProfile
import com.android.launcher3.deviceprofile.BottomSheetProfile
import com.android.launcher3.deviceprofile.DeviceProperties
import com.android.launcher3.deviceprofile.DropTargetProfile
import com.android.launcher3.deviceprofile.FolderProfile
import com.android.launcher3.deviceprofile.WorkspaceProfile
import com.android.launcher3.deviceprofile.parser.DisplayOptionSpec
import com.android.launcher3.display.LauncherDisplayInfo
import com.android.launcher3.model.data.ItemInfo
import java.util.function.Supplier
import kotlin.math.ceil

/**
 * Stand-in for Launcher3's DeviceProfile (android-17.0.0_r2), made from DeviceProfile.kt by
 * deleting what CaretLauncher does not use (the hotseat, taskbar, overview, system UI and bubble
 * bar profiles and what is worked out from them, the builder round trip, dumps); changes are marked
 * with "CaretLauncher:". DeviceProfileBuilder makes it, with the search field as the hotseat's bar.
 */
@SuppressLint("NewApi")
data class DeviceProfile(
    @JvmField val inv: InvariantDeviceProfile,
    val displayInfo: LauncherDisplayInfo,
    val deviceProperties: DeviceProperties,
    val viewScaleProvider: ViewScaleProvider,
    val displayOptionSpec: DisplayOptionSpec,

    // Variables used only when creating the DeviceProfile.
    val isScalableGrid: Boolean,
    var workspaceProfile: WorkspaceProfile,
    val bottomSheetProfile: BottomSheetProfile,
    val folderProfile: FolderProfile,
    val allAppsProfile: AllAppsProfile,
    // CaretLauncher: no overview, hotseat, system UI or taskbar profiles.
    val dropTargetProfile: DropTargetProfile,
) {

    val maxAllAppsRowCount: Int
        /**
         * Return maximum of all apps row count displayed on screen. Note that 1) Partially
         * displayed row is counted as 1 row, and 2) we don't exclude the space of floating search
         * bar. This method is used for calculating number of [BubbleTextView] we need to
         * pre-inflate. Thus reasonable over estimation is fine.
         */
        get() =
            (ceil(
                    ((deviceProperties.availableHeightPx - allAppsProfile.padding.top) /
                        allAppsProfile.cellHeightPx.toFloat())
                ))
                .toInt()

    // CaretLauncher: no builder round trip (toBuilder, deepCopy).

    /** TODO: Make it immutable */
    fun updateInsets(insets: Rect) = deviceProperties.insets.set(insets)

    /**
     * The current device insets. This is generally same as the insets being dispatched to
     * [Insettable] elements, but can differ if the element is using a different profile.
     */
    val insets: Rect
        get() = deviceProperties.insets

    /** Gets the number of panels within the workspace. */
    val panelCount: Int
        get() = deviceProperties.panelCount

    /**
     * Gets the scaled top of the workspace in px for the spring-loaded edit state.
     *
     * CaretLauncher: the home screen works it out from its own layout (below the drop target bar,
     * in the coordinates of the workspace's parent) and sets it with
     * [setCellLayoutSpringLoadShrunkTop].
     */
    val cellLayoutSpringLoadShrunkTop: Float
        get() = cellLayoutSpringLoadShrunkTopSupplier.get()

    /**
     * Returns the total height of the drop target bar, including its top and bottom margins and the
     * padding below it.
     */
    val dropTargetBarHeight: Float
        get() =
            (dropTargetProfile.barSizePx +
                    dropTargetProfile.barTopMarginPx +
                    dropTargetProfile.barBottomMarginPx +
                    dropTargetProfile.buttonWorkspaceEdgeGapPx)
                .toFloat()

    /**
     * Gets the scale of the workspace for the spring-loaded edit state.
     *
     * CaretLauncher: the home screen works it out from its own layout (the drop target bar, the
     * search field with the keyboard down) and sets it with [setWorkspaceSpringLoadScale].
     */
    fun getWorkspaceSpringLoadScale(context: Context): Float = workspaceSpringLoadScale.get()

    /**
     * Gets the width of a single Cell Layout, aka a single panel within a Workspace.
     *
     * This is the width of a Workspace, less its horizontal padding. Note that two-panel layouts
     * have two Cell Layouts per workspace.
     */
    val cellLayoutWidth: Int
        get() =
            (deviceProperties.availableWidthPx - workspaceProfile.getTotalWorkspacePadding().x) /
                panelCount

    /**
     * Gets the height of a single Cell Layout, aka a single panel within a Workspace.
     *
     * CaretLauncher: the home screen's page with the keyboard down, which it has while editing
     * (docs/spec.md 5.4), set with [setCellLayoutHeight].
     */
    val cellLayoutHeight: Int
        get() = cellLayoutHeightSupplier.get()

    /**
     * Gets the scale for the widget based on the [ItemInfo] passed in
     *
     * @param itemInfo The tag of the widget view
     * @return A PointF instance with the x set to be the scale of width, and y being the scale of
     *   height
     */
    fun getAppWidgetScale(itemInfo: ItemInfo?): PointF =
        viewScaleProvider.getScaleFromItemInfo(itemInfo)

    /**
     * When `true`, the device is in landscape mode and the hotseat is on the right column. When
     * `false`, either device is in portrait mode or the device is in landscape mode and the hotseat
     * is on the bottom row.
     */
    val isVerticalBarLayout: Boolean
        get() = deviceProperties.isVerticalBarLayout

    val isSeascape: Boolean
        get() = deviceProperties.isSeascape(inv)

    fun shouldFadeAdjacentWorkspaceScreens(): Boolean = isVerticalBarLayout

    fun getCellContentHeight(@ContainerType containerType: Int): Int {
        return when (containerType) {
            CellLayout.WORKSPACE -> workspaceProfile.cellHeightPx
            CellLayout.FOLDER -> folderProfile.cellHeightPx
            // CaretLauncher: no hotseat.
            else -> // ??
            0
        }
    }

    /**
     * Callback when a component changes the DeviceProfile associated with it, as a result of
     * configuration change
     */
    fun interface OnDeviceProfileChangeListener {
        /**
         * Called when the device profile is reassigned. Note that for layout and measurements, it
         * is sufficient to listen for inset changes. Use this callback when you need to perform a
         * one time operation.
         */
        fun onDeviceProfileChanged(dp: DeviceProfile)
    }

    /** Handler that deals with ItemInfo of the views for the DeviceProfile */
    fun interface ViewScaleProvider {
        /**
         * Get the scales from the view
         *
         * @param itemInfo The tag of the widget view
         * @return PointF instance containing the scale information, or null if using the default
         *   app widget scale of this device profile.
         */
        fun getScaleFromItemInfo(itemInfo: ItemInfo?): PointF
    }

    // CaretLauncher: members CaretLauncher adds.

    private var workspaceSpringLoadScale = Supplier { 1f }
    private var cellLayoutHeightSupplier = Supplier { 0 }
    private var cellLayoutSpringLoadShrunkTopSupplier = Supplier { 0f }

    /** Set by the home screen; see [getWorkspaceSpringLoadScale]. */
    fun setWorkspaceSpringLoadScale(scale: Supplier<Float>) {
        workspaceSpringLoadScale = scale
    }

    /** Set by the home screen; see [cellLayoutHeight]. */
    fun setCellLayoutHeight(height: Supplier<Int>) {
        cellLayoutHeightSupplier = height
    }

    /** Set by the home screen; see [cellLayoutSpringLoadShrunkTop]. */
    fun setCellLayoutSpringLoadShrunkTop(top: Supplier<Float>) {
        cellLayoutSpringLoadShrunkTopSupplier = top
    }

    companion object {

        val DEFAULT_SCALE: PointF = PointF(1.0f, 1.0f)

        @JvmStatic
        fun calculateCellWidth(width: Int, borderSpacing: Int, countX: Int): Int =
            (width - ((countX - 1) * borderSpacing)) / countX

        @JvmStatic
        fun calculateCellHeight(height: Int, borderSpacing: Int, countY: Int): Int =
            (height - ((countY - 1) * borderSpacing)) / countY

        // CaretLauncher: no hotseat (shouldAdjustHotseatOnNavBarLocationUpdate).
    }
}
