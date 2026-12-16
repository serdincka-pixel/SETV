package com.ipvio.stream

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

/** T-221 (issue #387): update card at the top right while the shown playlist is being refreshed. */
class RefreshBadgeLogicTest {
    @Test fun cardShowsOnlyForAnUpdateWithAListOnScreen() {
        assertTrue(RefreshBadgeLogic.running(loading = true, heavy = true, hasItems = true))
        // first load without entries: the full loading screen is shown instead
        assertFalse(RefreshBadgeLogic.running(loading = true, heavy = true, hasItems = false))
        // fast cache read without download or parse
        assertFalse(RefreshBadgeLogic.running(loading = true, heavy = false, hasItems = true))
        assertFalse(RefreshBadgeLogic.running(loading = false, heavy = true, hasItems = true))
    }

    @Test fun resultIsDoneWithoutErrorAndFailedWithRefreshError() {
        assertEquals(RefreshBadgeLogic.State.DONE, RefreshBadgeLogic.result(null))
        assertEquals(RefreshBadgeLogic.State.DONE, RefreshBadgeLogic.result(""))
        assertEquals(RefreshBadgeLogic.State.FAILED, RefreshBadgeLogic.result("Keine Verbindung"))
    }

    @Test fun runningWinsOverAResultStillOnScreen() {
        assertEquals(RefreshBadgeLogic.State.RUNNING, RefreshBadgeLogic.state(running = true, afterRunning = RefreshBadgeLogic.State.DONE))
        assertEquals(RefreshBadgeLogic.State.RUNNING, RefreshBadgeLogic.state(running = true, afterRunning = RefreshBadgeLogic.State.FAILED))
        assertEquals(RefreshBadgeLogic.State.DONE, RefreshBadgeLogic.state(running = false, afterRunning = RefreshBadgeLogic.State.DONE))
        assertEquals(RefreshBadgeLogic.State.HIDDEN, RefreshBadgeLogic.state(running = false, afterRunning = RefreshBadgeLogic.State.HIDDEN))
    }

    @Test fun percentIsWholeNumberOrEmptyWhenSizeIsUnknown() {
        assertEquals("43 %", RefreshBadgeLogic.percent(0.43f))
        assertEquals("0 %", RefreshBadgeLogic.percent(0f))
        assertEquals("99 %", RefreshBadgeLogic.percent(0.99f))
        assertEquals("", RefreshBadgeLogic.percent(null))
    }

    @Test fun resultStaysLongEnoughToBeRead() {
        assertTrue(RefreshBadgeLogic.RESULT_SHOWN_MS >= 3_000L)
    }
}
