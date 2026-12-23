/*
 * Copyright (C) 2021 The Android Open Source Project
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
package com.android.launcher3;

import static com.android.launcher3.Utilities.dpiFromPx;
import static com.android.launcher3.deviceprofile.parser.DisplayOption.parseWeightedPredefinedDisplayOption;
import static com.android.launcher3.deviceprofile.parser.DeviceTypedMap.COUNT_SIZES;
import static com.android.launcher3.testing.shared.ResourceUtils.INVALID_RESOURCE_HANDLE;

import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.text.TextUtils;
import android.util.DisplayMetrics;

import androidx.annotation.DimenRes;
import androidx.annotation.IntDef;
import androidx.annotation.Nullable;
import androidx.annotation.StyleRes;
import androidx.annotation.XmlRes;

import com.android.launcher3.dagger.LauncherAppComponent;
import com.android.launcher3.deviceprofile.DeviceProfileBuilder;
import com.android.launcher3.deviceprofile.parser.DisplayOption;
import com.android.launcher3.deviceprofile.parser.DisplayOptionSpec;
import com.android.launcher3.deviceprofile.parser.GridOption;
import com.android.launcher3.display.LauncherDisplayInfo;
import com.android.launcher3.testing.shared.ResourceUtils;
import com.android.launcher3.util.DaggerSingletonObject;
import com.android.launcher3.util.WindowBounds;
import com.android.launcher3.util.window.WindowManagerProxy;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/**
 * Stand-in for Launcher3's InvariantDeviceProfile (android-17.0.0_r2), made from
 * InvariantDeviceProfile.java by deleting Dagger, the preferences (the grid name, the fixed
 * landscape mode, the two line all apps labels) and the partner overrides;
 * changes are marked with "CaretLauncher:". The app works its grid out with {@link #initGrid}
 * (GridSpec).
 */
public class InvariantDeviceProfile {

    public static final String TAG = "IDP";
    // CaretLauncher: the Dagger singleton is the app's one IDP (LauncherAppState.getIDP,
    // through LauncherAppModule.provideIDP).
    public static final DaggerSingletonObject<InvariantDeviceProfile> INSTANCE =
            new DaggerSingletonObject<>(LauncherAppComponent::getIDP);

    public static final String GRID_NAME_PREFS_KEY = "idp_grid_name";
    public static final String NON_FIXED_LANDSCAPE_GRID_NAME_PREFS_KEY =
            "idp_non_fixed_landscape_grid_name";

    @Retention(RetentionPolicy.SOURCE)
    @IntDef({TYPE_PHONE, TYPE_MULTI_DISPLAY, TYPE_TABLET, TYPE_DESKTOP})
    public @interface DeviceType {
    }

    public static final int TYPE_PHONE = 0;
    public static final int TYPE_MULTI_DISPLAY = 1;
    public static final int TYPE_TABLET = 2;
    public static final int TYPE_DESKTOP = 3;

    private static final float ICON_SIZE_DEFINED_IN_APP_DP = 48;

    // CaretLauncher: no partner overrides (RES_GRID_*), DisplayController, preferences or theme.

    /**
     * Number of icons per row and column in the workspace.
     */
    public int numRows;
    public int numColumns;
    public int numSearchContainerColumns;

    /**
     * Number of icons per row and column in the folder.
     */
    public int[] numFolderRows;
    public int[] numFolderColumns;
    public float[] iconSize;
    public int iconBitmapSize;
    public int fillResIconDpi;
    public @DeviceType int deviceType;
    public LauncherDisplayInfo displayInfo;

    public @DimenRes int inlineNavButtonsEndSpacing;

    public @StyleRes int folderStyle;

    public @StyleRes int cellStyle;

    /**
     * Number of icons inside the hotseat area.
     */
    public int numShownHotseatIcons;

    /**
     * Number of icons inside the hotseat area that is stored in the database. This is greater than
     * or equal to numnShownHotseatIcons, allowing for a seamless transition between two hotseat
     * sizes that share the same DB.
     */
    public int numDatabaseHotseatIcons;

    /**
     * Number of columns in the all apps list.
     */
    public int numAllAppsColumns;
    public int numAllAppsRowsForCellHeightCalculation;
    public int numDatabaseAllAppsColumns;
    public @StyleRes int allAppsStyle;

    @XmlRes
    public int devicePaddingId = INVALID_RESOURCE_HANDLE;

    public DisplayOptionSpec displayOptionSpec = DisplayOptionSpec.DEFAULT_SPEC;
    public DisplayOptionSpec twoPanelDisplayOptionSpec = DisplayOptionSpec.DEFAULT_SPEC;

    private String mLocale = "";
    public boolean enableTwoLinesInAllApps = false;

    // If non-negative, the workspace row with which top of the all apps container is to be aligned
    // with.
    public int appListAlignedWithWorkspaceRow = -1;

