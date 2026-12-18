/*
 * Copyright (C) 2015 The Android Open Source Project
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
package com.android.launcher3.touch;

import static com.android.app.animation.Interpolators.ACCELERATE;
import static com.android.app.animation.Interpolators.DECELERATED_EASE;
import static com.android.app.animation.Interpolators.EMPHASIZED;
import static com.android.app.animation.Interpolators.EMPHASIZED_DECELERATE;
import static com.android.app.animation.Interpolators.FINAL_FRAME;
import static com.android.app.animation.Interpolators.INSTANT;
import static com.android.app.animation.Interpolators.LINEAR;
import static com.android.launcher3.LauncherState.ALL_APPS;
import static com.android.launcher3.LauncherState.NORMAL;
import static com.android.launcher3.states.StateAnimationConfig.ANIM_ALL_APPS_FADE;
import static com.android.launcher3.states.StateAnimationConfig.ANIM_DEPTH;
import static com.android.launcher3.states.StateAnimationConfig.ANIM_HOTSEAT_SCALE;
import static com.android.launcher3.states.StateAnimationConfig.ANIM_SCRIM_FADE;
import static com.android.launcher3.states.StateAnimationConfig.ANIM_VERTICAL_PROGRESS;
import static com.android.launcher3.states.StateAnimationConfig.ANIM_WORKSPACE_SCALE;

import android.view.MotionEvent;
import android.view.animation.Interpolator;

import com.android.app.animation.Interpolators;
import com.android.launcher3.AbstractFloatingView;
import com.android.launcher3.Launcher;
import com.android.launcher3.LauncherState;
import com.android.launcher3.allapps.AllAppsTransitionController;
import com.android.launcher3.states.StateAnimationConfig;

/**
 * TouchController to switch between NORMAL and ALL_APPS state.
 */
/**
 * Stand-in for Launcher3's AllAppsSwipeController (android-17.0.0_r2), made from
 * AllAppsSwipeController.java; changes are marked with "CaretLauncher:". The swipe also starts only
 * where the app lets it ({@link Callbacks}: the search field, or the home screen at its bottom),
 * not while an item is dragged, and the list is CaretLauncher's sheet under the search field.
 */
public class AllAppsSwipeController extends AbstractStateChangeTouchController {

    private static final float ALL_APPS_SCRIM_VISIBLE_THRESHOLD = 0.1f;
    private static final float ALL_APPS_STAGGERED_FADE_THRESHOLD = 0.5f;

    private static final Interpolator ALL_APPS_SCRIM_RESPONDER =
            Interpolators.clampToProgress(
                    LINEAR, ALL_APPS_SCRIM_VISIBLE_THRESHOLD, ALL_APPS_STAGGERED_FADE_THRESHOLD);

    // Depth to apply behind All Apps when it's presented on a sheet.
    private static final Interpolator ALL_APPS_SHEET_DEPTH = DECELERATED_EASE;

    // CaretLauncher: with the all apps transition and the app's callbacks.
    public AllAppsSwipeController(Launcher l, AllAppsTransitionController allAppsController,
            Callbacks callbacks) {
        super(l, SingleAxisSwipeDetector.VERTICAL);
        mAllAppsController = allAppsController;
        mCallbacks = callbacks;
    }

    @Override
    protected boolean canInterceptTouch(MotionEvent ev) {
        if (mCurrentAnimation != null) {
            // If we are already animating from a previous state, we can intercept.
            return true;
        }
        if (AbstractFloatingView.getTopOpenView(mLauncher) != null) {
            return false;
        }
        if (!mLauncher.isInState(NORMAL) && !mLauncher.isInState(ALL_APPS)) {
            // Don't listen for the swipe gesture if we are already in some other state.
            return false;
        }
        // CaretLauncher: not while an item is dragged.
        if (mLauncher.getDragController().isDragging()) {
            return false;
        }
        // CaretLauncher: the app's sheet tells whether the list is at its top.
        if (mLauncher.isInState(ALL_APPS) && !mCallbacks.shouldContainerScroll(ev)) {
            return false;
        }
        // CaretLauncher: a swipe up opens the list only from the search field or the home screen's
        // bottom.
        if (mLauncher.isInState(NORMAL) && !mCallbacks.canOpenFrom(ev)) {
            return false;
        }
        return true;
    }

    @Override
    protected LauncherState getTargetState(LauncherState fromState, boolean isDragTowardPositive) {
        if (fromState == NORMAL && shouldOpenAllApps(isDragTowardPositive)) {
            return ALL_APPS;
        } else if (fromState == ALL_APPS && !isDragTowardPositive) {
            return NORMAL;
        }
        return fromState;
    }

