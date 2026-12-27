# Jetpack Compose UI Migration Plan

## Target

Move every user-facing RainGuard screen from XML layouts to Jetpack Compose.

The end state is a fully Compose-based application UI.

AndroidManifest.xml, resource definitions and other required Android
configuration files may remain XML. They are not screen-layout exceptions.

## Migration Rules

- Do not create new XML-based screen layouts.
- Migrate existing screens incrementally.
- Preserve business logic, repositories, database behavior and workers.
- Avoid rewriting unrelated application functionality.
- Keep temporary View/Compose interoperability documented.
- Remove obsolete XML layouts only after verifying that nothing references them.

## Phase 1: Application UI Inventory

Inspect all Activities, Fragments, adapters, dialogs and files under
app/src/main/res/layout.

Create an inventory showing:

- Screen name.
- Existing Activity or Fragment.
- XML layout files.
- Navigation entry points.
- Existing interactions.
- Data sources.
- Existing tests.
- Migration status.

Do not claim the inventory is complete without inspecting the source.

## Phase 2: Compose Foundation

Inspect existing Gradle and Kotlin configuration.

Determine compatible Compose versions and configure the Compose BOM.

Set up:

- Compose support.
- Material 3 theme.
- Reusable typography and color definitions.
- Reusable buttons, cards and other components.
- Navigation and screen state handling.
- Compose previews.

Avoid unnecessary dependencies.

## Phase 3: Screen-by-Screen Migration

Migrate one screen at a time.

For each screen:

1. Understand the current behavior.
2. Record the current UI appearance where possible.
3. Rebuild the screen using composable functions.
4. Preserve all existing interactions and data behavior.
5. Add Compose previews.
6. Add relevant Compose UI tests.
7. Build and test the application.
8. Verify the actual screen.
9. Record evidence before marking the screen complete.

Do not mark the entire migration complete while any screen remains unmigrated.

## Phase 4: XML Removal

After all screens are migrated:

- Search for remaining XML layout references.
- Verify no application screen inflates an obsolete layout.
- Remove only genuinely unused screen layouts and related code.
- Preserve required Android configuration and resource XML.
- Run the complete build and test suite.

## Phase 5: Final Verification

Verify:

- Application compilation.
- Debug and Release builds.
- Existing unit tests.
- Compose UI tests.
- Screen navigation.
- Button and interaction behavior.
- Accessibility semantics.
- Small-screen layout.
- App startup and memory behavior.
- Performance on a representative older Android device.

## Status

NOT STARTED.

No screen may be marked migrated without implementation and verification evidence.