# Fix Android Resource Linking Error

The project fails to build because `AndroidManifest.xml` references a theme `@style/Theme.LiceoFieldKit` which is not defined in the project's resource files. Currently, `themes.xml` defines `Theme.MyApplication`.

## Proposed Changes

### [Component Name] res/values

#### [MODIFY] [themes.xml](file:///C:/AndroidStudio/edp-android-montejo/app/src/main/res/values/themes.xml)
- Rename the style `Theme.MyApplication` to `Theme.LiceoFieldKit` to match the reference in `AndroidManifest.xml`.

## Verification Plan

### Automated Tests
- Run `./gradlew :app:processDebugResources` to verify that AAPT no longer reports the missing resource error.
- Run a full build: `./gradlew assembleDebug`.

### Manual Verification
- None required for this build fix.
