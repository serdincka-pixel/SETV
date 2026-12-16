# T-221 – Update card at the top right while the playlist is refreshed (issue #387)

## Goal

Show on the home screen (and the other main screens) when the shown playlist is being updated in the background, with
progress and result, instead of only inside Settings > Playlists. Requested in issue #387: "Progress bar on homescreen
to show playlist update/reload".

## Affected files

- `app/src/main/java/com/ipvio/stream/RefreshBadgeLogic.kt` (new, pure Kotlin): when the card is shown, result state, percent text.
- `app/src/main/java/com/ipvio/stream/RefreshBadge.kt` (new): `RefreshBadgeHost` owns the top-right slot (update card or
  `MetaBadge`), draws the card (ring/spinner/check/warning, title, one detail line), and publishes `TopBadgeState.refreshShown`.
- `app/src/main/java/com/ipvio/stream/MainActivity.kt`: mounts `RefreshBadgeHost` instead of `MetaBadge` at the top right
  (same place: not in the player or on the add-playlist screen).
- `app/src/main/java/com/ipvio/stream/Header.kt`: `HeaderBar` asks `HeaderRoomLogic.needsRoom` for room; `ReloadButton` shows a
  spinner while a load runs (`PlaylistStore.loading && PlaylistStore.heavy`); pressing it during a load still does nothing.
- `app/src/main/java/com/ipvio/stream/HeaderRoomLogic.kt`: `needsRoom(genreRunning, genreTotal, refreshVisible)`.
- `app/src/main/java/com/ipvio/stream/BrowseScreen.kt`: browse header keeps room for the shared slot as well.
- `app/src/main/java/com/ipvio/stream/DictT221.kt` (new) and `Lang.kt`: four new texts (title and confirmation lines) in all 16 languages.
- Tests: `RefreshBadgeLogicTest.kt`, `DictT221Test.kt`, `HeaderRoomLogicTest.kt` (new cases).
- Docs: `CHANGELOG.md`, `docs/FEATURES.md`, `docs/BEHAVIOUR-REGISTER.md` (B-220, B-209 amended), `docs/TESTING.md` (T49),
  `docs/tasks/WORK_STATE.md`, `docs/tasks/TRANSLATION-QUEUE.md`.

## Acceptance criteria

- While `loading && heavy` and the shown playlist has entries, the card shows "Updating playlist", a determinate ring with
  percent and size (when the server reported a size) or a spinner with the current phase, plus the phase while the size is unknown.
- After the update ends the card shows "Playlist updated / All up to date" for `RESULT_SHOWN_MS` (5 s), or "Not updated" with
  `PlaylistStore.refreshError` when the refresh failed. A new running update replaces a result still on screen.
- First load without entries keeps the full loading screen (`PlaylistLoadingOverlay`); no card is drawn in the player or on the add screen.
- The genre card is hidden while the update card is shown and returns afterwards. The header (Home) and the browse header keep
  room for whichever card is shown, so reload, bell and profile stay reachable.
- The reload icon is a spinner during download/parse; a second press still starts nothing.
- No stored keys, file formats, routes or manifest components change.

## Risks

- Extra recomposition in `RefreshBadgeHost` while `channels` is read: only a boolean `isNotEmpty()` is read; the home list
  itself is not touched. The card only changes state a few times per update.
- `refreshError` may also come from other failed background refreshes; the card then shows the same message that Settings > Playlists shows.
- The card overlaps the top-right content area just like the genre card; it is not focusable and disappears by itself.

## Validation

- Gradle `testDebugUnitTest`: see `docs/TESTING.md` T49 (run 16 Dec 2026, all green).
- Gradle `assembleDebug`: built.
- `.claude/scripts/ui-check.sh`, `behaviour-check.sh`, `english-check.sh`, `protected-check.sh`: see `docs/tasks/WORK_STATE.md`.
- Device steps: B-220. Not device tested.

## Status

Done, not device tested. Translations drafted by the assistant, native review open.
