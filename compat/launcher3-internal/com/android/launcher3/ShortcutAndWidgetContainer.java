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

package com.android.launcher3;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.Trace;
import android.view.View;
import android.view.ViewGroup;

import com.android.launcher3.CellLayout.ContainerType;
import com.android.launcher3.celllayout.CellLayoutLayoutParams;
import com.android.launcher3.testing.shared.ResourceUtils;
import com.android.launcher3.widget.LauncherAppWidgetHostView;

/**
 * Stand-in for Launcher3's ShortcutAndWidgetContainer (android-17.0.0_r2): the view that holds
 * and lays out the items of a {@link CellLayout}, which holds one as in Launcher3 (the home
 * screen's page and an open folder's pages). Made from ShortcutAndWidgetContainer.java by deleting
 * what CaretLauncher does not have (the cell padding from the device profile, the QSB, widget
 * scaling and centering, the translation provider, the wallpaper drop command, folder
 * leave-behinds); changes are marked with "CaretLauncher:".
 */
// CaretLauncher: not a FolderIconParent (no folder leave-behind).
public class ShortcutAndWidgetContainer extends ViewGroup {

    private static final int WIDGET_LAYER_MANUAL = 1 << 0;
    private static final int WIDGET_LAYER_PARENT_ALPHA = 1 << 1;

    private int mCellWidth;
    private int mCellHeight;
    private Point mBorderSpace;

    private int mCountX;
    private int mCountY;

    private boolean mInvertIfRtl = false;
    private int mWidgetLayerEnabledMask = 0;

    @ContainerType
    private final int mContainerType;

    public ShortcutAndWidgetContainer(Context context, @ContainerType int containerType) {
        super(context);
        // CaretLauncher: no activity or wallpaper manager (the device profile's cell padding and
        // the wallpaper drop command are not used).
        mContainerType = containerType;
        setClipChildren(false);
    }

    public void setCellDimensions(int cellWidth, int cellHeight, int countX, int countY,
            Point borderSpace) {
        mCellWidth = cellWidth;
        mCellHeight = cellHeight;
        mCountX = countX;
        mCountY = countY;
        mBorderSpace = borderSpace;
    }

    public View getChildAt(int cellX, int cellY) {
        final int count = getChildCount();
        for (int i = 0; i < count; i++) {
            View child = getChildAt(i);
            CellLayoutLayoutParams lp = (CellLayoutLayoutParams) child.getLayoutParams();

            if ((lp.getCellX() <= cellX) && (cellX < lp.getCellX() + lp.cellHSpan)
                    && (lp.getCellY() <= cellY) && (cellY < lp.getCellY() + lp.cellVSpan)) {
                return child;
            }
        }
        return null;
    }

    @Override
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        int count = getChildCount();

        int widthSpecSize = MeasureSpec.getSize(widthMeasureSpec);
        int heightSpecSize = MeasureSpec.getSize(heightMeasureSpec);
        setMeasuredDimension(widthSpecSize, heightSpecSize);

