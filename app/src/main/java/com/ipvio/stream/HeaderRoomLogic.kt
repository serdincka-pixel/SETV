package com.ipvio.stream

/**
 * T-217 (finding F11 of the styles plan): room the home header keeps free at its right end while the genre detection card
 * ([MetaBadge], drawn over the screen at the top right) is visible, so the bell and profile buttons are not covered.
 * Pure Kotlin without Android imports; all values in dp.
 */
object HeaderRoomLogic {
    /** Space between the header buttons and the card. */
    const val GAP_DP = 12f

    /** Card width + the card's distance to the right screen edge + [gap] − the header's own right padding; never negative. */
    fun reserveDp(cardWidth: Float, cardEnd: Float, headerEnd: Float, gap: Float = GAP_DP): Float =
        (cardWidth + cardEnd + gap - headerEnd).coerceAtLeast(0f)

    /**
     * T-221 (issue #387): whether a card sits at the top right and the header has to keep room for it. The update card
     * ([RefreshBadge]) shares the slot with the genre card ([MetaBadge]) and replaces it while it is shown.
     */
    fun needsRoom(genreRunning: Boolean, genreTotal: Int, refreshVisible: Boolean): Boolean =
        refreshVisible || (genreRunning && genreTotal > 0)
}
