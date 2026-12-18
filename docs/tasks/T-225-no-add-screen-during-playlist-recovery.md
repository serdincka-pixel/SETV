# T-225 - Do not ask for the playlist on start while the saved list is still being recovered

## Goal

On the maintainer's TV (SE TV 1.6.0) the app asked for the M3U list again on start: when the Android keystore is late
(right after a box start), `PlaylistStore.ensureOnce` cannot decrypt `lists_enc` yet, so `savedUrl` is null and
`AppContent` opens `AddPlaylistScreen`. The existing retry (T-175, B-166) then reads the copies back a few seconds later,
but the add screen stays open and the recovered playlist is never loaded automatically. The user should land on the
home screen and get the saved playlist back without entering the M3U link or login again.

## Affected files

- `app/src/main/java/com/ipvio/stream/PlaylistStore.kt`: new state `recovering` / `startingRecovery` (start retries are
  running) and `recoveryTick` (bumped on the main thread when saved playlists were merged back); `savedUrl` reads a plain
  copy of the active address kept in step by `ensureOnce` and `persist`, so a list read on the preread thread cannot be
  missed by the first composition. The start retry is skipped before the first read only for the single pass on resume,
  so it cannot consume the retry guard before the start loop starts. No key, file name or stored format changed.
- `app/src/main/java/com/ipvio/stream/AddFlowLogic.kt`: `opensAddOnStart(savedUrl, resumeAdd, recovering)` (pure).
- `app/src/main/java/com/ipvio/stream/MainActivity.kt`: the add screen opens only for an interrupted add or without any
  saved playlist; a recovered list is loaded like a normal start.
- `app/src/main/java/com/ipvio/stream/HomeScreen.kt`: the empty home shows `SkeletonHome` while the recovery runs.
- `app/src/test/java/com/ipvio/stream/AddFlowLogicTest.kt`: test for `opensAddOnStart`.
- Docs: `CHANGELOG.md`, `docs/BEHAVIOUR-REGISTER.md` (B-224), `docs/TESTING.md` (T53), `docs/tasks/WORK_STATE.md`.

## Acceptance criteria

- With a saved playlist that cannot be decrypted yet at start, the add-playlist screen does not open; the home screen
  waits and loads the playlist automatically as soon as the copy can be read.
- The add screen still opens on a first start without any saved playlist and for an interrupted add (resume).
- If the saved copies stay unreadable after the retries, the empty home screen shows the existing notice and the
  "Add playlist" button; the add screen does not open by itself.
- Normal starts, playlist recovery on resume, and adding/removing playlists behave as before.

## Risks

- `recovering` is a Compose state written from the start thread like `unreadable` before; no new thread or storage.
- If the keystore key is lost for good, the list still cannot be restored; the app now waits about a minute instead of
  showing the add screen at once, then shows the existing notice and button.
- The recovery path changes Compose state from the same coroutine that already changed `lists`; not measured on a box
  with a late keystore here.

## Validation

- JVM test `AddFlowLogicTest`: see WORK_STATE for the Gradle result.
- Device steps: B-224 (needs a box where the keystore is late after boot; not possible on a normal box). Not device
  tested here.

## Status

Implemented; Gradle test result recorded in `docs/tasks/WORK_STATE.md`. Prepared as release 1.6.1 (versionCode 25).
