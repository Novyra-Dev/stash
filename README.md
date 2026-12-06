<p align="center"><img src="docs/icon.png" width="120" alt="Stash icon"></p>

# Stash

**Save code, errors, commands and secrets from any app. Offline, no account, no tracking.**

![build](https://github.com/OWNER/stash/actions/workflows/build.yml/badge.svg)
![license](https://img.shields.io/badge/license-MIT%20%2B%20name%20condition-blue)
![permissions](https://img.shields.io/badge/INTERNET%20permission-none-brightgreen)

Stash is an offline-first capture vault for programmers and creators. Share anything to it from any app, and find it again with instant full-text search. The APK has **no INTERNET permission** (CI fails the build if it ever does), no analytics and no sign-in.

## Data safety
**Your data stays with you.** Stash collects nothing and shares nothing: no account, no analytics, no ads, no INTERNET permission. Everything lives on your device. See [PRIVACY.md](PRIVACY.md) and the Play Store answers in [docs/DATA_SAFETY.md](docs/DATA_SAFETY.md).

## Features
- **Share target**: send text or images from any app, add a note and pick a board.
- **Instant search**: FTS4 full-text search, highlighted matches, filters by type, date and board.
- **Auto classification and tags**: code (with syntax highlighting), commands, URLs, errors, ideas. Rule-based, on device.
- **OCR**: text in screenshots is recognized on device and made searchable (Latin script only for now).
- **Secrets**: AES-256-GCM with a non-exportable Android Keystore key. Content is stored only as ciphertext, so it never reaches the search index. API keys and private keys are detected and encrypted from the first write. Unlock with biometrics or screen lock; copied secrets are cleared after 45 s.
- **A better "message yourself" than WhatsApp**: type or paste in the box at the bottom of the home screen and press send. From WhatsApp (or any app) long-press a message, choose Share, then Stash. Everything is searchable, tagged and offline.
- **Whole-post sharing**: Stash saves everything the sending app hands over: the text, the title and the link as one item, and every image (several at once) as its own item tagged with the post's link. Items with a link get the site name as a tag (e.g. `facebook.com`). Stash never opens the link, because it has no network access. Apps that share only a link (Facebook, Instagram) can't give Stash the post itself: copy the post text and tap "Paste copied post text" in the share sheet, or share a screenshot and OCR will index it.
- **Quick capture**: two Quick Settings tiles (add them from the tile editor) and launcher shortcuts: "Quick capture" opens a small sheet to type or paste, and "Save clipboard" stores the clipboard in one tap. On a locked phone the tile asks you to unlock first.
- **Boards and export**: group items, export a board to Markdown (secrets excluded).
- **Reminders**: per-item reminders (inexact alarms, no extra permission) that survive reboot.
- **Encrypted backup**: password-based AES-256-GCM (PBKDF2-HMAC-SHA256, 600k iterations).
- **Detail screen, archive, themes** (Terminal dark, Light, AMOLED), swipe to archive or delete with undo.


## Download
Grab the latest APK from [Releases](https://github.com/OWNER/stash/releases). Debug builds from every push are in the Actions artifacts.

## Build
Open in Android Studio (JDK 17) and sync, or run `gradle :app:assembleDebug`.
Tests: `./gradlew test` (unit), `./gradlew connectedAndroidTest` (Room migrations and FTS, needs a device).
CI (`.github/workflows/build.yml`) runs unit tests, builds debug and release (R8) and verifies there is no INTERNET permission.

## Notes
- Search uses FTS4 via Room (`@Fts4`): Room has no FTS5 annotation, and platform FTS5 isn't guaranteed on all API levels.
- F-Droid: no proprietary deps so far; `dependenciesInfo` is disabled. ML Kit is a proprietary dependency (F-Droid flags it as NonFreeDep). OCR sits behind the `OcrEngine` interface (`di/AppModule.kt`), so an F-Droid flavor can bind a Tesseract implementation instead. The manifest strips INTERNET/ACCESS_NETWORK_STATE in case a library tries to merge them in; verify with `aapt dump permissions app-release.apk`.
- DB schema is v7 with real migrations (tested in `MigrationTest`); schema JSONs are exported to `app/schemas`.

## Screenshots
_Coming soon._

## Contributing and security
See [CONTRIBUTING.md](CONTRIBUTING.md). Report vulnerabilities privately as described in [SECURITY.md](SECURITY.md).

## License
Open source under the Stash License: MIT plus one condition, the app must keep the name **Stash** (a fork may add a suffix such as "Stash (community build)"). See [LICENSE](LICENSE).

## Secret items: threat model
- Protects data at rest (DB file, backups, search index) and casual access to an unlocked phone. The Keystore key is deliberately not biometric-bound, so enrolling a new fingerprint never destroys your secrets; the prompt gates the UI.
- Not protected against root/malware that can call the app's own code while it runs.
- Converting an existing item leaves old plaintext only until the DB is scrubbed (FTS merge + WAL truncate + `secure_delete`, done right after conversion). Use "Save as secret" at capture time to avoid it entirely.