    /**
     * Fixed landscape mode is the landscape on the phones.
     */
    public boolean isFixedLandscape = false;

    @GridType
    public int gridType;
    public String dbFile;
    public int defaultLayoutId;
    public boolean[] inlineQsb = new boolean[COUNT_SIZES];

    /**
     * An immutable list of supported profiles.
     */
    public List<DeviceProfile> supportedProfiles = Collections.emptyList();

    public Point defaultWallpaperSize;

    // CaretLauncher: no taskbar (taskbarModeUtil).

    private final List<OnIDPChangeListener> mChangeListeners = new CopyOnWriteArrayList<>();

    // CaretLauncher: no Dagger; the app inits the grid (initGrid).
    public InvariantDeviceProfile() {
    }

    /**
     * CaretLauncher: initGrid(String) with the display info and the columns of the grid the items
     * are in (DeviceGridState) from the app, and no grid name (GRID_NAME), fixed landscape mode or
     * logs.
     */
    public void initGrid(LauncherDisplayInfo displayInfo, int gridColumns, HomeGrid homeGrid) {
        DisplayOption displayOption = parseWeightedPredefinedDisplayOption(
                displayInfo,
                /* gridName= */ null,
                /* isFixedLandscapeMode= */ false,
                // Filter out options that don't have the same number of columns as the grid
                gridColumns
        );

        initGridForDisplayOption(displayInfo, displayOption, homeGrid);
    }

    // CaretLauncher: no backup and restore (reset).

    private void initGridForDisplayOption(
            LauncherDisplayInfo displayInfo, DisplayOption displayOption, HomeGrid homeGrid) {
        Context context = displayInfo.context;
        // CaretLauncher: no ENABLE_TWOLINE_ALLAPPS_TOGGLE preference (enableTwoLinesInAllApps).
        mLocale = context.getResources().getConfiguration().locale.toString();

        DisplayMetrics metrics = context.getResources().getDisplayMetrics();
        GridOption closestProfile = displayOption.grid;
        // CaretLauncher: the rows are counted by the app (homeGrid, below), once the display
        // option's specs are known.
        numColumns = closestProfile.numColumns;
        numSearchContainerColumns = closestProfile.numSearchContainerColumns;
        dbFile = closestProfile.dbFile;
        gridType = closestProfile.gridType;
        defaultLayoutId = closestProfile.defaultLayoutId;

        numFolderRows = closestProfile.numFolderRows;
        numFolderColumns = closestProfile.numFolderColumns;
        folderStyle = closestProfile.folderStyle;

        cellStyle = closestProfile.cellStyle;

        devicePaddingId = closestProfile.devicePaddingId;

        displayOptionSpec = closestProfile.getDisplayOptionSpec();
        twoPanelDisplayOptionSpec = closestProfile.getTwoPanelDisplayOptionSpec();
        // CaretLauncher: as many rows as fit at the home screen's row pitch in the smallest window
        // of the displays, in place of the display option's (closestProfile.numRows).
        this.deviceType = displayInfo.getDeviceType();
        numRows = homeGrid.countRows(displayInfo, this);

        numAllAppsRowsForCellHeightCalculation =
                closestProfile.numAllAppsRowsForCellHeightCalculation;
        appListAlignedWithWorkspaceRow = closestProfile.allAppsAlignedWithWorkspaceRow;
        this.deviceType = displayInfo.getDeviceType();
        this.displayInfo = displayInfo;

        inlineNavButtonsEndSpacing = closestProfile.inlineNavButtonsEndSpacing;

        iconSize = displayOption.iconSizes;
        float maxIconSize = iconSize[0];
        for (int i = 1; i < iconSize.length; i++) {
            maxIconSize = Math.max(maxIconSize, iconSize[i]);
        }
        iconBitmapSize = ResourceUtils.pxFromDp(maxIconSize, metrics);

        fillResIconDpi = getLauncherIconDensity(iconBitmapSize);

        numShownHotseatIcons = displayOptionSpec.numShownHotseatIcons;
        numDatabaseHotseatIcons = deviceType == TYPE_MULTI_DISPLAY || deviceType == TYPE_DESKTOP
                ? twoPanelDisplayOptionSpec.numShownHotseatIcons : numShownHotseatIcons;

        allAppsStyle = closestProfile.allAppsStyle;

        numAllAppsColumns = displayOptionSpec.numAllAppsColumns;
        numDatabaseAllAppsColumns = deviceType == TYPE_MULTI_DISPLAY
                ? twoPanelDisplayOptionSpec.numAllAppsColumns : numAllAppsColumns;

        inlineQsb = closestProfile.inlineQsb;

        // Fixed Landscape mode
        isFixedLandscape = closestProfile.isFixedLandscape;

        // CaretLauncher: no partner overrides (applyPartnerDeviceProfileOverrides).

        final List<DeviceProfile> localSupportedProfiles = new ArrayList<>();
        defaultWallpaperSize = new Point(displayInfo.currentSize);
        for (WindowBounds bounds : displayInfo.supportedBounds) {
            // CaretLauncher: only the windows the home screen is shown in, which a phone's
            // landscape is not. The grid's rows are counted for these; in a lower window they give
            // cells no widget is ever shown in, and WidgetSizeHandler would tell the widgets those.
            if (homeGrid.isShownIn(displayInfo, bounds)) {
                DeviceProfileBuilder builder = newDPBuilder(displayInfo)
                        .setIsMultiDisplay(deviceType == TYPE_MULTI_DISPLAY)
                        .setWindowBounds(bounds);
                homeGrid.setUpBuilder(builder, bounds);
                localSupportedProfiles.add(builder.build());
            }

            // Wallpaper size should be the maximum of the all possible sizes Launcher expects
            int displayWidth = bounds.bounds.width();
            int displayHeight = bounds.bounds.height();
            defaultWallpaperSize.y = Math.max(defaultWallpaperSize.y, displayHeight);

            // We need to ensure that there is enough extra space in the wallpaper
            // for the intended parallax effects
            float parallaxFactor =
                    dpiFromPx(Math.min(displayWidth, displayHeight), displayInfo.getDensityDpi())
                            < 720
                            ? 2
                            : wallpaperTravelToScreenWidthRatio(displayWidth, displayHeight);
            defaultWallpaperSize.x =
                    Math.max(defaultWallpaperSize.x, Math.round(parallaxFactor * displayWidth));
        }
        supportedProfiles = Collections.unmodifiableList(localSupportedProfiles);
    }

