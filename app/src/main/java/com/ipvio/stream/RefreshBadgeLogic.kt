package com.ipvio.stream

/**
 * T-221 (issue #387): state of the small update card at the top right while the shown playlist is refreshed in the
 * background (header reload button, start/hourly refresh) and for a few seconds after it ended. Pure Kotlin without
 * Android imports, covered by JVM tests.
 */
object RefreshBadgeLogic {
    /** How long the result (done or failed) stays visible after a shown update ended. */
    const val RESULT_SHOWN_MS = 5_000L

    enum class State { HIDDEN, RUNNING, DONE, FAILED }

    /**
     * The card is for updates while a list is already on screen. A first load without entries uses the full loading
     * screen ([PlaylistLoadingOverlay]) instead. [loading] / [heavy] are PlaylistStore.loading / PlaylistStore.heavy,
     * [hasItems] tells whether the playlist currently has shown entries.
     */
    fun running(loading: Boolean, heavy: Boolean, hasItems: Boolean): Boolean = loading && heavy && hasItems

    /** Result right after a shown update ended: failed when a refresh error is reported, otherwise done. */
    fun result(refreshError: String?): State = if (refreshError.isNullOrBlank()) State.DONE else State.FAILED

    /** What the card shows now: a running update wins over a result that is still being shown. */
    fun state(running: Boolean, afterRunning: State): State = if (running) State.RUNNING else afterRunning

    /** "43 %" for the status line while downloading, or empty when the server did not report a size. */
    fun percent(fraction: Float?): String = if (fraction == null) "" else ((fraction * 100).toInt()).toString() + " %"
}
