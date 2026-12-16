# T-222 – Style "Cinema" (optional style D of the issue #300 plan)

## Goal

Add the optional Cinema style from `docs/design/issue-300-themes-plan.md` (D1: "D Cinema optional") as a fourth entry of
the Style tab. It is a data row over existing settings plus the existing treatments, so it adds no new rendering path:
near-black Midnight ground so pictures stand out, menu with labels (easier to read from the sofa), slower banner
(every 15 s), wide scene preview on highlight. The colour theme stays the user's choice.

## Affected files

- `app/src/main/java/com/ipvio/stream/StyleLogic.kt`: `CINEMA = 3` appended at the end (stored value 3), `BG_MIDNIGHT = 1`,
  `STYLES` row `Style(CINEMA, Values(bg = BG_MIDNIGHT, menuLabels = true, heroSec = 15, previewStyle = 1), neutralTiles = false)`.
- `app/src/main/java/com/ipvio/stream/SettingsHub.kt`: style name "Kino" and description added to `STYLE_NAMES` / `STYLE_DESCRIPTIONS`.
- `app/src/main/java/com/ipvio/stream/DictT212.kt`: two rows ("Kino" and its description) in the main block and in all seven columns.
- Tests: `StyleLogicTest.kt` (id list, Cinema values, Midnight index, change list), `DictT212Test.kt` (four styles, 14 keys, English label "Cinema").
- Docs: `CHANGELOG.md`, `docs/DESIGN.md` (2.6 table and status), `docs/FEATURES.md`, `docs/SETTINGS.md`,
  `docs/BEHAVIOUR-REGISTER.md` (B-221, B-209 amended), `docs/TESTING.md` (T50), `docs/tasks/WORK_STATE.md`, `docs/tasks/TRANSLATION-QUEUE.md`.

## Acceptance criteria

- The Style tab shows four cards in one row: IPVIO, Minimal, Modern dark, Cinema. Highlighting Cinema previews the Midnight
  background and the left menu, shows its description and the change list; nothing is written before OK.
- OK applies background Midnight, menu on the left with labels, big preview home, banner every 15 s, trailer on, cover cards,
  wide scene preview, own-hue quick tiles; the colour theme is unchanged. Toast "Style \"Cinema\" applied".
- Stored values 0, 1, 2 keep their meaning; missing or unknown values still fall back to IPVIO. Design reset still returns to IPVIO.
- No new preference key, no new dependency, no change to the player or IPTV core.

## Risks

- The style card row now has four cards instead of three; on small widths each card gets narrower (ThemeCard height stays 96 dp).
- Cinema is close to IPVIO by design (dark ground, labels and wide preview differ); the plan says so openly.

## Validation

- Gradle `testDebugUnitTest`: see `docs/TESTING.md` T50 (run 16 Dec 2026, all green).
- Gradle `assembleDebug`: built.
- Device steps: B-221. Not device tested.

## Status

Done, not device tested. Translations drafted by the assistant, native review open.
