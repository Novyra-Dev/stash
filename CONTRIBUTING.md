# Contributing

- Open an issue before large changes.
- Build: Android Studio (JDK 17). Run `./gradlew test` before sending a PR.
- Rules that will not change: **no INTERNET permission, no analytics, no proprietary services in the core app.**
- Keep logic that can be pure Kotlin out of Android classes so it stays unit-testable.
- If you change the database, bump the version, add a migration and a `MigrationTest` case, and commit the new `app/schemas/*.json`.
