package com.malt03.caretlauncher.ui

import org.junit.Assert.assertEquals
import org.junit.Test

class DefaultHomeDialogTest {
    /** docs/spec.md 1.5: the dialog asks at the 1st, 3rd, 7th, 15th... icon open. */
    @Test
    fun asksAtOpensWhoseGapsDouble() {
        assertEquals(listOf(1, 3, 7, 15, 31, 63), (0..100).filter(DefaultHomeDialog::asksOn))
    }
}
