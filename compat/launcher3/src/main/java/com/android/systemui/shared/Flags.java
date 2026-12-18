package com.android.systemui.shared;

/**
 * Stand-in for the aconfig-generated com.android.systemui.shared.Flags (frameworks/libs/systemui
 * aconfig/systemui.aconfig). Values follow AOSP build/release at android-17.0.0_r2 (cp1a); a flag
 * the release does not set is off.
 */
public final class Flags {
    private Flags() {}

    /** Not set in the release: DISABLED. */
    public static boolean enableDynamicWorkProfileIconViaDpm() {
        return false;
    }
}
