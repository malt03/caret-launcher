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

package com.android.launcher3.dragndrop

import android.view.View
import com.android.launcher3.AbstractFloatingView
import com.android.launcher3.Launcher
import com.android.launcher3.folder.FolderIcon
import com.android.launcher3.model.data.FolderInfo
import com.android.launcher3.model.data.ItemInfo
import com.android.launcher3.model.data.LauncherAppWidgetInfo
import com.android.launcher3.model.data.WorkspaceItemInfo

/**
 * Handler class for delete target actions that require modifying or interacting with
 * [activityContext]
 *
 * Stand-in for Launcher3's ItemDeleteHandler (android-17.0.0_r2), made from ItemDeleteHandler.kt
 * by deleting what CaretLauncher does not use (Dagger, undo and its snackbar, home screen files,
 * app pairs); changes are marked with "CaretLauncher:".
 */
// CaretLauncher: no Dagger; the app makes one for its Launcher (ActivityComponent).
class ItemDeleteHandler(
    private val activityContext: Launcher,
    // CaretLauncher: no undo or home screen files.
) {

    /**
     * Removes an item from a collection if the item is in a collection. In the case of collection
     * being folder, we simply remove the item from the folder. CaretLauncher: no app pairs.
     *
     * @param itemInfo the [ItemInfo] for the view we're looking to remove from a collection
     * @param deleteFromDb whether or not to delete this item from the db.
     * @return true if we removed an item from a collection, false otherwise.
     */
    private fun removeItemFromCollectionIfNecessary(
        itemInfo: ItemInfo,
        deleteFromDb: Boolean,
    ): Boolean {
        // CaretLauncher: the home screen's Workspace stand-in finds the views.
        val collectionIcon: View? = activityContext.workspace.getViewByItemId(itemInfo.container)
        if (collectionIcon is FolderIcon) {
            // Remove the shortcut from the folder before removing it from launcher
            val folder = collectionIcon.folder
            folder.removeFolderContent(true, itemInfo)
            return true
        }
        // CaretLauncher: no app pairs.
        return false
    }

    /**
     * Unbinds the view for the specified item, and removes the item and all its children.
     *
     * @param itemInfo the [ItemInfo] for this view.
     * @param deleteFromDb whether or not to delete this item from the db.
     * @param reason the reason for removal.
     */
    @JvmOverloads
    fun removeItem(itemInfo: ItemInfo?, deleteFromDb: Boolean, reason: String? = null): Boolean {
        return when (itemInfo) {
            is WorkspaceItemInfo -> {
                if (!removeItemFromCollectionIfNecessary(itemInfo, deleteFromDb)) {
                    activityContext.workspace.bindItemRemoved(itemInfo)
                }
                if (deleteFromDb) {
                    activityContext.modelWriter.deleteItemFromDatabase(itemInfo, reason)
                }
                true
            }
            // CaretLauncher: FolderInfo is the only CollectionInfo.
            is FolderInfo -> {
                if (!removeItemFromCollectionIfNecessary(itemInfo, deleteFromDb)) {
                    activityContext.workspace.bindItemRemoved(itemInfo)
                }
                if (deleteFromDb) {
                    activityContext.modelWriter.deleteCollectionAndContentsFromDatabase(itemInfo)
                }
                true
            }
            is LauncherAppWidgetInfo -> {
                activityContext.workspace.bindItemRemoved(itemInfo)
                if (deleteFromDb) {
                    activityContext.modelWriter.deleteWidgetInfo(
                        itemInfo,
                        activityContext.appWidgetHolder,
                        reason,
                    )
                }
                true
            }
            else -> false
        }
    }

    /** Initiates a delete operation. The operation must be completed using [completeDelete] */
    fun prepareToUndoDelete(item: ItemInfo) {
        // CaretLauncher: no undo.
    }

    /** Completes a delete operation for [item] */
    fun completeDelete(item: ItemInfo, reason: String) {
        // CaretLauncher: no home screen files, and no state to restore as there is no undo.
        removeItem(item, deleteFromDb = true, reason)
        // CaretLauncher: one page, so no empty screens to strip.

        AbstractFloatingView.closeOpenViews(
            activityContext,
            false,
            AbstractFloatingView.TYPE_WIDGET_RESIZE_FRAME or AbstractFloatingView.TYPE_FOLDER,
        )
        // CaretLauncher: no undo, so no snackbar: the item is removed at once.
    }
}
