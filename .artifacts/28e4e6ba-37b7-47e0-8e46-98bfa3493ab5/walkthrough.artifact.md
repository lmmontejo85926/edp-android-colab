# Walkthrough - Fixed Unresolved reference 'icons'

I have fixed the "Unresolved reference 'icons'" error by adding the missing Material Icons dependencies to the project.

## Changes Made

### Build Configuration

#### [libs.versions.toml](file:///C:/AndroidStudio/edp-android-montejo/gradle/libs.versions.toml)
- Added `androidx-compose-material-icons-core` and `androidx-compose-material-icons-extended` to the Version Catalog.

#### [app/build.gradle.kts](file:///C:/AndroidStudio/edp-android-montejo/app/build.gradle.kts)
- Included the new icon dependencies in the `:app` module.

## Verification Results

### Automated Tests
- Successfully ran `./gradlew :app:compileDebugKotlin`. The project now compiles without the "Unresolved reference 'icons'" error.

> [!NOTE]
> The icons used in `ProfileScreen.kt` (`Person`, `Send`, `Face`) are now correctly resolved through the Material Icons libraries.
