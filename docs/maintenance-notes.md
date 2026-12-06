# Maintenance notes

These notes have two kinds of item.
- Build-value items record decisions that depend on `minSdk` and other build values. Revise them each time you change `minSdk`.
- Calendar items depend on the date. Do them in the first major change of a new year.

## README badges and tech stack

`README.md` shows some build values in its badges and in `## Tech stack`.
When you change one of these values, update the README in the same change.

| Value in `gradle/libs.versions.toml` | README badge | README `## Tech stack` |
|---|---|---|
| `kotlin` | Kotlin | Kotlin |
| `compose-bom` | Compose BOM | Jetpack Compose |
| `minSdk` | API | minSdk |
| `targetSdk` | — | targetSdk |
| `gradle` | — | Gradle (major.minor) |
| `agp` | — | AGP (major.minor) |
| `java` | — | Java |

For the other README rules, see [`readme-guide.md`](readme-guide.md).

## Copyright year

`LICENSE`, line 3, has the copyright notice in the format `Copyright (c) 2023-<year> Anton Vasilev`.

- The start year is 2023. Do not change it.
- The end year is the year of the latest change to the repo.
- In the first major change of a new calendar year, set the end year to that year.
- Use a plain hyphen between the years. Do not use an en dash.

This item never expires. Do not remove it.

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

## Trust store on Android 7.0

Status: a problem while `minSdk` is 24. Android 7.1.1 (API 25) adds ISRG Root X1.

### Why it is a problem

- The Android 7.0 trust store does not contain ISRG Root X1, the Let's Encrypt root.
- A TLS connection to a host that has only a Let's Encrypt chain fails on API 24 with `CertPathValidatorException: Trust anchor for certification path not found`.
- A Google Play services update does not change the system trust store. Real Android 7.0 devices have the same problem.
- OkHttp and Coil use the system trust store, so the image stays empty. The app logs no error.

### Known hosts

- `fastly.picsum.photos` (the redirect target of `picsum.photos`): only a Let's Encrypt chain. The Comida restaurant images (`Restaurants.kt`) fail on API 24. See `docs/TBD.md`.
- `tonycode.dev` and `demos.tonycode.dev`: trusted on API 24. The Comida offer images (`Offers.kt`) load.

Before you add a new image or API host, check its chain against API 24.

### Options

1. Move the images to a host that API 24 trusts, for example `demos.tonycode.dev`.
2. Add a network security config that trusts a bundled ISRG Root X1. The app then contains a root certificate that you must maintain.

### When you can remove it

When `minSdk` is 25 or higher, remove this section and the `docs/TBD.md` item.