    // CaretLauncher: public, for the split screen's profile (GridSpec).
    public DeviceProfileBuilder newDPBuilder(LauncherDisplayInfo info) {
        return new DeviceProfileBuilder(this, info, WindowManagerProxy.INSTANCE);
    }

    public void addOnChangeListener(OnIDPChangeListener listener) {
        mChangeListeners.add(listener);
    }

    public void removeOnChangeListener(OnIDPChangeListener listener) {
        mChangeListeners.remove(listener);
    }

    // CaretLauncher: no grid settings (setCurrentGrid).

    private Object[] toModelState() {
        return new Object[]{
                numColumns, numRows, numSearchContainerColumns, numDatabaseHotseatIcons,
                iconBitmapSize, fillResIconDpi, numDatabaseAllAppsColumns, dbFile, mLocale};
    }

    /**
     * CaretLauncher: public, with the context whose displays the grid is for. The home activity
     * calls it on its configuration changes, in place of DisplayController, and when the label
     * setting changes, in place of the preference listener.
     */
    public void onConfigChanged(Context context) {
        Object[] oldState = toModelState();

        // Re-init grid
        // CaretLauncher: through the app (GridInitializer), without a grid name.
        if (sGridInitializer != null) {
            sGridInitializer.initGrid(context, this);
        }

        boolean modelPropsChanged = !Arrays.equals(oldState, toModelState());
        for (OnIDPChangeListener listener : mChangeListeners) {
            listener.onIdpChanged(modelPropsChanged);
        }

        // CaretLauncher: no icon shape to make again (ThemeManager.generateIconShape).
    }

    /**
     * @return all the grid options that can be shown on the device
     */
    public List<GridOption> parseAllGridOptions(Context context) {
        return GridOption.parseAllValid(context, displayInfo, deviceType, isFixedLandscape);
    }

    private int getLauncherIconDensity(int requiredSize) {
        // Densities typically defined by an app.
        int[] densityBuckets = new int[]{
                DisplayMetrics.DENSITY_LOW,
                DisplayMetrics.DENSITY_MEDIUM,
                DisplayMetrics.DENSITY_TV,
                DisplayMetrics.DENSITY_HIGH,
                DisplayMetrics.DENSITY_XHIGH,
                DisplayMetrics.DENSITY_XXHIGH,
                DisplayMetrics.DENSITY_XXXHIGH
        };

        int density = DisplayMetrics.DENSITY_XXXHIGH;
        for (int i = densityBuckets.length - 1; i >= 0; i--) {
            float expectedSize = ICON_SIZE_DEFINED_IN_APP_DP * densityBuckets[i]
                    / DisplayMetrics.DENSITY_DEFAULT;
            if (expectedSize >= requiredSize) {
                density = densityBuckets[i];
            }
        }

        return density;
    }

    @Override
    public String toString() {
        return "IDP(numRows=" + numRows + ",numColumns=" + numColumns + ")";
    }

    // CaretLauncher: no partner overrides (applyPartnerDeviceProfileOverrides).

    // CaretLauncher: no secondary displays (createDeviceProfileForSecondaryDisplay).