        for (int i = 0; i < count; i++) {
            View child = getChildAt(i);
            if (child.getVisibility() != GONE) {
                measureChild(child);
            }
        }
    }

    public void setupLp(View child) {
        CellLayoutLayoutParams lp = (CellLayoutLayoutParams) child.getLayoutParams();
        // CaretLauncher: widgets are not scaled (DeviceProfile.getAppWidgetScale is 1 outside
        // multi-window) and get the workspace's widget padding from getWidgetPadding.
        if (child instanceof LauncherAppWidgetHostView) {
            lp.setup(mCellWidth, mCellHeight, invertLayoutHorizontally(), mCountX, mCountY,
                    1f, 1f, mBorderSpace,
                    getWidgetPadding(getContext(), mBorderSpace));
        } else {
            lp.setup(mCellWidth, mCellHeight, invertLayoutHorizontally(), mCountX, mCountY,
                    mBorderSpace);
        }
    }

    // Set whether or not to invert the layout horizontally if the layout is in RTL mode.
    public void setInvertIfRtl(boolean invert) {
        mInvertIfRtl = invert;
    }

    public void measureChild(View child) {
        CellLayoutLayoutParams lp = (CellLayoutLayoutParams) child.getLayoutParams();

        // CaretLauncher: widgets are not scaled (DeviceProfile.getAppWidgetScale is 1 outside
        // multi-window) and get the workspace's widget padding from getWidgetPadding.
        if (child instanceof LauncherAppWidgetHostView) {
            lp.setup(mCellWidth, mCellHeight, invertLayoutHorizontally(), mCountX, mCountY,
                    1f, 1f, mBorderSpace,
                    getWidgetPadding(getContext(), mBorderSpace));
        } else {
            lp.setup(mCellWidth, mCellHeight, invertLayoutHorizontally(), mCountX, mCountY,
                    mBorderSpace);
            // CaretLauncher: no cell padding; the icons center themselves in their cells
            // (iconCenterVertically).
        }
        int childWidthMeasureSpec = MeasureSpec.makeMeasureSpec(lp.width, MeasureSpec.EXACTLY);
        int childheightMeasureSpec = MeasureSpec.makeMeasureSpec(lp.height, MeasureSpec.EXACTLY);
        child.measure(childWidthMeasureSpec, childheightMeasureSpec);
    }

    public boolean invertLayoutHorizontally() {
        return mInvertIfRtl && Utilities.isRtl(getResources());
    }

    @Override
    protected void onLayout(boolean changed, int l, int t, int r, int b) {
        Trace.beginSection("ShortcutAndWidgetConteiner#onLayout");
        int count = getChildCount();
        for (int i = 0; i < count; i++) {
            final View child = getChildAt(i);
            if (child.getVisibility() != GONE) {
                layoutChild(child);
            }
        }
        Trace.endSection();
    }

    /**
     * Core logic to layout a child for this ViewGroup.
     */
    public void layoutChild(View child) {
        CellLayoutLayoutParams lp = (CellLayoutLayoutParams) child.getLayoutParams();

        int childLeft = lp.x;
        int childTop = lp.y;

        child.layout(childLeft, childTop, childLeft + lp.width, childTop + lp.height);

        // CaretLauncher: no wallpaper drop command.
    }

    @Override
    protected void dispatchDraw(Canvas canvas) {
        Trace.beginSection("ShortcutAndWidgetContainer#dispatchDraw");
        try {
            super.dispatchDraw(canvas);
        } finally {
            Trace.endSection();
        }
    }

    @Override
    public boolean hasOverlappingRendering() {
        return !Flags.enableIndividualHwLayersOnSwipe() && super.hasOverlappingRendering();
    }

    @Override
    protected boolean onSetAlpha(int alpha) {
        if (Flags.enableIndividualHwLayersOnSwipe()) {
            setWidgetLayer(WIDGET_LAYER_PARENT_ALPHA, alpha < 0xFF);
        }
        return super.onSetAlpha(alpha);
    }

    private void setWidgetLayer(int mask, boolean enabled) {
        boolean hadLayers = mWidgetLayerEnabledMask != 0;
        mWidgetLayerEnabledMask = enabled
                ? (mWidgetLayerEnabledMask | mask)
                : (mWidgetLayerEnabledMask & ~mask);
        boolean hasLayers = mWidgetLayerEnabledMask != 0;

        if (hadLayers == hasLayers) {
            return;
        }

        int layerType = hasLayers ? LAYER_TYPE_HARDWARE : LAYER_TYPE_NONE;
        for (int i = 0; i < getChildCount(); i++) {
            View child = getChildAt(i);
            if (child instanceof LauncherAppWidgetHostView) {
                child.setLayerType(layerType, null);
            }
        }
    }

    /**
     * Enables or disables hardware layer caching on all widget views in this container.
     */
    public void setWidgetLayersEnabled(boolean enabled) {
        setWidgetLayer(WIDGET_LAYER_MANUAL, enabled);
    }

    @Override
    public boolean shouldDelayChildPressedState() {
        return false;
    }

    @Override
    public void requestChildFocus(View child, View focused) {
        super.requestChildFocus(child, focused);
        if (child != null) {
            Rect r = new Rect();
            child.getDrawingRect(r);
            requestRectangleOnScreen(r);
        }
    }

    @Override
    public void cancelLongPress() {
        super.cancelLongPress();

        // Cancel long press for all children
        final int count = getChildCount();
        for (int i = 0; i < count; i++) {
            final View child = getChildAt(i);
            child.cancelLongPress();
        }
    }

    // CaretLauncher: members CaretLauncher adds.

    /** WorkspaceProfile.MIN_WIDGET_PADDING_DP */
    private static final float MIN_WIDGET_PADDING_DP = 6f;

    /**
     * WorkspaceProfile's widgetPadding (there is no DeviceProfile to hold it): when the cells have
     * less than MIN_WIDGET_PADDING_DP between them, the widgets keep that much space from each
     * other.
     */
    public static Rect getWidgetPadding(Context context, Point borderSpace) {
        float minSpacing = ResourceUtils.pxFromDp(MIN_WIDGET_PADDING_DP,
                context.getResources().getDisplayMetrics());
        Rect widgetPadding = new Rect();
        if (borderSpace.x < minSpacing || borderSpace.y < minSpacing) {
            widgetPadding.right = Math.round(Math.max(0f, minSpacing - borderSpace.x));
            widgetPadding.left = widgetPadding.right;
            widgetPadding.bottom = Math.round(Math.max(0f, minSpacing - borderSpace.y));
            widgetPadding.top = widgetPadding.bottom;
        }
        return widgetPadding;
    }
}
