package com.ipvio.stream

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

/** #96: the automatic genre categories of Live TV can be switched off as a whole (pure, no Android). T-223: off by default. */
class LiveGenreLogicTest {
    private val keys = listOf("GEN:sport", "GEN:movies", "GEN:kids")

    @Test
    fun on_listsAllGenresExceptHiddenOnes_inOrder() {
        assertEquals(keys, LiveGenreLogic.visible(keys, emptyList(), true))
        assertEquals(listOf("GEN:sport", "GEN:kids"), LiveGenreLogic.visible(keys, listOf("GEN:movies"), true))
    }

    @Test
    fun off_listsNone_whatEverIsHidden() {
        assertEquals(emptyList<String>(), LiveGenreLogic.visible(keys, emptyList(), false))
        assertEquals(emptyList<String>(), LiveGenreLogic.visible(keys, listOf("GEN:movies"), false))
    }

    @Test
    fun noGenres_isEmpty() {
        assertEquals(emptyList<String>(), LiveGenreLogic.visible(emptyList(), emptyList(), true))
    }

    @Test
    fun genresAreOffByDefault_forNewAndExistingInstallsOnce() {
        // T-223: new install / no stored choice and before the one-time migration: provider categories only
        assertFalse(LiveGenreLogic.genresDefault(stored = false, migrated = false))
        // existing install with the old default stored: off once after the update
        assertFalse(LiveGenreLogic.genresDefault(stored = true, migrated = false))
        // after the migration the user's own choice counts (switching genre categories back on stays on)
        assertTrue(LiveGenreLogic.genresDefault(stored = true, migrated = true))
        assertFalse(LiveGenreLogic.genresDefault(stored = false, migrated = true))
    }
}
