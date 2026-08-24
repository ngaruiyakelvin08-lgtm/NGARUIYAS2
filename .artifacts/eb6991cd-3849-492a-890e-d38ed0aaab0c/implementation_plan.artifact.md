# Fix Unresolved Reference 'MyJourney'

The build is failing because `Routes.MyJourney` is referenced in `HomeScreen.kt` but is not defined in the `Routes` sealed class. Additionally, the corresponding screen `MyJourneyScreen` is not registered in `AppNavHost`.

## Proposed Changes

### Navigation

#### [MODIFY] [Routes.kt](file:///home/user/AndroidStudioProjects/NGARUIYAS2/app/src/main/java/com/navigation/Routes.kt)
- Add `data object MyJourney : Routes("my_journey")` to the `Routes` sealed class.

#### [MODIFY] [AppNavHost.kt](file:///home/user/AndroidStudioProjects/NGARUIYAS2/app/src/main/java/com/navigation/AppNavHost.kt)
- Import `MyJourneyScreen`.
- Add a composable entry for `Routes.MyJourney.route` that renders `MyJourneyScreen`.

## Verification Plan

### Automated Tests
- Run `./gradlew :app:compileDebugKotlin` to ensure the project compiles successfully.

### Manual Verification
- Deploy the app to a device or emulator and navigate to "My Property Journey" from the Home Screen to verify it opens the `MyJourneyScreen`.
