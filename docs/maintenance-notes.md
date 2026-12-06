# Maintenance notes

These notes record decisions that depend on `minSdk` and other build values.
Revise them each time you change `minSdk`.

## Core library desugaring

Status: required while `minSdk` is less than 26. Today `minSdk` is 24.

### Why it is required

- The code uses `java.time`: `Instant`, `LocalDateTime`, `LocalTime`, `ZoneId`, `DateTimeFormatter`.
- Android has `java.time` only on API 26 (Android 8.0) and higher.
- On API 24 and 25 (Android 7.x), a call to `java.time` without desugaring causes `NoClassDefFoundError` at runtime.
- Core library desugaring adds the `java.time` classes from `desugar_jdk_libs` to the APK.

### Where the code uses `java.time`

- `:common:datetime:presentation`: `DatetimeFmt`.
- `:demos:mbank-app:ui`: `TransactionCard`.

No library dependency needs desugaring. The code uses no other desugared API (for example `java.util.stream` or `java.util.Optional`).

### Where it is configured

- `app/build.gradle.kts`: `isCoreLibraryDesugaringEnabled = true` and the `coreLibraryDesugaring` dependency. The `app` module desugars the bytecode of all modules in the APK, also the Pure JVM modules.
- `convention.module-ui` plugin: the same flag and dependency. Lint in a `ui` Layer module reads the flag. Without the flag, lint reports `NewApi` for each `java.time` call.

Lint does not examine Android API levels in Pure JVM modules (`domain`, `presentation`). A new desugared API in these modules gets no lint error. Add it to the list above.

### When you can remove it

Remove desugaring when both conditions are true:

1. `minSdk` is 26 or higher.
2. The code and the dependencies use no API that needs a higher API level than `minSdk`.

Then remove the flag and the dependency from `app/build.gradle.kts` and from the `convention.module-ui` plugin. Remove `desugar-jdkLibs` from `gradle/libs.versions.toml`. Remove this section.

Reference: [Java 8+ API desugaring support](https://developer.android.com/studio/write/java8-support#library-desugaring).
