/*
 * Copyright (C) 2018 The Android Open Source Project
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
package com.android.launcher3.views;

import static com.android.launcher3.util.Executors.MAIN_EXECUTOR;

import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.graphics.Rect;
import android.view.View;
import android.view.View.AccessibilityDelegate;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import com.android.launcher3.DeviceProfile;
import com.android.launcher3.DeviceProfile.OnDeviceProfileChangeListener;
import com.android.launcher3.dagger.ActivityComponent;
import com.android.launcher3.dot.DotInfo;
import com.android.launcher3.dragndrop.DragController;
import com.android.launcher3.dragndrop.DragOnLongClickListener;
import com.android.launcher3.model.IModelWriter;
import com.android.launcher3.celllayout.CellPosMapper;
import com.android.launcher3.model.data.ItemInfo;
import com.android.launcher3.popup.PopupContainer;
import com.android.launcher3.popup.SystemShortcut;
import com.android.launcher3.util.LauncherBindableItemsContainer;
import com.android.launcher3.util.LooperExecutor;
import com.android.launcher3.util.RunnableList;

import java.util.List;
import java.util.function.Consumer;
import java.util.stream.Stream;

/**
 * An interface to be used along with a context for various activities in Launcher. This allows a
 * generic class to depend on Context subclass instead of an Activity.
 *
 * <p>Stand-in for Launcher3's ActivityContext (android-17.0.0_r2), made from ActivityContext.java
 * by deleting what CaretLauncher does not use; changes are marked with "CaretLauncher:".
 */
// CaretLauncher: not a SavedStateRegistryOwner; the home screen's Launcher is not an activity.
public interface ActivityContext {

    /** Returns the dagger graph for this UI context */
    // CaretLauncher: the ActivityComponent stand-in, not Dagger's; an empty one by default.
    default ActivityComponent getActivityComponent() {
        return new ActivityComponent();
    }

    default LooperExecutor getUiExecutor() {
        return MAIN_EXECUTOR;
    }

    default boolean finishAutoCancelActionMode() {
        return false;
    }

    /**
     * Returns true if this context supports adding shortcuts to the workspace.
     */
    default boolean canAddWorkspaceShortcut() {
        return false;
    }

    default AccessibilityDelegate getAccessibilityDelegate() {
        return null;
    }

    default Rect getFolderBoundingBox() {
        // CaretLauncher: the stand-in DeviceProfile has no open folder bounds
        // (getAbsoluteOpenFolderBounds); the drag layer.
        BaseDragLayer dragLayer = getDragLayer();
        return new Rect(0, 0, dragLayer.getWidth(), dragLayer.getHeight());
    }

    /**
     * After calling {@link #getFolderBoundingBox()}, we calculate a (left, top) position for a
     * Folder of size width x height to be within those bounds. However, the chosen position may
     * not be visually ideal (e.g. uncanny valley of centeredness), so here's a chance to update it.
     * @param inOutPosition A 2-size array where the first element is the left position of the open
     *     folder and the second element is the top position. Should be updated in place if desired.
     * @param bounds The bounds that the open folder should fit inside.
     * @param width The width of the open folder.
     * @param height The height of the open folder.
     */
    default void updateOpenFolderPosition(int[] inOutPosition, Rect bounds, int width, int height) {
    }

    /**
     * The root view to support drag-and-drop and popup support.
     */
    BaseDragLayer getDragLayer();

    /**
     * Returns the primary content of this context
     */
    @NonNull
    default LauncherBindableItemsContainer getContent() {
        return op -> null;
    }

    DeviceProfile getDeviceProfile();

    /** Registered {@link OnDeviceProfileChangeListener} instances. */
    List<OnDeviceProfileChangeListener> getOnDeviceProfileChangeListeners();

    /** Notifies listeners of a {@link #getDeviceProfile} change. */
    default void dispatchDeviceProfileChanged() {
        DeviceProfile deviceProfile = getDeviceProfile();
        List<OnDeviceProfileChangeListener> listeners = getOnDeviceProfileChangeListeners();
        for (int i = listeners.size() - 1; i >= 0; i--) {
            listeners.get(i).onDeviceProfileChanged(deviceProfile);
        }
    }

    /** Register listener for {@link #getDeviceProfile} changes. */
    default void addOnDeviceProfileChangeListener(OnDeviceProfileChangeListener listener) {
        getOnDeviceProfileChangeListeners().add(listener);
    }

