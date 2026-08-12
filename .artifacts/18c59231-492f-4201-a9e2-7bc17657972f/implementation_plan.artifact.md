# Fix Unresolved reference 'icons' in ProfileScreen.kt

The build error `Unresolved reference 'icons'` in `ProfileScreen.kt` indicates that the Jetpack Compose Material Icons library is missing from the project's dependencies. While `androidx.compose.material3` is included, it does not transitively provide the full set of icons used in the file (`Face`, `Person`, `Send`).

## Proposed Changes

### [Gradle Configuration]

#### [MODIFY] [libs.versions.toml](file:///C:/AndroidStudio/edp-android-montejo/gradle/libs.versions.toml)
Add definitions for `androidx.compose.material:material-icons-core` and `androidx.compose.material:material-icons-extended`. Since the project uses a Compose BOM, we don't need to specify versions for these.

#### [MODIFY] [build.gradle.kts](file:///C:/AndroidStudio/edp-android-montejo/app/build.gradle.kts)
Add the newly defined icon libraries to the `dependencies` block.

## Verification Plan

### Automated Tests
- Run `./gradlew :app:compileDebugKotlin` to ensure the unresolved reference is fixed.
