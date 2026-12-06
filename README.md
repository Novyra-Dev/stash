<p align="center"><img src="docs/icon.png" width="120" alt="Stash icon"></p>

# Stash

**Save code, errors, commands and secrets from any app. Offline, no account, no tracking.**

![build](https://github.com/Novyra-Dev/stash/actions/workflows/build.yml/badge.svg)
![license](https://img.shields.io/badge/license-MIT-blue)
![permissions](https://img.shields.io/badge/INTERNET%20permission-none-brightgreen)

Stash is an offline-first capture vault for programmers and creators. Share anything to it from any app, and find it again with instant full-text search.

## Features
- **Share from any app**: send text or images to Stash, add a note, and pick a board.
- **Instant search**: full-text search with highlighted matches and filters by type, date and board.
- **Auto tags**: code (with syntax highlighting), commands, URLs, errors and ideas are classified on your device with simple rules.
- **OCR**: text in screenshots is recognized on device and becomes searchable (Latin script for now).
- **Secrets**: API keys and private keys are detected and stored encrypted with AES-256-GCM and an Android Keystore key. Unlock with biometrics or screen lock. Copied secrets are cleared after 45 seconds.
- **Quick capture**: Quick Settings tiles and launcher shortcuts to type or paste, or save the clipboard in one tap.
- **Reminders**: per-item reminders that survive reboot, without extra permissions.
- **Boards and export**: group items and export a board to Markdown (secrets are never exported).
- **Encrypted backup**: password-based AES-256-GCM (PBKDF2-HMAC-SHA256, 600k iterations).
- **Themes**: Terminal dark, Light and AMOLED.

## Privacy
Stash collects nothing and shares nothing. The APK has **no INTERNET permission**, and CI fails the build if one is added. See [PRIVACY.md](PRIVACY.md) and [docs/DATA_SAFETY.md](docs/DATA_SAFETY.md).

## Install
1. Download the latest APK from [Releases](https://github.com/Novyra-Dev/stash/releases).
2. Open the file on your phone. If Android asks, allow installing from this source.
3. Open Stash and share something to it.

## Build
Open the project in Android Studio (JDK 17) and sync, or run `gradle :app:assembleDebug`.

Tests: `./gradlew test` for unit tests and `./gradlew connectedAndroidTest` for database migrations (needs a device). See [CONTRIBUTING.md](CONTRIBUTING.md) for details.

## Changelog
See [CHANGELOG.md](CHANGELOG.md).

## Contributing and security
See [CONTRIBUTING.md](CONTRIBUTING.md). Report vulnerabilities privately as described in [SECURITY.md](SECURITY.md).

## License
MIT. See [LICENSE](LICENSE).

## Secret items: threat model
- Protects data at rest (database file, backups, search index) and casual access to an unlocked phone. The Keystore key is deliberately not biometric-bound, so enrolling a new fingerprint never destroys your secrets. The prompt gates the UI.
- Does not protect against root or malware that can call the app's code while it runs.
- Converting an existing item leaves old plaintext until the database is scrubbed (FTS merge, WAL truncate and `secure_delete`, done right after conversion). Use "Save as secret" at capture time to avoid this entirely.
