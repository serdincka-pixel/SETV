package com.ipvio.stream

/**
 * #96: which automatic genre categories (Sport, Movies, ...) Live TV lists before the provider's categories
 * (pure logic, no Android). With the switch off there are none, so the provider's own categories follow "All channels".
 */
object LiveGenreLogic {
    fun visible(genreKeys: Collection<String>, hidden: Collection<String>, enabled: Boolean): List<String> =
        if (!enabled) emptyList() else genreKeys.filter { it !in hidden }

    /**
     * T-223 (TiviMate-like category list): automatic genre categories are off by default, so Live TV lists only the
     * provider's own categories. [migrated] = the one-time migration marker (`ver` in `ipvio_livetv`) is already stored:
     * from then on the user's own [stored] choice counts. Installs from before the default change start with them off once.
     */
    fun genresDefault(stored: Boolean, migrated: Boolean): Boolean = if (migrated) stored else false
}
