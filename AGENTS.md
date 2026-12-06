## Project

Android Jetpack Compose implementations of sample apps.
The repo has two Demo apps (Comida and mBank) and the Common modules that they share.
The `app` module is the launcher. It hosts the Demo apps.

## Writing rules

Follow ASD-STE100 (Simplified Technical English) for all text that you write.
The goal: write simple sentences that have only one meaning.

Apply these rules to:
- replies to the Human
- status and error messages
- code comments and KDoc
- Markdown docs
- commit messages and pull request text

Do not change quotes, code, identifiers or tool output.

Core rules:
- Write one idea in each sentence.
- Use at most 20 words in a sentence that gives a step. Use at most 25 words in other sentences.
- Use the active voice and the present tense.
- Use the imperative form for instructions. Example: "Run `./gradlew test`."
- Use one word for one meaning. Do not use synonyms for the same thing. Use the terms from `GLOSSARY.md`.
- Keep the articles ("the", "a"). Do not use slang, idioms or phrasal verbs.
- Technical names (Kotlin, Gradle, Compose) are allowed.
- Do not use "should" for a required action. Use "must" for a requirement. Use "can" for an option.

## Glossary

Read `GLOSSARY.md` before you write code or text. Use its terms.
The terms Layer, Layer module, Stub and Display string are important in this repo.

## Tech stack

- Kotlin, Gradle Kotlin DSL
- Jetpack Compose with Material 3
- MVIKotlin with Essenty
- Hilt (with KSP)

All libraries are in `gradle/libs.versions.toml`.

## Modules and Layers

Modules (see `settings.gradle.kts`):
- `app` is the launcher.
- `common/*` has the Common modules: `currency`, `datetime`, `designsystem`, `strings`.
- `demos/*` has the Demo apps: `comida-app` and `mbank-app`.
- `gradle/plugins` has the Convention plugins.

A Layer module applies the Convention plugin for its Layer:

| Layer | Convention plugin | Contains | Must not contain |
|---|---|---|---|
| `domain` | `convention.module-domain` | Entities, Use case interfaces, enums, constants. Pure Kotlin. | Android, Compose, MVIKotlin, networking, storage, formatting |
| `data` | `convention.module-data` | Use case implementations, data sources, DTOs, mappers, Stubs | `ui` or `presentation` types, Display strings |
| `presentation` | `convention.module-presentation` | MVIKotlin Store, Controller and View contract. All formatting into Display strings. Pure JVM. Unit tests. | Android, Compose, `data` types |
| `ui` | `convention.module-ui` | Compose screens, previews, Android resources. It shows state and sends intents. | Business logic, formatting logic, direct calls to Use cases |

Rules:
- A Layer set can have any of the four Layers. Do not add empty Layer modules.
- A Free-form module (for example `app` and `demos:comida-app`) can use its own approach.
- Dependency direction: `ui` → `presentation` → `domain`, and `data` → `domain`.
- `ui` must not depend on `data`. There are two exceptions: Stubs for Compose previews, and the Hilt module that binds `data` implementations to `domain` interfaces. Hilt modules live in the `ui` Layer module today.
- `presentation` can depend on `data` only through `testImplementation`, and only for Stubs.
- `presentation` formats values (dates, currency, numbers) into Display strings. `ui` can only do simple substitution or concatenation with them. Example: `"$count items"`.
- In `data`, `presentation` and `ui`, mark each declaration `internal` unless another module uses it. `domain` is all `public`. Apply this rule to new code. Do not change existing code only to follow it.
- Class names of Use cases end with `Usecase` (one word). Keep this spelling.

## Commands

- Run unit tests: `./gradlew test`
- Build and install the debug build: `./gradlew installDebug`
- Clear the app data of the debug build: `adb shell pm clear dev.tonycode.composed.debug`
- Uninstall the debug build: `./gradlew uninstallDebug`
- Format the code: `./gradlew ktlintFormat`

`installDebug` installs the app on all connected devices.
If several devices are connected, add `-e` (emulator) or `-d` (physical device) after `adb`.

## Lazy loading

- Before you create or amend a git commit, load `docs/commits.md`.
- Before you open or update a pull request, load `.agents/skills/pr-description/SKILL.md`.
- Before you change `minSdk`, load `docs/maintenance-notes.md`. Revise the notes in the same change.
- Before you edit `README.md`, load `docs/readme-guide.md`. Also load it before you commit a change to a Demo app that adds, changes or removes a library, the architecture or a notable feature.
