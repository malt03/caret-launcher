/*
 * Copyright (C) 2026 The Android Open Source Project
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

package com.android.launcher3.deviceprofile

import android.content.res.Configuration
import android.content.res.Resources
import com.android.launcher3.DeviceProfile
import com.android.launcher3.DeviceProfile.Companion.DEFAULT_SCALE
import com.android.launcher3.DeviceProfile.ViewScaleProvider
import com.android.launcher3.InvariantDeviceProfile
import com.android.launcher3.Utilities
import com.android.launcher3.deviceprofile.AllAppsProfile.Factory.createAllAppsWithResponsive
import com.android.launcher3.deviceprofile.BottomSheetProfile.Factory.createBottomSheetProfile
import com.android.launcher3.deviceprofile.DropTargetProfile.Factory.createDropTargetProfile
import com.android.launcher3.deviceprofile.FolderProfile.Factory.createFolderProfile
import com.android.launcher3.deviceprofile.WorkspaceProfile.Factory.createWorkspaceProfile
import com.android.launcher3.deviceprofile.parser.DisplayOptionSpec
import com.android.launcher3.display.LauncherDisplayInfo
import com.android.launcher3.model.data.ItemInfo
import com.android.launcher3.responsive.CalculatedCellSpec
import com.android.launcher3.responsive.CalculatedResponsiveSpec
import com.android.launcher3.responsive.ResponsiveCellSpecsProvider
import com.android.launcher3.responsive.ResponsiveSpec.Companion.ResponsiveSpecType.AllApps
import com.android.launcher3.responsive.ResponsiveSpec.Companion.ResponsiveSpecType.Folder
import com.android.launcher3.responsive.ResponsiveSpec.Companion.ResponsiveSpecType.Workspace
import com.android.launcher3.responsive.ResponsiveSpec.DimensionType.HEIGHT
import com.android.launcher3.responsive.ResponsiveSpec.DimensionType.WIDTH
import com.android.launcher3.responsive.ResponsiveSpecsProvider.Companion.create
import com.android.launcher3.util.IconSizeSteps
import com.android.launcher3.util.ResourceHelper
import com.android.launcher3.util.WindowBounds
import com.android.launcher3.util.window.WindowManagerProxy

class DeviceProfileBuilder(
    private val inv: InvariantDeviceProfile,
    private val info: LauncherDisplayInfo,
    private val wmProxy: WindowManagerProxy,
) {
    private var windowBounds: WindowBounds? = null
    private var isMultiDisplay = false
    private var isExternalDisplay = false
    private var transposeLayoutWithOrientation: Boolean? = null
    private var isGestureMode: Boolean? = null
    private var isWorkspaceItemsLabelHidden = false
    private var viewScaleProvider: ViewScaleProvider? = null
    private var displayOptionSpec: DisplayOptionSpec? = null

    // Values cached for folder profile creation
    private var typeIndex = -1
    private lateinit var responsiveFolderWidthSpec: CalculatedResponsiveSpec
    private lateinit var responsiveFolderHeightSpec: CalculatedResponsiveSpec
    private lateinit var responsiveWorkspaceCellSpec: CalculatedCellSpec
    private lateinit var iconSizeSteps: IconSizeSteps

    // CaretLauncher: no hotseat (showQsbInHotseat); its bar is the search field.
    private var hotseatBarSizePx = 0

    /**
     * CaretLauncher: the height of the search field's bar at the bottom of the window, including
     * the bottom inset, in place of the hotseat's (HotseatProfileInitialValues.barSizePx).
     */
    fun setHotseatBarSize(hotseatBarSizePx: Int) = apply { this.hotseatBarSizePx = hotseatBarSizePx }

    fun setExternalDisplay(isExternalDisplay: Boolean) = apply {
        this.isExternalDisplay = isExternalDisplay
    }

    fun setIsMultiDisplay(isMultiDisplay: Boolean) = apply { this.isMultiDisplay = isMultiDisplay }

    fun setWindowBounds(bounds: WindowBounds?) = apply { windowBounds = bounds }

    fun setTransposeLayoutWithOrientation(transposeLayoutWithOrientation: Boolean) = apply {
        this.transposeLayoutWithOrientation = transposeLayoutWithOrientation
    }

    /** Sets whether the DeviceProfile hides workspace app icon labels. */
    fun setIsWorkspaceItemsLabelHidden(isWorkspaceItemsLabelHidden: Boolean) = apply {
        this.isWorkspaceItemsLabelHidden = isWorkspaceItemsLabelHidden
    }

    fun setGestureMode(isGestureMode: Boolean) = apply { this.isGestureMode = isGestureMode }

    /** Set the [ViewScaleProvider] for the builder */
    fun setViewScaleProvider(viewScaleProvider: ViewScaleProvider?) = apply {
        this.viewScaleProvider = viewScaleProvider
    }

    /** Sets the [DisplayOptionSpec] for the builder */
    fun setDisplayOptionSpec(displayOptionSpec: DisplayOptionSpec?) = apply {
        this.displayOptionSpec = displayOptionSpec
    }

    fun build(): DeviceProfile {
        val bounds = requireNotNull(windowBounds) { "Window bounds not set" }
        val displaySpec =
            displayOptionSpec
                ?: let {
                    val isTwoPanels = info.isLargeScreen(bounds) && isMultiDisplay
                    (if (isTwoPanels) inv.twoPanelDisplayOptionSpec else inv.displayOptionSpec)
                        .mapTypeIndex(bounds.isLandscape, isTwoPanels)
                }

        return createDeviceProfile(
            inv,
            info,
            DeviceProperties.createDeviceProperties(
                info,
                bounds,
                DeviceConfiguration(
                    isExternalDisplay,
                    transposeLayoutWithOrientation
                        ?: (!(info.isLargeScreen(bounds) || inv.isFixedLandscape)),
                    isMultiDisplay,
                    isGestureMode ?: info.navigationMode.hasGestures,
                    isWorkspaceItemsLabelHidden,
                ),
                wmProxy.isTaskbarDrawnInProcess,
            ),
            viewScaleProvider ?: DefaultScaleProvider,
            displaySpec.ensureValid(),
        )
    }

    /** Recreates the FolderProfile using current calculations */
    fun createFolderProfile(res: Resources, workspaceProfile: WorkspaceProfile): FolderProfile {
        return createFolderProfile(
            res.displayMetrics,
            inv,
            typeIndex,
            res,
            responsiveFolderHeightSpec,
            responsiveWorkspaceCellSpec,
            responsiveFolderWidthSpec,
            iconSizeSteps,
            workspaceProfile,
        )
    }

    private fun createDeviceProfile(
        inv: InvariantDeviceProfile,
        displayInfo: LauncherDisplayInfo,
        deviceProperties: DeviceProperties,
        viewScaleProvider: ViewScaleProvider,
        displayOptionSpec: DisplayOptionSpec,
    ): DeviceProfile {

        val isVerticalBarLayout = deviceProperties.isVerticalBarLayout
        val isScalableGrid =
            !isVerticalBarLayout && !deviceProperties.deviceConfiguration.isExternalDisplay

        val isLandscapeOrientation =
            inv.isFixedLandscape ||
                isVerticalBarLayout ||
                (deviceProperties.isLargeScreen && deviceProperties.isLandscape)

        val context =
            displayInfo.context.createConfigurationContext(
                Configuration(displayInfo.context.resources.configuration).apply {
                    orientation =
                        if (isLandscapeOrientation) Configuration.ORIENTATION_LANDSCAPE
                        else Configuration.ORIENTATION_PORTRAIT
                    densityDpi = displayInfo.densityDpi
                    smallestScreenWidthDp =
                        displayInfo.smallestSizeDp(deviceProperties.createWindowBounds()).toInt()
                }
            )

        val res = context.resources
        // CaretLauncher: no overview or taskbar (createOverviewProfile, createTaskbarProfile).
        val metrics = res.displayMetrics
        iconSizeSteps = IconSizeSteps(res)
        typeIndex = displayOptionSpec.typeIndex
        val shouldApplyWidePortraitDimens =
            deviceProperties.isLargeScreen &&
                !deviceProperties.isLandscape &&
                deviceProperties.aspectRatio < MAX_ASPECT_RATIO_FOR_ALTERNATE_EDIT_STATE
        val responsiveAspectRatio = deviceProperties.widthPx.toFloat() / deviceProperties.heightPx
        // CaretLauncher: no hotseat specs (HotseatSpecsProvider).
        val workspaceCellSpecs =
            ResponsiveCellSpecsProvider.create(
                ResourceHelper(context, displayOptionSpec.workspaceCellSpecsId)
            )
        responsiveWorkspaceCellSpec =
            workspaceCellSpecs.getCalculatedSpec(responsiveAspectRatio, deviceProperties.heightPx)
        // CaretLauncher: no hotseat (createHotseatProfileInitialValues); its bar is the search
        // field (hotseatBarSizePx).
        var allAppsTopPadding = deviceProperties.insets.top
        val numFolderRows = inv.numFolderRows[typeIndex]
        val numFolderColumns = inv.numFolderColumns[typeIndex]
        val availableResponsiveWidth =
            deviceProperties.availableWidthPx -
                (if (isVerticalBarLayout) hotseatBarSizePx else 0)
        val panelCount = deviceProperties.panelCount
        val numWorkspaceColumns = panelCount * inv.numColumns
        val availableResponsiveHeight =
            (deviceProperties.heightPx -
                deviceProperties.insets.top -
                (if (isVerticalBarLayout) 0 else hotseatBarSizePx))
        val workspaceSpecs =
            create(ResourceHelper(context, displayOptionSpec.workspaceSpecsId), Workspace)
        val responsiveWorkspaceWidthSpec =
            workspaceSpecs.getCalculatedSpec(
                responsiveAspectRatio,
                WIDTH,
                numWorkspaceColumns,
                availableResponsiveWidth,
            )
        val responsiveWorkspaceHeightSpec =
            workspaceSpecs.getCalculatedSpec(
                responsiveAspectRatio,
                HEIGHT,
                inv.numRows,
                availableResponsiveHeight,
            )
        val allAppsSpecs =
            create(ResourceHelper(context, displayOptionSpec.allAppsSpecsId), AllApps)
        val responsiveAllAppsWidthSpec =
            allAppsSpecs.getCalculatedSpec(
                responsiveAspectRatio,
                WIDTH,
                displayOptionSpec.numAllAppsColumns,
                deviceProperties.availableWidthPx,
                responsiveWorkspaceWidthSpec,
            )
        if (
            !deviceProperties.deviceConfiguration.isExternalDisplay &&
                inv.appListAlignedWithWorkspaceRow >= 0
        ) {
            allAppsTopPadding +=
                (responsiveWorkspaceHeightSpec.startPaddingPx +
                    inv.appListAlignedWithWorkspaceRow *
                        (responsiveWorkspaceHeightSpec.cellSizePx +
                            responsiveWorkspaceHeightSpec.gutterPx))
        }
        val responsiveAllAppsHeightSpec =
            allAppsSpecs.getCalculatedSpec(
                responsiveAspectRatio,
                HEIGHT,
                inv.numAllAppsRowsForCellHeightCalculation,
                deviceProperties.heightPx - allAppsTopPadding,
                responsiveWorkspaceHeightSpec,
            )
        val folderSpecs = create(ResourceHelper(context, displayOptionSpec.folderSpecsId), Folder)
        responsiveFolderWidthSpec =
            folderSpecs.getCalculatedSpec(
                responsiveAspectRatio,
                WIDTH,
                numFolderColumns,
                responsiveWorkspaceWidthSpec.availableSpace,
                responsiveWorkspaceWidthSpec,
            )
        responsiveFolderHeightSpec =
            folderSpecs.getCalculatedSpec(
                responsiveAspectRatio,
                HEIGHT,
                numFolderRows,
                responsiveWorkspaceHeightSpec.availableSpace,
                responsiveWorkspaceHeightSpec,
            )
        val allAppsCellSpecs =
            ResponsiveCellSpecsProvider.create(
                ResourceHelper(context, displayOptionSpec.allAppsCellSpecsId)
            )
        val responsiveAllAppsCellSpec =
            allAppsCellSpecs.getCalculatedSpec(
                responsiveAspectRatio,
                responsiveAllAppsHeightSpec.availableSpace,
                responsiveWorkspaceCellSpec,
            )

        val isSeascape = deviceProperties.isSeascape(inv)
        val workspaceProfile =
            createWorkspaceProfile(
                /*res*/
                context.resources, /*deviceProperties*/
                deviceProperties, /*inv*/
                inv, /*iconSizeSteps*/
                iconSizeSteps, /*isVerticalLayout*/
                isVerticalBarLayout, /*isScalableGrid*/
                isScalableGrid, /*isQsbInline*/
                false /* CaretLauncher: no hotseat (hotseatProfileInitialValues.isQsbInline) */, /*mResponsiveWorkspaceWidthSpec*/
                responsiveWorkspaceWidthSpec, /*mResponsiveWorkspaceHeightSpec*/
                responsiveWorkspaceHeightSpec, /*mResponsiveWorkspaceCellSpec*/
                responsiveWorkspaceCellSpec, /*metrics*/
                metrics, /*panelCount*/
                panelCount, /*isSeascape*/
                isSeascape, /*hotseatBarSizePx*/
                hotseatBarSizePx,
            )
        var allAppsProfile =
            createAllAppsWithResponsive(
                /*inv*/
                inv, /*deviceProperties*/
                deviceProperties, /*responsiveAllAppsCellSpec*/
                responsiveAllAppsCellSpec, /*responsiveAllAppsWidthSpec*/
                responsiveAllAppsWidthSpec, /*responsiveAllAppsHeightSpec*/
                responsiveAllAppsHeightSpec, /*iconSizeSteps*/
                iconSizeSteps, /*isVerticalBarLayout*/
                isVerticalBarLayout, /*res*/
                res, /*displayOptionSpec*/
                displayOptionSpec, /*allAppsTopPadding*/
                allAppsTopPadding,
            )
        if (inv.enableTwoLinesInAllApps && allAppsProfile.maxAllAppsTextLineCount != 2) {
            // Add extra textHeight to the existing allAppsCellHeight.
            allAppsProfile =
                allAppsProfile.copyWithCellHeightPx(
                    allAppsProfile.cellHeightPx +
                        Utilities.calculateTextHeight(allAppsProfile.iconTextSizePx)
                )
        }
        if (deviceProperties.isTwoPanels) {
            // CaretLauncher: with two panels, the all apps list is the left panel (docs/spec.md
            // 5.5), so it has one panel's columns, as the workspace's left page.
            allAppsProfile =
                allAppsProfile.copy(
                    numShownAllAppsColumns = allAppsProfile.numShownAllAppsColumns / panelCount
                )
        }
        val bottomSheetProfile =
            createBottomSheetProfile(
                deviceProperties,
                res,
                workspaceProfile.edgeMarginPx,
                workspaceProfile,
            )
        val folderProfile =
            createFolderProfile(res, workspaceProfile).let {
                // CaretLauncher: the apps in a folder hide their names with the home screen's
                // (docs/spec.md 5.1), in square cells as wide as the folder's.
                if (!deviceProperties.deviceConfiguration.isWorkspaceItemsLabelHidden) it
                else
                    it.copy(
                        childTextSizePx = 0,
                        maxChildTextLineCount = 0,
                        childDrawablePaddingPx = 0,
                        cellHeightPx = it.cellWidthPx,
                    )
            }
        // CaretLauncher: no hotseat (createHotseatProfile).
        val dropTargetProfile = createDropTargetProfile(res, shouldApplyWidePortraitDimens)
        // CaretLauncher: no system UI profile (createSysuiProfile).

        return DeviceProfile(
            inv = inv,
            displayInfo = displayInfo,
            deviceProperties = deviceProperties,
            viewScaleProvider = viewScaleProvider,
            displayOptionSpec = displayOptionSpec,
            isScalableGrid = isScalableGrid,
            workspaceProfile = workspaceProfile,
            bottomSheetProfile = bottomSheetProfile,
            folderProfile = folderProfile,
            allAppsProfile = allAppsProfile,
            dropTargetProfile = dropTargetProfile,
        )
    }

    private data object DefaultScaleProvider : ViewScaleProvider {

        override fun getScaleFromItemInfo(itemInfo: ItemInfo?) = DEFAULT_SCALE
    }

    companion object {

        private const val MAX_ASPECT_RATIO_FOR_ALTERNATE_EDIT_STATE = 1.5f

        /** Helper method for java interoperability */
        @JvmStatic
        fun DeviceProfile.copyAllAppsProfile(profile: AllAppsProfile) =
            copy(allAppsProfile = profile)
    }
}
