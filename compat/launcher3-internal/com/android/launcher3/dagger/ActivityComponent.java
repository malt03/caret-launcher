package com.android.launcher3.dagger;

import com.android.launcher3.allapps.AllAppsStore;
import android.graphics.drawable.AdaptiveIconDrawable;
import android.graphics.drawable.Drawable;

import com.android.launcher3.dragndrop.DragController;
import com.android.launcher3.dragndrop.ItemDeleteHandler;
import com.android.launcher3.model.data.ItemInfo;
import com.android.launcher3.popup.PopupDataProvider;
import com.android.launcher3.util.BlurBackgroundHelper;

/**
 * Stand-in for Launcher3's Dagger activity component. Only what DragController, DragView and the long-press menu read.
 * There is no system (cross-window) drag. The app may override the icon loader for DragView's
 * spring icons.
 */
public class ActivityComponent {
    private PopupDataProvider mPopupDataProvider;

    /**
     * CaretLauncher: Launcher3's @ActivityContextSingleton AllAppsStore, which the all apps list and
     * the notification dots (PopupDataProvider) share.
     */
    private final AllAppsStore mAppsStore = new AllAppsStore();

    public AllAppsStore getAppsStore() {
        return mAppsStore;
    }

    /** CaretLauncher: the popup data provider is made by the app, which knows the context. */
    public void setPopupDataProvider(PopupDataProvider provider) {
        mPopupDataProvider = provider;
    }

    public PopupDataProvider getPopupDataProvider() {
        return mPopupDataProvider;
    }

    private ItemDeleteHandler mItemDeleteHandler;

    /** CaretLauncher: the item delete handler is made by the app, which knows the launcher. */
    public void setItemDeleteHandler(ItemDeleteHandler handler) {
        mItemDeleteHandler = handler;
    }

    public ItemDeleteHandler getItemDeleteHandler() {
        return mItemDeleteHandler;
    }

    /**
     * CaretLauncher: Launcher3's @ActivityContextSingleton BlurBackgroundHelper. Upstream's own
     * blurs nothing (isBlurEnabled is false); only Pixel's subclass does.
     */
    private final BlurBackgroundHelper mBlurBackgroundHelper = new BlurBackgroundHelper();

    public BlurBackgroundHelper getBlurBackgroundHelper() {
        return mBlurBackgroundHelper;
    }

    public DragController.SystemDragHandler getSystemDragController() {
        return null;
    }

    /** Returns no full drawable by default, so DragView shows the preview bitmap without springs. */
    public IconLoader getIconLoader() {
        return (info, width, height, shouldThemeIcon) -> null;
    }

    /** Stand-in for the icon loader DragView uses for spring icons. */
    public interface IconLoader {
        FullDrawable getFullDrawable(
                ItemInfo info, int width, int height,
                boolean shouldThemeIcon);
    }

    /** The adaptive icon and badge returned for spring icons. */
    public static class FullDrawable {
        public AdaptiveIconDrawable icon;
        public Drawable badge;
    }
}
