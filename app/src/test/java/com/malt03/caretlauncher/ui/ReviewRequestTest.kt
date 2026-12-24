package com.malt03.caretlauncher.ui

import com.malt03.caretlauncher.ui.ReviewRequest.Companion.NO_DAY
import com.malt03.caretlauncher.ui.ReviewRequest.UseDays
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class ReviewRequestTest {
    private fun usedOn(vararg days: Long) = days.fold(UseDays(0, NO_DAY), UseDays::usedOn)

    @Test
    fun aDayCountsOnce() {
        assertEquals(1, usedOn(100, 100, 100).count)
        assertEquals(2, usedOn(100, 100, 101, 101).count)
    }

    /** docs/spec.md 1.6: the days on which another launcher is the default are left out. */
    @Test
    fun daysWithoutUseDoNotCount() {
        assertEquals(3, usedOn(100, 105, 130).count)
    }

    @Test
    fun theSeventhDayIsEnough() {
        assertFalse(usedOn(1, 2, 3, 4, 5, 6).isEnough)
        assertTrue(usedOn(1, 2, 3, 4, 5, 6, 7).isEnough)
        assertTrue(usedOn(1, 2, 3, 4, 5, 6, 7, 8).isEnough)
    }
}
