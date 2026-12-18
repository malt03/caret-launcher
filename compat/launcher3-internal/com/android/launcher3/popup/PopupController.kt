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

import android.view.View
import com.android.launcher3.dragndrop.DragController
import com.android.launcher3.views.ActivityContext

/**
 * Controller interface for popups. It handles actions for the popups such as showing and dismissing
 * popups.
 */
interface PopupController {
    /**
     * Shows the popup when called.
     *
     * @return Popup which handles drag related actions due to showing the popup.
     */
    fun show(view: View): Popup?

    /** Dismisses the popup when called. */
    fun dismiss() {}

    /** Factory for making a popup controller. */
    companion object PopupControllerFactory {

        /** Creates a popup controller */
        // CaretLauncher: no injectable popup controller (Flags.injectablePopupController, which
        // also needs Flags.expandableLongPressMenu that the release config disables) and no
        // Dagger, so the caller passes the repository and the drag controller.
        fun createPopupController(
            popupDataRepository: PopupDataRepository,
            dragController: DragController,
        ): PopupController =
            PopupControllerForExtraHomeScreenItems(popupDataRepository, dragController)

        /** Creates a popup controller for app icons */
        // CaretLauncher: no injectable popup controller (see createPopupController).
        fun createPopupControllerForAppIcons(activityContext: ActivityContext): PopupController =
            PopupControllerForAppIcon()

        // CaretLauncher: no shouldUseInjectablePopupController or getItemInfoForDragFromViewTag
        // (only the injectable PopupControllerImpl uses them).
    }
}
