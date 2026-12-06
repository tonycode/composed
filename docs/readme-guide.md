# README guide

`README.md` tells a reviewer what each Demo app implements and which technology is behind it.
The reviewer opens the repo for the first time and does not know the code.
Each statement in the README must be true in the current code.

Use this guide for two tasks:
- [Sync the README](#sync-the-readme) after a change to a Demo app or to a build value.
- [Regenerate the README](#regenerate-the-readme) from the code.

## Shape

The README has these sections, in this order:

1. Title, then the badges in this order: Platform, Kotlin, Jetpack Compose, License, API. [`maintenance-notes.md`](maintenance-notes.md#readme-badges-and-tech-stack) maps each version to its source.
2. One sentence that describes the project.
3. `## Tech stack`: the stack that all Demo apps share.
4. `## Structure`: the module tree, one paragraph about Layers, and the list of Common modules.
5. `## Demo apps`: one `###` section for each Demo app, in the order of `app/.../DemoApps.kt`.
6. `## Running`: Android Studio and the CLI, in 2–3 lines.
7. `## License`.

Each Demo app section has this template:

```markdown
### <appName from DemoApps.kt>

<1–2 sentences: which screens the app has, and where the data comes from.>

<a href="docs/media/<Name>-showcase.webp"><img src="docs/media/<Name>-showcase.webp" /></a>

#### What's implemented?

- **<subject>** <rest of the claim>

#### Tech stack

- <library or approach> for <its job in this Demo app>

Code: [`demos/<module>`](<path to the launcher Activity>) ·
Design: <designAuthor> - [<site>](<designUrl>)
```

Each path in the README must point to a file that exists.

## Formatting

- A claim has one bold span of 1–4 words. The span is the subject of the claim. Put the subject first. Example: "**Content transitions**: a cross-fade from the skeleton to the content".
- In `## Tech stack`, technology names are bold: "**Gradle** 9.9 with **Kotlin DSL**, a version catalog and **Convention plugins**". Versions, joining words ("with", "and", "for") and general nouns ("a version catalog", "BOM") stay plain.
- A Demo app's `#### Tech stack` has no bold. A library name there is a link.
- A Gradle or SDK property name, a class name and an API name are code: `minSdk`, `LazyRow`.

## Claims in "What's implemented?"

A claim is one bullet that names one **notable feature** of the Demo app.

A notable feature shows a Human **judgement**: a decision about the architecture, the implementation approach or the tech stack. A reviewer who does not know this repo finds it valuable from the technical side. Examples: a custom component instead of a library component, a loading strategy, paging, an animation, a custom modifier.

Code that a Coding Agent generates without such a decision is not a notable feature, even when it is new. Code from before 2026 was written by hand: treat each custom feature in it as a Human decision.

A good claim:
- tells what the user sees or what the code does, and how. Example: "All cards share one shimmer, so the sweep stays in sync."
- is specific to this Demo app. A behavior of a library or a Common module is a claim only when the Demo app uses it in a specific way.
- describes code that runs in the app. Leave out a screen that the app cannot open, a TODO, and a feature that is only in a preview.
- names the data source as it is. A Stub with a delay is a "simulated backend".

Use at most two sentences in a claim.

Record the gaps (TODO, an unused module, a rule violation) in `docs/TBD.md`. The README lists only what works.

## Tech stack lists

`## Tech stack` lists the shared stack: the language, the UI toolkit, DI, the build tools, the SDK levels and the code style.

A Demo app's `#### Tech stack` lists only what the Demo app adds to the shared stack:
- the architecture approach, for example a Hilt `ViewModel` or an MVIKotlin Store
- each library that does a visible job, with a link and the job

A library that the module declares but does not use is not a tech stack item.

## Sync triggers

A trigger is a change that makes a claim or a tech stack item false, or that makes a new one.
Update the README in the same pull request as the change.

| Change | README part |
|---|---|
| Add or remove a library that does a visible job in a Demo app | The `#### Tech stack` of that Demo app |
| Change the architecture of a Demo app. Example: `ViewModel` to MVIKotlin. | `#### Tech stack` and the claims of that Demo app |
| Add, remove or change a notable feature. Examples: paging, a custom pager, a new loading state. | The claims of that Demo app |
| Move a Demo app to real network data | The description and the claims of that Demo app |
| Bump a value from the version map in [`maintenance-notes.md`](maintenance-notes.md#readme-badges-and-tech-stack) | The badges and `## Tech stack` |
| Add or remove a Demo app or a Common module | `## Structure` and `## Demo apps` |
| Move a launcher Activity or a showcase image | The paths in that Demo app section |

A bug fix, a refactor and a style change are not triggers. They do not change a claim.

These commits are a signal. Compare each of them with the table:
- a `feat` or `redesign` commit with the scope of a Demo app
- a `build` commit that adds a library to a Demo app

## Sync the README

1. Compare the change with the [Sync triggers](#sync-triggers) table. Write down each trigger that applies.
2. For each trigger, edit the README part in the table. Follow [Shape](#shape), [Formatting](#formatting) and the rules for claims and tech stack lists.
3. Check each claim and each tech stack item that the change touched against the code.

The sync is complete when each trigger from step 1 has its README edit in the same pull request.

## Regenerate the README

1. Read `gradle/libs.versions.toml`. Write the badges and `## Tech stack` from the version map in `maintenance-notes.md`.
2. Read `settings.gradle.kts`. Write `## Structure`.
3. For each Demo app, read the `build.gradle.kts` of each module. List the libraries that the code imports.
4. For each Demo app, read the `feat` and `redesign` commits: `git log --oneline -- demos/<module>`. Then read the screens and components. List the notable features, with a file path for each.
5. Remove each feature that the app cannot run: TODOs, screens without an entry point, preview-only code.
6. Write the Demo app sections. Follow [Shape](#shape) and [Formatting](#formatting).
7. Add each gap from step 5 to `docs/TBD.md`, if it is not there.

The regeneration is complete when each claim and each tech stack item has a file in the code that proves it.
