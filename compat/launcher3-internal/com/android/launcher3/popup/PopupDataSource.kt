/*
 * Copyright (C) 2025 The Android Open Source Project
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

package com.android.launcher3.popup

import android.appwidget.AppWidgetHostView
import android.view.View
import com.android.launcher3.AbstractFloatingView
import com.android.launcher3.Launcher
import com.android.launcher3.LauncherSettings.Favorites.ITEM_TYPE_APPWIDGET
import com.android.launcher3.LauncherSettings.Favorites.ITEM_TYPE_FOLDER
import com.android.launcher3.R
import com.android.launcher3.model.data.ItemInfo
import com.android.launcher3.views.ActivityContext
import com.android.launcher3.widget.LauncherAppWidgetHostView
import com.android.launcher3.widget.LauncherAppWidgetProviderInfo

// CaretLauncher: derived from PopupDataSource.kt (android-17.0.0_r2), keeping the remove action and
// the folders' and widgets' mappers; no app pairs, home screen files (FileSystemShortcuts) or
// custom widgets. Changes are marked with "CaretLauncher:".

object PopupDataSource : PopupDataMapper {

    val removeDataSource =
        PopupData(
            iconResId = R.drawable.ic_remove_no_shadow,
            labelResId = R.string.remove_system_shortcut_label,
            category = PopupCategory.SYSTEM_SHORTCUT_FIXED,
            type = "remove",
        ) { activityContext: ActivityContext, itemInfo: ItemInfo, view: View ->
            AbstractFloatingView.closeAllOpenViews(activityContext)
            activityContext.activityComponent.itemDeleteHandler.apply {
                prepareToUndoDelete(itemInfo)
                completeDelete(itemInfo, "Item removed using popupMenu")
            }
        }

    override fun getPopupDataByItemInfo(itemInfo: ItemInfo): List<PopupData>? {
        return when (itemInfo.itemType) {
            // CaretLauncher: no app pairs or custom widgets.
            ITEM_TYPE_FOLDER,
            ITEM_TYPE_APPWIDGET -> listOf(removeDataSource)
            else -> null
        }
    }
}

// CaretLauncher: not injected; the launcher makes it with itself.
class AppWidgetSystemShortcuts(private val activity: ActivityContext) : PopupDataMapper {

    // Popup data for widget settings shortcut.
    private val widgetSettingsPopupData =
        PopupData(
            iconResId = R.drawable.ic_setting,
            labelResId = R.string.widget_settings,
            category = PopupCategory.SYSTEM_SHORTCUT_FIXED,
            type = "widget_configure",
        ) { activityContext: ActivityContext, itemInfo: ItemInfo, view: View ->
            if (view is LauncherAppWidgetHostView) {
                // CaretLauncher: the home screen starts the widget's configuration and waits for
                // its result (Launcher.setWaitingForResult, LauncherWidgetHolder
                // .startConfigActivity with REQUEST_RECONFIGURE_APPWIDGET).
                (activityContext as Launcher).startWidgetReconfigure(view)
            }
        }

    override fun getPopupDataByItemInfo(itemInfo: ItemInfo): List<PopupData>? {
        if (itemInfo.itemType != ITEM_TYPE_APPWIDGET) return null
        val widgetInfo =
            (activity.content.getViewByItemId(itemInfo.id) as? AppWidgetHostView)?.appWidgetInfo
                as? LauncherAppWidgetProviderInfo ?: return null
        return if (widgetInfo.isReconfigurable) listOf(widgetSettingsPopupData) else null
    }

    // CaretLauncher: no TAG, as nothing is logged here.
}

// CaretLauncher: no home screen files (FileSystemShortcuts, the rest of the file).
