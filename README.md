# Overview

This enhancement migrates the Inventory Tracker application from a single-platform Android application written in Java to a Kotlin Multiplatform architecture using Compose Multiplatform. This migration aims to write the UI and business logic once and share it across three target deployments: Android (existing), JVM, and WASM (Web browser).

The existing app module has not been converted to Kotlin yet. I added the new shared module, and I can gradually convert screens to avoid breaking changes.

# Implications of the Migration Approach

## Changes

- The UI layer is migrating to Compose, and the XML layouts will need to be phased out and replaced with Compose Multiplatform screens.
- The shared module acts as a new Kotlin Multiplatform library that requires a new Gradle module to be added.
- The Compose compiler must be added, as it is a requirement for Kotlin to call the shared Compose UI.

## Pending Changes

- All Android activities remain unchanged for this commit.
- All JVM and Wasm screens remain to be implemented.
- The Room database, DAOs, and repos remain in the Android App module. SQLite and IndexedDB for local database storage on JVM and Wasm, respectively.

## Key Constraints

I decided to use Android Studio's Kotlin Multiplatform template to migrate the application. This changed the initial project structure and introduced an iOS folder, which I removed. However, I kept the remaining template structure to support the new multiplatform architecture.

One of the most significant changes was increasing the Target SDK from 36 to 37, which required Gradle to resynchronize the project. I also ran tests to verify that the SDK update did not introduce any issues. Additionally, the WebAssembly target is experimental and required the @OptIn(ExperimentalWasmDsl::class) annotation to build properly. Because Kotlin's experimental WebAssembly DSL APIs are not yet stable, this dependency must be considered throughout the application's development lifecycle or until a stable release becomes available.

Finally, the original project name contained spaces, which caused npm package name validation to fail during the Wasm/JS target configuration through the Node.js Gradle plugin. I replaced the spaces with hyphens to resolve the issue.

## Approach

For this migration, I introduced the new Kotlin Multiplatform architecture alongside the existing application code, with the intention of moving individual screens to shared Compose UI implementations gradually. This approach allows the application to remain buildable and runnable on Android throughout the migration while minimizing the number of changes introduced at any given time.

Each screen can be migrated individually by developing its corresponding composable in ```shared/src/commonMain/kotlin/presentation/```. Once the shared UI implementation is complete and integrated, the corresponding Android Activity can be updated to use the shared composable. After verifying that the migrated screen functions correctly, the original Activity implementation can be safely removed. This process can then be repeated for the remaining screens.

# Steps Taken
- KMP Plugin configured with Android Studio's Kotlin Multiplatform template.
- Compose Multiplatform and Compiler plugins added to support the shared module.
- Declared Android, JVM, and Wasm targets in ```shared/build.gradle.kts```
- Added shared Compose dependencies to ```shared/build.gradle.kts```
- Error Troubleshooting: Changed ```dependencyResolutionManagement``` to ```PREFER_PROJECT``` to resolve the multi build.
- Created ```androidMain```, ```jvmMain```, and ```wasmJsMain``` actual implementations (required expect/actual pattern for platform-specific implementations; see https://kotlinlang.org/docs/multiplatform/multiplatform-introduce-your-team.html#start-with-empathy for more details)
- Error Troubleshooting: Renamed project to satisfy the npm package name validation as a result of the Wasm/JS target implementation by the Node.js Gradle plugin
- Error Troubleshooting: Added ```binaries.executable() to the wasmJs target declaration. (See https://kotlinlang.org/docs/js-project-setup.html#execution-environments for more details)
- Error Troubleshooting: Bumped TargetSDK from 36 to 37 in ```app/build.gradle``` to prevent compile errors.
- Build Validation: Ran Gradle ```:shared:build``` to validate all three targets compile cleanly, tasks execute, tests pass, and result in a ``BUILD SUCCESSFUL`` message
