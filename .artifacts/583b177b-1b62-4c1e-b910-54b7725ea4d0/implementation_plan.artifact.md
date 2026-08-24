# Implementation Plan - Fix Navigation and Screen Errors

Fix compilation errors in `AppNavHost.kt`, `LandExplorerScreen.kt`, and `Routes.kt` while ensuring consistent navigation across the app.

## Proposed Changes

### [Navigation]

#### [MODIFY] [Routes.kt](file:///home/user/AndroidStudioProjects/NGARUIYAS2/app/src/main/java/com/navigation/Routes.kt)
- Rename `Diaspora` to `DiasporaCenter` to match the screen name and usage.
- Consolidate `Land` and `LandExplorer` into a single `LandExplorer` route.
- Remove the redundant `companion object`.

#### [MODIFY] [AppNavHost.kt](file:///home/user/AndroidStudioProjects/NGARUIYAS2/app/src/main/java/com/navigation/AppNavHost.kt)
- Remove the duplicate `LandExplorerScreen` stub at the bottom of the file.
- Fix any remaining routing mismatches.

### [Screens]

#### [MODIFY] [LandExplorerScreen.kt](file:///home/user/AndroidStudioProjects/NGARUIYAS2/app/src/main/java/com/kelvin/ngaruiyas/ui/screens/LandExplorerScreen.kt)
- Fix the syntax error where `.clickable` was incorrectly placed inside the `Text` arguments list.
- Update `Icons.Outlined.ArrowBack` to `Icons.AutoMirrored.Outlined.ArrowBack`.
- Ensure it uses `Routes.DiasporaCenter` for navigation.

#### [MODIFY] [PropertyPassportScreen.kt](file:///home/user/AndroidStudioProjects/NGARUIYAS2/app/src/main/java/com/kelvin/ngaruiyas/ui/screens/PropertyPassportScreen.kt)
- Update navigation to use `Routes.LandExplorer.route` instead of the removed `Routes.Land.route`.

## Verification Plan

### Automated Tests
- Run `./gradlew :app:assembleDebug` to ensure all compilation errors are resolved.

### Manual Verification
- Verify navigation flow:
    - `HomeScreen` -> `PropertyDetailsScreen`
    - `PropertyDetailsScreen` -> `PropertyPassportScreen`
    - `PropertyPassportScreen` -> `LandExplorerScreen`
    - `LandExplorerScreen` -> `DiasporaCenterScreen` (Final Message section)
