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
 * Modified for CaretLauncher: LauncherAppModule is CaretLauncher's. This is android-17.0.0_r1's
 * src_no_quickstep version, which r2 removed (only quickstep/src_dagger's remains, on
 * QuickstepBaseAppComponent).
 * See docs/launcher3-porting.md and third_party/launcher3/UPSTREAM.md.
 */

package com.android.launcher3.dagger;

import dagger.Component;

/**
 * Root component for Dagger injection for Launcher AOSP.
 */
@LauncherAppSingleton
@Component(modules = LauncherAppModule.class)
public interface LauncherAppComponent extends LauncherBaseAppComponent {
    /** Builder for aosp LauncherAppComponent. */
    @Component.Builder
    interface Builder extends LauncherBaseAppComponent.Builder {
        LauncherAppComponent build();
    }
}
