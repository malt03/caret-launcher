/*
 * Copyright (C) 2016 The Android Open Source Project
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

package com.android.launcher3.util;

import android.content.ComponentName;

import androidx.annotation.Nullable;

import com.android.launcher3.PendingAddItemInfo;
import com.android.launcher3.model.data.AppInfo;
import com.android.launcher3.model.data.ItemInfo;
import com.android.launcher3.model.data.LauncherAppWidgetInfo;
import com.android.launcher3.model.data.WorkspaceItemInfo;

/**
 * Utility methods using package manager
 *
 * <p>Stand-in for Launcher3's PackageManagerHelper (android-17.0.0_r2): only
 * {@link #parseTargetForAppInfo}, copied from PackageManagerHelper.java. The long-press menu's
 * "App info" (SystemShortcut.APP_INFO) uses it; there is no Dagger singleton.
 */
public class PackageManagerHelper {

    /** Extracts the component name to be used for launching AppInfo screen */
    @Nullable
    public static ComponentName parseTargetForAppInfo(ItemInfo info) {
        // CaretLauncher: instanceof in place of the switch's patterns, which Java 17 lacks.
        if (info instanceof AppInfo ai) return ai.componentName;
        if (info instanceof WorkspaceItemInfo wi) return wi.getTargetComponent();
        if (info instanceof PendingAddItemInfo paii) return paii.componentName;
        if (info instanceof LauncherAppWidgetInfo lawi) return lawi.providerName;
        return null;
    }
}
