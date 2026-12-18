package com.ipvio.stream

/**
 * Rules around the add-playlist screen and the empty list state (without Android, testable).
 */
object AddFlowLogic {
    /**
     * Closing the add screen reloads the saved playlist only if nothing was ever shown (e.g. a resumed add was cancelled).
     * A list that is empty only because of the playlist mode (Live only / VOD only) must not trigger a reload.
     */
    fun shouldReloadAfterAddClosed(wasAdding: Boolean, adding: Boolean, channelsEmpty: Boolean, loading: Boolean, hasShownList: Boolean): Boolean =
        wasAdding && !adding && channelsEmpty && !loading && !hasShownList

    /** The settings tab keeps showing the settings (instead of the empty-list screen) as long as playlists exist. */
    fun keepsSettingsPage(tab: Int, hasPlaylists: Boolean): Boolean = tab == MenuLogic.SETTINGS && hasPlaylists

    /**
     * T-225: the add screen opens at a cold start only for an interrupted add or when there is really no saved playlist.
     * A saved copy that cannot be decrypted yet (late keystore, retries running in the background) must not ask for the
     * playlist again; the home screen waits for the recovery instead.
     */
    fun opensAddOnStart(savedUrl: String?, resumeAdd: Boolean, recovering: Boolean): Boolean =
        resumeAdd || (savedUrl == null && !recovering)
}
