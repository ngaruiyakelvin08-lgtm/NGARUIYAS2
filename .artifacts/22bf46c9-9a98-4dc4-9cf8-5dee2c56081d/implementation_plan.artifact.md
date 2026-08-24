# Implementation Plan - Fix Build and Catalog Errors

The project build is failing due to invalid TOML syntax in `gradle/libs.versions.toml`. Specifically, multi-line inline tables (using `{ ... }` over multiple lines) are not supported by the Gradle version catalog parser. This failure causes errors in `app/build.gradle.kts` as the `libs` object cannot be correctly generated.

## Proposed Changes

### Version Catalog

#### [MODIFY] [libs.versions.toml](file:///home/user/AndroidStudioProjects/NGARUIYAS2/gradle/libs.versions.toml)
- Convert all multi-line inline tables to single-line format. This includes `libraries` like `androidx-core-ktx`, `androidx-lifecycle-runtime-ktx`, `androidx-activity-compose`, `androidx-compose-bom`, `androidx-ui`, `firebase-bom`, etc., and the `google-gms-google-services` plugin.

### App Build Configuration

#### [MODIFY] [app/build.gradle.kts](file:///home/user/AndroidStudioProjects/NGARUIYAS2/app/build.gradle.kts)
- Review and ensure all `libs` references are consistent with the fixed `libs.versions.toml`.
- Remove redundant `libs.androidx.ui` if it conflicts with `libs.androidx.compose.ui` (both point to the same artifact but one uses BoM while the other overrides it).

## Verification Plan

### Automated Tests
- Run `gradle_sync` to verify that the version catalog is now valid and the project structure is correctly recognized.
- Run `./gradlew :app:assembleDebug` (via `gradle_build`) to ensure the app builds successfully.

### Manual Verification
- None required as these are build-system fixes.
