# Changelog

## Unreleased
- All builds use one fixed signing key (kept in GitHub secrets); CI publishes the release APK to GitHub Releases. Fix: Hilt compiler artifact name.
- Fix: the release APK built without a signing key was unsigned and failed to install ("App not installed as package appears to be invalid"). It is now always signed (fixed key if set, otherwise the debug key).
- Opening animation; Settings > Storage > "Move to SD card" (opens Android app info; works only where the phone supports it); "from Novyra" at the bottom of Settings; smaller APK (ARM only).
- Trash: deleting an item moves it to the trash (Settings > Trash). Restore it, delete it for good, or empty the trash; items are removed automatically after 30 days. Items in the trash are not included in backups. Database schema v8.
- Builds can be signed with a fixed key kept in GitHub secrets, so a new APK installs over the old one; CI also publishes the optimized release APK.
- Renamed the app to Stash (applicationId `dev.stash.app`). New license text (MIT + name condition), PRIVACY.md and Play data-safety answers.
- Removed the unfinished local-AI (LLM) feature entirely. Database schema v7 drops its tables; leftover model files and settings are deleted on first launch.
- Share: saves text + title + link together, supports several images at once (and text with images, which used to drop the text), site-name tag for embedded links, "Paste copied post text" button.
- Quick capture: Quick Settings tile and launcher shortcut; "Save clipboard" tile and shortcut.
- Home: chat-style input bar at the bottom replaces the "+" button.
- Home: tidier search bar and filters; Settings regrouped.
- Fix: missing `Intent` import in `MainActivity`.

## 0.4.1
- Reminders, encrypted backup, secret items, OCR, boards, Markdown export, detail screen, archive, themes.
- Database schema v6.

Earlier versions were internal.
