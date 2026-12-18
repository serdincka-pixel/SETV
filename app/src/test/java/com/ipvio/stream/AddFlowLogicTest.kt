package com.ipvio.stream

import org.junit.Assert.*
import org.junit.Test

class AddFlowLogicTest {
    @Test fun cancelAfterResumeReloadsWhenNothingWasShown() {
        assertTrue(AddFlowLogic.shouldReloadAfterAddClosed(true, false, true, false, false))
    }

    @Test fun cancelDoesNotReloadWhenListWasShownButIsEmptyByMode() {
        assertFalse(AddFlowLogic.shouldReloadAfterAddClosed(true, false, true, false, true))
    }

    @Test fun noReloadWhileLoadingOrStillAddingOrListPresent() {
        assertFalse(AddFlowLogic.shouldReloadAfterAddClosed(true, false, true, true, false))
        assertFalse(AddFlowLogic.shouldReloadAfterAddClosed(true, true, true, false, false))
        assertFalse(AddFlowLogic.shouldReloadAfterAddClosed(true, false, false, false, false))
        assertFalse(AddFlowLogic.shouldReloadAfterAddClosed(false, false, true, false, false))
    }

    @Test fun settingsPageStaysOnlyOnSettingsTabWithPlaylists() {
        assertTrue(AddFlowLogic.keepsSettingsPage(MenuLogic.SETTINGS, true))
        assertFalse(AddFlowLogic.keepsSettingsPage(MenuLogic.SETTINGS, false))
        assertFalse(AddFlowLogic.keepsSettingsPage(MenuLogic.HOME, true))
    }

    @Test fun addScreenOpensOnStartOnlyWithoutSavedListOrWhenResumingAdd() {
        // T-225: a saved list that is still being recovered does not open the add screen
        assertFalse(AddFlowLogic.opensAddOnStart("http://example.test/list.m3u", false, false))
        assertFalse(AddFlowLogic.opensAddOnStart(null, false, true))
        assertTrue(AddFlowLogic.opensAddOnStart(null, false, false))
        assertTrue(AddFlowLogic.opensAddOnStart("http://example.test/list.m3u", true, false))
        assertTrue(AddFlowLogic.opensAddOnStart(null, true, true))
    }
}
