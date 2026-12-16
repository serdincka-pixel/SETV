# T-224 – Rename the app to SE TV and publish it on GitHub as SETV

## Goal

The maintainer wants the app named **SE TV** and the repository published on GitHub as **SETV**
(`serdincka-pixel/SETV`). The original project is GPL-3.0 and asks modified versions to use their own name and logo,
so the rename includes the brand assets.

## Affected files

- App label: `app/build.gradle.kts` (`appLabel` = "SE TV", all build types), `res/values/strings.xml` (`app_name`),
  `settings.gradle.kts` (`rootProject.name` = "SE TV").
- All user-visible texts: every "IPVIO Stream" in `app/src/main/java` and `app/src/test/java` (including all `Dict*.kt`
  rows, so translation keys and translations stay in sync), plus "IPVIO Navy", "IPVIO Diagnose", "Kennung: IPVIO",
  "IPVIO" style and accent names. User agents now say SE TV / SETV.
- Brand assets in `app/src/main/res`: new `ic_brand_mark.png`, `ic_brand_wordmark.png`, `ic_brand_lockup.png`,
  `banner.png`, `ic_logo_fg.png`, `ic_logo_mono.png` and legacy launcher icons (webp) in the five density folders, generated
  with a small Pillow script (gradient tile with "SE" and a play triangle). Launcher XML comments updated.
- Updates: `AppUpdate.kt` URLs point to `github.com/serdincka-pixel/SETV`; `Round17Logic.pickApk` prefers `SE-TV.apk`;
  `.github/workflows/release.yml` publishes `SE-TV.apk`, is started by hand (`workflow_dispatch`) and reads the optional
  repository variable `SETV_CERT_SHA256` for the certificate guard; `build.yml` artifact names `setv-*`.
- `README.md`: SE TV title, fork note crediting IPVIO Stream, SE TV quick start instead of the upstream Downloader code,
  SETV links, certificate section updated, original project's donation links kept under attribution; license keeps the
  original copyright and adds the SE TV modifications.
- Docs: `CHANGELOG.md`, `docs/DESIGN.md`, `docs/FEATURES.md`, `docs/SETTINGS.md`, `docs/TESTING.md` (T52),
  `docs/BEHAVIOUR-REGISTER.md` (B-223 and marker lines), `docs/tasks/WORK_STATE.md`.

## Not changed on purpose

- Package/namespace `com.ipvio.stream` and internal class/preference/backup keys (user data and tests depend on them).
- Trakt OAuth callback `https://emrodev.github.io/IPVIO-Stream/trakt-callback/` (registered for the original Trakt app;
  changing it needs a new Trakt application).
- Internal log tags and the trailer WebView message protocol (`IPVIO_TRAILER_*`), the measurement env var `IPVIO_MEASURE`.
- `LICENSE` and `THIRD_PARTY_NOTICES.md` (GPL attribution stays).

## Acceptance criteria

- Launcher shows "SE TV" with the new SE TV icon; sidebar/loading/TV banner show the new SE TV mark and wordmark.
- Visible texts and translations use "SE TV"; no user-visible "IPVIO Stream" remains in the app code.
- In-app update check uses `serdincka-pixel/SETV`; release workflow creates `SE-TV.apk` + `update.json`.
- Tests compile and pass; build produces a debug APK.
- A public GitHub repository `serdincka-pixel/SETV` exists with the code on `main`; `origin` points to it and the original
  repository is kept as `upstream`.

## Risks

- Changing text keys in `Dict*.kt` is safe because key and translations were replaced together; any future upstream merge
  will conflict in those files.
- Existing IPVIO Stream installs cannot be updated in place by a SE TV APK signed with another key (same package name,
  different certificate); users install SE TV after removing IPVIO Stream. The in-app update feed of the upstream project
  is no longer used.
- Release workflow secrets (`ANDROID_KEYSTORE_*`, `TRAKT_CLIENT_ID`, Google IDs) and `SETV_CERT_SHA256` must be configured
  in the SETV repository before the first manual release.

## Validation

- Gradle `testDebugUnitTest` and `assembleDebug`: see WORK_STATE.
- Behaviour register markers, ui-check, protected-check: see WORK_STATE.
- Device test: not done. The GitHub push is done by the assistant on the maintainer's request.

## Status

Done; pushed to `serdincka-pixel/SETV` (public).
