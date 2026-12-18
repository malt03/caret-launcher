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

package com.android.launcher3.util

import android.content.Context
import com.android.launcher3.Launcher

/**
 * Interface for providing default values for preferences and other configuration settings. This
 * allows different launcher builds (e.g., AOSP vs. Nexus) to specify their own default values.
 *
 * Stand-in for Launcher3's DefaultsValueProvider (android-17.0.0_r2): only the values copied code
 * reads, without Dagger. CaretLauncher has no desktop mode (its home screen is the same on every
 * device type), so the values are BaseDefaultsValueProvider's when not on a desktop.
 */
interface DefaultsValueProvider {
    /** Returns whether the device is currently in desktop mode. */
    val isOnDesktop: Boolean

    /** Returns whether we should animate the popup menu. */
    val animatePopupMenu: Boolean

    companion object {
        @JvmStatic fun get(context: Context): DefaultsValueProvider = BaseDefaultsValueProvider

        /** CaretLauncher: the launcher is not a Context here. */
        @JvmStatic fun get(launcher: Launcher): DefaultsValueProvider = BaseDefaultsValueProvider
    }
}

/** Default implementation of {@link DefaultsValueProvider}. */
// CaretLauncher: an object without Dagger or DisplayController.
object BaseDefaultsValueProvider : DefaultsValueProvider {
    // CaretLauncher: no desktop mode (upstream: DisplayController's device type is TYPE_DESKTOP).
    override val isOnDesktop: Boolean = false

    // CaretLauncher: !Flags.largeScreenPopupMenuAnimation() || !isOnDesktop, which is true when
    // not on a desktop.
    override val animatePopupMenu: Boolean = true
}
