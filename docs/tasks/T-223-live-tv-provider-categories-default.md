# T-223 – Live TV lists only the provider's categories by default (TiviMate-like)

## Goal

On the maintainer's TV, Live TV listed the automatic genre categories (Sport, Movies, Documentaries, Kids, News, Music)
before the provider's own categories. Request: like TiviMate, show every provider category directly. The switch
"Genre categories in Live TV" already existed (default on since #96); this change makes provider categories only the
default, also for existing installs once.

## Affected files

- `app/src/main/java/com/ipvio/stream/LiveGenreLogic.kt`: `genresDefault(stored, migrated)` (pure, tested).
- `app/src/main/java/com/ipvio/stream/LiveTimeshift.kt` (`LiveSettings`): default `genres = false`; one-time migration marker
  `ver` = 1 in `ipvio_livetv`; `save` writes the marker too. No stored key renamed or removed.
- `app/src/main/java/com/ipvio/stream/LiveTab.kt`: hidden genre keys only count for the "Hidden" row while genre categories
  are on; the start page genre rows follow the same switch (no genre rows when off).
- `app/src/main/java/com/ipvio/stream/SettingsReset.kt`: "Reset" on Live TV & guide sets genre categories back to off.
- Test: `LiveGenreLogicTest.kt` (new case for default and migration).
- Docs: `CHANGELOG.md`, `docs/BEHAVIOUR-REGISTER.md` (B-222), `docs/TESTING.md` (T51), `docs/FEATURES.md`,
  `docs/tasks/WORK_STATE.md`.

## Acceptance criteria

- With the default (genre categories off) the Live TV category column is: optional playlist chooser, Start, TV guide,
  channel search, multi view, favorites, own lists, new channel list, All channels, then the provider categories in the
  selected order (provider order, A-Z or own). No GEN:* rows.
- Switching "Genre categories in Live TV" on lists the six genre categories before favorites as before and shows the genre
  rows on the start page again; switching off hides both at once.
- Existing installs (stored `genres = true`, no `ver`) start once with genre categories off; after that the stored choice
  always wins, so switching them back on survives restarts. New installs default to off.
- Hidden provider categories, favorites, own lists, recordings, playback, the player channel list and all filters are unchanged.

## Risks

- Existing users who liked the automatic genre categories get them switched off once after the update; the switch in
  Settings > Live TV & guide brings them back. This is deliberate (maintainer request "provider categories only by default").
- The migration writes `ver` = 1 and `genres` = false into `ipvio_livetv` on first start; no user data is removed.
- With genre categories off, hidden GEN:* keys stay in `ipvio_hidecats` but are ignored until the switch is turned on again.

## Validation

- Gradle `testDebugUnitTest` and `assembleDebug`: green (see WORK_STATE).
- Device steps: B-222. Not device tested here (the TV has the release build with its own data; the debug APK has its own app id).

## Status

Done, not device tested.