    public DeviceProfile getDeviceProfile(Context context) {
        // CaretLauncher: the grid is not inited in the constructor.
        if (supportedProfiles.isEmpty() && sGridInitializer != null) {
            sGridInitializer.initGrid(context, this);
        }
        Rect bounds = WindowManagerProxy.INSTANCE.getCurrentBounds(context);
        int rotation = WindowManagerProxy.INSTANCE.getRotation(context);
        return getBestMatch(bounds.width(), bounds.height(), rotation);
    }

    /**
     * Returns the device profile matching the provided screen configuration
     */
    public DeviceProfile getBestMatch(float screenWidth, float screenHeight, int rotation) {
        DeviceProfile bestMatch = supportedProfiles.get(0);
        float minDiff = Float.MAX_VALUE;

        for (DeviceProfile profile : supportedProfiles) {
            float diff = Math.abs(profile.getDeviceProperties().getWidthPx() - screenWidth)
                    + Math.abs(profile.getDeviceProperties().getHeightPx() - screenHeight);
            if (diff < minDiff) {
                minDiff = diff;
                bestMatch = profile;
            } else if (diff == minDiff && profile.getDeviceProperties().getRotationHint() == rotation) {
                bestMatch = profile;
            }
        }
        return bestMatch;
    }

    /**
     * As a ratio of screen height, the total distance we want the parallax effect to span
     * horizontally
     */
    private static float wallpaperTravelToScreenWidthRatio(int width, int height) {
        float aspectRatio = width / (float) height;

        // At an aspect ratio of 16/10, the wallpaper parallax effect should span 1.5 * screen width
        // At an aspect ratio of 10/16, the wallpaper parallax effect should span 1.2 * screen width
        // We will use these two data points to extrapolate how much the wallpaper parallax effect
        // to span (ie travel) at any aspect ratio:

        final float ASPECT_RATIO_LANDSCAPE = 16 / 10f;
        final float ASPECT_RATIO_PORTRAIT = 10 / 16f;
        final float WALLPAPER_WIDTH_TO_SCREEN_RATIO_LANDSCAPE = 1.5f;
        final float WALLPAPER_WIDTH_TO_SCREEN_RATIO_PORTRAIT = 1.2f;

        // To find out the desired width at different aspect ratios, we use the following two
        // formulas, where the coefficient on x is the aspect ratio (width/height):
        //   (16/10)x + y = 1.5
        //   (10/16)x + y = 1.2
        // We solve for x and y and end up with a final formula:
        final float x =
                (WALLPAPER_WIDTH_TO_SCREEN_RATIO_LANDSCAPE
                        - WALLPAPER_WIDTH_TO_SCREEN_RATIO_PORTRAIT) /
                        (ASPECT_RATIO_LANDSCAPE - ASPECT_RATIO_PORTRAIT);
        final float y = WALLPAPER_WIDTH_TO_SCREEN_RATIO_PORTRAIT - x * ASPECT_RATIO_PORTRAIT;
        return x * aspectRatio + y;
    }

    public interface OnIDPChangeListener {

        /**
         * Called when the device provide changes
         */
        void onIdpChanged(boolean modelPropertiesChanged);
    }

    // CaretLauncher: no DisplayOptionSpec (createDisplayOptionSpec), which only the external
    // displays and the DeviceProfile.Builder use.

    // ---- CaretLauncher ----

    @Nullable
    private static GridInitializer sGridInitializer;

    /** CaretLauncher: set by the app as it starts. */
    public static void setGridInitializer(@Nullable GridInitializer initializer) {
        sGridInitializer = initializer;
    }

    /**
     * CaretLauncher: inits the grid of the context's displays with {@link #initGrid}, when it is
     * asked for before the home screen has (the widget picker can be made again before the home
     * screen, after the process ended). Launcher3's constructor does.
     */
    public interface GridInitializer {
        void initGrid(Context context, InvariantDeviceProfile idp);
    }

    /** CaretLauncher: what the app decides of the home grid (docs/spec.md 5.1). */
    public interface HomeGrid {
        /**
         * Counts the home grid's rows for the displays, in place of the display option's;
         * {@link #initGrid} calls it with {@link #displayOptionSpec} and {@link #deviceType} set.
         */
        int countRows(LauncherDisplayInfo displayInfo, InvariantDeviceProfile idp);

        /** Whether the home screen is ever shown in the window {@code bounds} of a display. */
        boolean isShownIn(LauncherDisplayInfo displayInfo, WindowBounds bounds);

        /**
         * Sets what Launcher3 reads from its preferences (WORKSPACE_ITEMS_LABEL_HIDDEN), and the
         * search field's bar in place of the hotseat.
         */
        void setUpBuilder(DeviceProfileBuilder builder, WindowBounds bounds);
    }
}
