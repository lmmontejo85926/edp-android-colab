# Walkthrough - Fixing Resource Linking Error

I have resolved the AAPT error where `Theme.LiceoFieldKit` was not found.

## Changes Made

### Resources

#### [themes.xml](file:///C:/AndroidStudio/edp-android-montejo/app/src/main/res/values/themes.xml)
- Renamed the style `Theme.MyApplication` to `Theme.LiceoFieldKit` to align with the `android:theme` attribute in the `AndroidManifest.xml`.

## Verification Results

### Automated Tests
- Ran `./gradlew :app:processDebugResources` which completed successfully.

> [!NOTE]
> The project now correctly links resources, resolving the build failure.