    /** Unregister listener for {@link #getDeviceProfile} changes. */
    default void removeOnDeviceProfileChangeListener(OnDeviceProfileChangeListener listener) {
        getOnDeviceProfileChangeListeners().remove(listener);
    }

    /**
     * Controller for supporting item drag-and-drop
     */
    default DragController getDragController() {
        return null;
    }

    /**
     * Returns {@code true} if popups can use a range of color shades instead of a singular color.
     */
    default boolean canUseMultipleShadesForPopup() {
        return true;
    }

    default View.OnClickListener getItemOnClickListener() {
        return v -> {
            // No op.
        };
    }

    /** Long-click callback used for All Apps items. */
    default DragOnLongClickListener getAllAppsItemLongClickListener() {
        return (v, o) -> false;
    }

    default DotInfo getDotInfoForItem(ItemInfo info) {
        return getActivityComponent().getPopupDataProvider().getDotInfoForItem(info);
    }

    /**
     * Hides the keyboard if it is visible
     */
    default void hideKeyboard() {
        // CaretLauncher: no KeyboardStateManager; a context with a keyboard to hide overrides this.
    }

    /**
     * Safely starts an activity.
     *
     * @param v View starting the activity.
     * @param intent Base intent being launched. Note that this can be different from what the
     * item defines (e.g. secondary actions launched from a shortcut).
     * @param item Item associated with the view.
     * @return RunnableList for listening for animation finish if the activity was properly
     *         or started, {@code null} if the launch finished
     */
    default RunnableList startActivitySafely(
            View v, Intent intent, @Nullable ItemInfo item) {
        // CaretLauncher: the home screen (Launcher) starts activities; nothing else does.
        return null;
    }

    default CellPosMapper getCellPosMapper() {
        // CaretLauncher: no hotseat, so the model's cells are the presenter's.
        return CellPosMapper.DEFAULT;
    }

    /** Returns a writer for updating model properties */
    default IModelWriter getModelWriter() {
        // CaretLauncher: the home screen's Launcher returns its model's writer; nothing else
        // changes the home model.
        return null;
    }

    /** Configures a popup before it is shown on this surface */
    default void configurePopupContainer(PopupContainer<?> popup, ItemInfo itemInfo) { }

    /**
     * Returns a stream of system shortcuts supported for the given item info.
     *
     * @param itemInfo The item info for which to retrieve supported shortcuts.
     * @return A stream of system shortcuts.
     */
    default Stream<SystemShortcut.Factory> getSupportedShortcuts(ItemInfo itemInfo) {
        return null;
    }

    /** Returns the current ActivityContext as context */
    Context asContext();

    /**
     * Returns the ActivityContext associated with the given Context, or throws an exception if
     * the Context is not associated with any ActivityContext.
     */
    // CaretLauncher: the home screen's ActivityContext is not a Context; the activity holding it
    // gives it (Provider).
    static ActivityContext lookupContext(Context context) {
        ActivityContext activityContext = lookupContextNoThrow(context);
        if (activityContext == null) {
            throw new IllegalArgumentException("Cannot find ActivityContext in parent tree");
        }
        return activityContext;
    }

    /**
     * Returns the ActivityContext associated with the given Context, or null if
     * the Context is not associated with any ActivityContext.
     */
    // CaretLauncher: also through a Provider, as lookupContext.
    static ActivityContext lookupContextNoThrow(Context context) {
        if (context instanceof ActivityContext activityContext) {
            return activityContext;
        } else if (context instanceof Provider p) {
            return p.getActivityContext();
        } else if (context instanceof ContextWrapper cw) {
            return lookupContextNoThrow(cw.getBaseContext());
        } else {
            return null;
        }
    }

    /**
     * Adds the given item to the home screen workspace.
     */
    default void addToWorkspace(ItemInfo item, @Nullable Consumer<Boolean> callback) {
        addToWorkspace(item, false, callback);
    }

    /**
     * Adds the given item to the home screen workspace with accessibility option.
     */
    default void addToWorkspace(
            ItemInfo item, boolean accessibility, @Nullable Consumer<Boolean> callback) {}

    // CaretLauncher: members CaretLauncher adds.

    /**
     * Implemented by the activity that holds an ActivityContext which is not itself a Context
     * (the home screen's Launcher), so {@link #lookupContext} can find it.
     */
    interface Provider {
        ActivityContext getActivityContext();
    }
}
