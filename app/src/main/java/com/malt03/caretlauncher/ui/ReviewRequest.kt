package com.malt03.caretlauncher.ui

import android.app.Activity
import android.content.Context
import android.util.Log
import androidx.core.content.edit
import com.google.android.play.core.review.ReviewManagerFactory
import java.time.LocalDate

/**
 * docs/spec.md 1.6: asks for a review once, with Google Play's in-app review, from the [ASKS_ON_DAY]th
 * day the app is used as the default home app.
 *
 * Google Play decides whether its card shows, and does not tell: a request it took is the one time
 * this asks. One that fails (such as without Google Play) is made again on another day.
 */
class ReviewRequest(private val activity: Activity) {
    /** The days of use: how many, and the last one (LocalDate.toEpochDay). */
    data class UseDays(val count: Int, val last: Long) {
        fun usedOn(day: Long): UseDays = if (day == last) this else UseDays(count + 1, day)

        val isEnough: Boolean get() = count >= ASKS_ON_DAY
    }

    private val prefs = activity.getSharedPreferences(PREFS, Context.MODE_PRIVATE)
    private var isRequesting = false

    /** Counts today, on which the home screen is shown as the default home app. */
    fun countToday() {
        if (prefs.getBoolean(KEY_ASKED, false)) return
        val days = useDays()
        val counted = days.usedOn(today())
        if (counted == days) return
        prefs.edit {
            putInt(KEY_DAYS, counted.count)
            putLong(KEY_LAST_DAY, counted.last)
        }
    }

    /**
     * Asks if it is time to. Google Play is asked for the review first, which takes a moment;
     * [canShow] tells whether the user is still doing nothing on the home screen by then. If not,
     * the next call asks again.
     */
    fun askIfTime(canShow: () -> Boolean) {
        if (isRequesting || prefs.getBoolean(KEY_ASKED, false) || !useDays().isEnough) return
        if (prefs.getLong(KEY_FAILED_DAY, NO_DAY) == today()) return
        isRequesting = true
        val manager = ReviewManagerFactory.create(activity)
        manager.requestReviewFlow().addOnCompleteListener { request ->
            isRequesting = false
            if (!request.isSuccessful) {
                Log.w(TAG, "No review from Google Play", request.exception)
                prefs.edit { putLong(KEY_FAILED_DAY, today()) }
                return@addOnCompleteListener
            }
            if (!canShow()) return@addOnCompleteListener
            prefs.edit { putBoolean(KEY_ASKED, true) }
            manager.launchReviewFlow(activity, request.result)
        }
    }

    private fun useDays() = UseDays(prefs.getInt(KEY_DAYS, 0), prefs.getLong(KEY_LAST_DAY, NO_DAY))

    private fun today(): Long = LocalDate.now().toEpochDay()

    companion object {
        const val ASKS_ON_DAY = 7

        private const val TAG = "ReviewRequest"
        private const val PREFS = "review_request"
        private const val KEY_DAYS = "days"
        private const val KEY_LAST_DAY = "last_day"
        private const val KEY_FAILED_DAY = "failed_day"
        private const val KEY_ASKED = "asked"

        /** No day yet (LocalDate.toEpochDay never gives it). */
        const val NO_DAY = Long.MIN_VALUE
    }
}