    @Override
    protected float initCurrentAnimation() {
        float range = getShiftRange();
        StateAnimationConfig config = getConfigForStates(mFromState, mToState);
        config.duration = (long) (2 * range);

        // CaretLauncher: the vertical progress the animation starts from (the field's position).
        mAnimationStartProgress = mAllAppsController.getProgress();
        mCurrentAnimation = mLauncher.getStateManager()
                .createAnimationToNewWorkspace(mToState, config);
        // CaretLauncher: something else changing the state (the back gesture, the home button)
        // ends the swipe, as in Launcher3's other state touch controllers.
        mCurrentAnimation.getTarget().addListener(mClearStateOnCancelListener);
        float startVerticalShift = mFromState.getVerticalProgress(mLauncher) * range;
        float endVerticalShift = mToState.getVerticalProgress(mLauncher) * range;
        float totalShift = endVerticalShift - startVerticalShift;
        return 1 / totalShift;
    }

    @Override
    protected StateAnimationConfig getConfigForStates(LauncherState fromState,
            LauncherState toState) {
        StateAnimationConfig config = super.getConfigForStates(fromState, toState);
        config.animProps |= StateAnimationConfig.USER_CONTROLLED;
        if (fromState == NORMAL && toState == ALL_APPS) {
            applyNormalToAllAppsAnimConfig(config, mIsDesktop);
        } else if (fromState == ALL_APPS && toState == NORMAL) {
            applyAllAppsToNormalConfig(config, mIsDesktop);
        }
        return config;
    }

    /**
     * Applies Animation config values for transition from all apps to home.
     */
    public static void applyAllAppsToNormalConfig(StateAnimationConfig config,
            boolean isDesktop) {
        config.setInterpolator(ANIM_SCRIM_FADE,
                Interpolators.reverse(ALL_APPS_SCRIM_RESPONDER));
        config.setInterpolator(ANIM_ALL_APPS_FADE, FINAL_FRAME);
        if (!config.isUserControlled()) {
            if (!isDesktop) {
                config.duration = 200;
            }
            config.setInterpolator(ANIM_VERTICAL_PROGRESS,
                    isDesktop ? EMPHASIZED : ACCELERATE);
        }
        config.setInterpolator(ANIM_WORKSPACE_SCALE,
                Interpolators.reverse(ALL_APPS_SHEET_DEPTH));
        config.setInterpolator(ANIM_HOTSEAT_SCALE, Interpolators.reverse(ALL_APPS_SHEET_DEPTH));
        config.setInterpolator(ANIM_DEPTH, Interpolators.reverse(ALL_APPS_SHEET_DEPTH));
    }

    /**
     * Applies Animation config values for transition from home to all apps.
     */
    public static void applyNormalToAllAppsAnimConfig(
            StateAnimationConfig config, boolean isDesktop) {
        config.setInterpolator(ANIM_ALL_APPS_FADE, INSTANT);
        config.setInterpolator(ANIM_SCRIM_FADE, ALL_APPS_SCRIM_RESPONDER);
        if (!config.isUserControlled()) {
            config.setInterpolator(ANIM_VERTICAL_PROGRESS,
                    isDesktop ? EMPHASIZED_DECELERATE : EMPHASIZED);
        }
        config.setInterpolator(ANIM_WORKSPACE_SCALE, ALL_APPS_SHEET_DEPTH);
        config.setInterpolator(ANIM_HOTSEAT_SCALE, ALL_APPS_SHEET_DEPTH);
        config.setInterpolator(ANIM_DEPTH, ALL_APPS_SHEET_DEPTH);
    }

    // ---- CaretLauncher ----

    /** What the swipe asks of the app's views. */
    public interface Callbacks {
        /** A swipe up from here may open the list (the field, or the home screen at its bottom). */
        boolean canOpenFrom(MotionEvent ev);

        /**
         * ActivityAllAppsContainerView.shouldContainerScroll: a swipe down from here may close the
         * list (the field, or the list at its top).
         */
        boolean shouldContainerScroll(MotionEvent ev);
    }

    private final AllAppsTransitionController mAllAppsController;
    private final Callbacks mCallbacks;

    @Override
    protected AllAppsTransitionController getAllAppsController() {
        return mAllAppsController;
    }

    /**
     * A menu or folder opened (a long press), a drag started, or the state changed since the touch
     * began, which canInterceptTouch would not have let the swipe have.
     */
    @Override
    protected boolean canKeepIntercepting() {
        return AbstractFloatingView.getTopOpenView(mLauncher) == null
                && !mLauncher.getDragController().isDragging()
                && (mLauncher.isInState(NORMAL) || mLauncher.isInState(ALL_APPS));
    }
}
