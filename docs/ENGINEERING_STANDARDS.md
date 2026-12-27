# RainGuard Engineering Standards

**Status:** Authoritative product and engineering requirements.

This document replaces conflicting historical performance budgets.

## 1. Product Goal

RainGuard must be a lightweight, fast, reliable Android application that works well on older and low-end devices.

The application should prioritize:

- Fast startup and responsive interactions.
- Low memory usage.
- Low battery consumption.
- Efficient background operations.
- Minimal unnecessary network requests.
- A clean, attractive and easy-to-use interface.
- Reliability across supported Android versions.

## 2. Performance Philosophy

There are NO fixed APK-size, startup-time or RAM-size pass/fail limits at present.

Do not enforce arbitrary limits such as 3 MB, 10 MB, 30 MB,
350 ms, 1.5 seconds, 50 MB, 100 MB or 150 MB.

Instead:

- Keep the APK as small as reasonably practical.
- Avoid unnecessary dependencies and large assets.
- Optimize startup and avoid unnecessary initialization.
- Avoid memory leaks and unnecessary object allocations.
- Avoid unnecessary recompositions and expensive UI calculations.
- Minimize background work, network requests and battery usage.
- Investigate measurable performance regressions.

APK size is a reported optimization metric, not an automatic rejection condition.

## 3. Real Performance Measurements

Performance reports must contain:

- Actual device model.
- Android version and API level.
- Build variant.
- APK size and signing status.
- Startup measurement method and results.
- Memory measurement method and results.
- UI smoothness and observed dropped frames.
- Any known limitations.

Use the same reference device and measurement method when comparing builds.

The Xiaomi Mi A3 used in earlier testing may be used as a reference device when available.

Historical measurements must not be presented as measurements of a newer build.

Never invent measurements or claim a metric passed without actual evidence.

## 4. Older Device Compatibility

- Preserve the project's intended minimum Android version.
- Avoid unnecessary heavyweight dependencies.
- Keep layouts responsive to different screen sizes.
- Avoid expensive processing on the main thread.
- Handle poor network connectivity gracefully.
- Avoid unnecessary background execution.
- Avoid holding wakelocks longer than needed.
- Release resources when they are no longer required.

## 5. UI and UX Requirements

The target user interface is Jetpack Compose.

The interface must be:

- Modern and visually attractive.
- Clean and uncluttered.
- Easy to understand without instructions.
- Consistent across all screens.
- Readable on small displays.
- Accessible with appropriate text scaling and semantics.
- Responsive to different device sizes.
- Smooth without unnecessary animations.

Use a consistent design system with reusable components,
colors, typography, spacing and shapes.

Prefer lightweight Material 3 Compose components and custom
composables where appropriate.

Avoid unnecessary animation and image-loading libraries.

## 6. Architecture and Existing Functionality

UI migration must not silently break or remove:

- Room database and migrations.
- Repository and data-layer operations.
- Detection engine.
- Weather API integration.
- WorkManager tasks.
- Alarm scheduling.
- Notification behavior.
- Location and permission handling.

Keep application logic outside composable UI functions.

Use state-driven UI and a clear separation between UI,
application logic and data operations.

## 7. Dependency Rules

Every new dependency must have a clear purpose.

Before adding a dependency:

- Check whether Android or Compose already provides the functionality.
- Check compatibility with the project's Android Gradle Plugin and Kotlin versions.
- Consider its impact on APK size, memory and startup.
- Explain why it is necessary.

Use the Compose BOM to manage compatible Compose library versions.

## 8. Evidence and Completion Rules

A feature is not COMPLETE merely because code was written.

Require relevant evidence:

- Actual implementation in the repository.
- Successful compilation.
- Relevant automated tests.
- UI interaction tests where applicable.
- Screenshots or device evidence where visual behavior matters.
- Real measurements where performance is claimed.

A missing or unverified result must be labelled UNVERIFIED.

A developer's progress report is never proof of completion.

Historical checklist results are not proof that the latest build works.