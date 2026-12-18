/*
 * Copyright (C) 2024 The Android Open Source Project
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

package com.android.launcher3.dagger;

import android.content.Context;

import com.android.launcher3.InvariantDeviceProfile;
import com.android.launcher3.folder.FolderNameSuggestionLoader;
import com.android.launcher3.notification.NotificationRepository;
import com.android.launcher3.util.ApiWrapper;
import com.android.launcher3.util.ScreenOnTracker;
import com.android.launcher3.util.SettingsCache;
import com.android.launcher3.widget.util.WidgetSizeHandler;
import com.android.launcher3.widgetpicker.WidgetPickerComposeWrapper;
import com.android.launcher3.widgetpicker.datasource.WidgetCreatorAppPackageProvider;

import dagger.BindsInstance;

/**
 * Launcher base component for Dagger injection.
 *
 * This class is not actually annotated as a Dagger component, since it is not used directly as one
 * in Launcher3. Variants should extend this component and add ancillary modules.
 *
 * <p>Stand-in for Launcher3's LauncherBaseAppComponent (android-17.0.0_r2): only the objects the
 * copied code asks for. CaretLauncher: no icons database name or safe mode in the builder.
 */
public interface LauncherBaseAppComponent {
    SettingsCache getSettingsCache();
    ScreenOnTracker getScreenOnTracker();
    InvariantDeviceProfile getIDP();

    /** CaretLauncher: folders have no names (docs/spec.md 5.2), so there is no loader. */
    default FolderNameSuggestionLoader getFolderNameSuggestionLoader() {
        return null;
    }

    WidgetPickerComposeWrapper getWidgetPickerComposeWrapper();
    WidgetCreatorAppPackageProvider getWidgetCreatorAppPackageProvider();
    WidgetSizeHandler getWidgetSizeHandler();
    NotificationRepository getNotificationRepository();
    ApiWrapper getApiWrapper();

    /** Builder for LauncherBaseAppComponent. */
    interface Builder {
        @BindsInstance Builder appContext(@ApplicationContext Context context);
        LauncherBaseAppComponent build();
    }
}
