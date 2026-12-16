package com.ipvio.stream

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

/** T-221: the texts of the update card in every language. */
class DictT221Test {
    private fun rows(block: String) = block.lineSequence().filter { it.isNotBlank() }.map { it.split("¦") }.toList()
    private val columns = listOf(DictT221Nl, DictT221Ar, DictT221Pl, DictT221Zh, DictT221Pt, DictT221He, DictT221Uk)

    @Test fun everyMainRowHasAllNineLanguages() {
        rows(DictT221).forEach { r ->
            assertEquals("row: " + r[0], 9, r.size)
            assertTrue("empty text in row: " + r[0], r.all { it.isNotBlank() })
        }
    }

    @Test fun everyColumnBlockCoversEveryKeyOnceWithTwoParts() {
        val keys = rows(DictT221).map { it[0] }
        for (c in columns) {
            val r = rows(c)
            assertEquals(keys, r.map { it[0] })
            r.forEach { assertEquals("row: " + it[0], 2, it.size); assertTrue(it[1].isNotBlank()) }
        }
    }

    @Test fun englishColumnHasNoGermanLetters() {
        rows(DictT221).forEach { r -> assertFalse("German letter in: " + r[1], Regex("[äöüÄÖÜß]").containsMatchIn(r[1])) }
    }

    @Test fun theEnglishLabelsAndTurkishAreRight() {
        val en = rows(DictT221).associate { it[0] to it[1] }
        val tr = rows(DictT221).associate { it[0] to it[2] }
        assertEquals("Updating playlist", en["Playlist wird aktualisiert"])
        assertEquals("Playlist updated", en["Playlist aktualisiert"])
        assertEquals("Not updated", en["Nicht aktualisiert"])
        assertEquals("All up to date", en["Alles aktuell"])
        assertEquals("Oynatma listesi güncelleniyor", tr["Playlist wird aktualisiert"])
        assertEquals("Her şey güncel", tr["Alles aktuell"])
    }

    @Test fun theKeysAreExactlyTheTextsOfTheCode() {
        val keys = rows(DictT221).map { it[0] }.toSet()
        listOf("Playlist wird aktualisiert", "Playlist aktualisiert", "Nicht aktualisiert", "Alles aktuell").forEach {
            assertTrue("missing key: $it", it in keys)
        }
        assertEquals(4, keys.size)
    }
}
