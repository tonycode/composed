# Commits

These rules apply to each commit in this repo. If a commit skill gives different rules, this doc wins.

## Before you commit

1. If Kotlin or Gradle files changed, run `./gradlew ktlintFormat`.
2. If Kotlin or Gradle files changed, run `./gradlew test`. All tests must pass.
3. Put one logical change in each commit.
4. If the commit adds images, follow [Images](#images).

## Images

The Git history keeps each committed image forever. Keep the images small.

1. List the new images: `git diff --cached --name-only --diff-filter=AR -- '*.png' '*.jpg' '*.jpeg' '*.gif'`.
2. Make a plan with one line for each image:
   - A screenshot for a PR or an issue: convert to WebP, `cwebp -q 65 <in> -o <out>.webp`.
   - An image in `docs/media/`: convert to WebP, `cwebp -q 80 <in> -o <out>.webp`.
   - An animation (GIF), for example a showcase of an animation: convert to animated WebP, `gif2webp -lossy -q 65 <in>.gif -o <out>.webp`.
   - An image that must keep the exact pixels: convert to lossless WebP, `cwebp -lossless <in> -o <out>.webp`.
   - An Android resource in `res/`, or a file that a tool makes in a fixed format: keep it as it is.
3. Show the plan to the Human: the file, the action, the size before and after, and the reason. Stop, and ask for approval.
4. The Human can approve the plan, change it, or keep any file as it is.
5. After the approval, convert the files, update the references to them (Markdown links, code), and stage the result.

## Message shape

```
type(scope)!: summary

body

BREAKING CHANGE: what breaks and what to do

Co-Authored-By: Agent (Model) <email>
```

Only `type` and `summary` are required. Use `(scope)`, `!`, the body and the footers only when the rules below require them.

## Subject

- Use the imperative mood: "add", "fix", "remove".
- Write the first letter after the colon in lowercase. Keep the case of identifiers and proper nouns: `add AGENTS.md`, `bump AGP`.
- Do not end the subject with a period.
- Aim for 50 characters or fewer. The hard cap is 72 characters, because GitHub cuts the subject at 72 characters.

## Types

| Type | Use for |
|---|---|
| `feat` | A new feature, or the commit that turns ON the feature flag of a `wip` feature |
| `wip` | A piece of an unfinished feature. The app still builds. If you can, hide the unfinished part behind a feature flag that is OFF |
| `fix` | A bug fix |
| `redesign` | A visual (UI) change that does not add a feature and does not fix a bug |
| `refactor` | A code change that does not add a feature and does not fix a bug |
| `perf` | A performance improvement |
| `style` | Code formatting only: white space, line wraps, import order. The built app is identical |
| `tests` | Unit tests and UI tests |
| `agents` | Files that Coding Agents load as instructions: `AGENTS.md`, `CLAUDE.md`, `GLOSSARY.md`, `docs/commits.md`, `.agents/`, `.claude/` |
| `docs` | Docs for humans: `README.md`, `CONTRIBUTING.md`, `DEV.md`, images and GIFs in `docs/media/`, comments and KDoc |
| `chore` | Housekeeping that changes no behavior: ignore files, renames |
| `build` | The build system, Gradle files, the Convention plugins and dependencies |
| `ci` | CI configuration files and scripts |
| `revert` | A commit that reverts an earlier commit |

## Scopes

The scope is the name of one Demo app or one Common module:
`app`, `comida`, `mbank`, `currency`, `datetime`, `designsystem`, `strings`, `plugins`.

If the change touches more than one of them, do not use a scope.

## Breaking changes

Add `!` before the colon when the change does one of these:
- raises `minSdk`
- removes a Demo app or a screen
- changes the application ID or the signing

With `!`, a `BREAKING CHANGE:` footer is required. Put it in its own paragraph, before the trailers.

## Body

Add a body only for one of these:
- a reason that the diff does not show
- a breaking change
- a revert: give the hash of the reverted commit and the reason

Body rules:
- Follow the Writing rules in `AGENTS.md`.
- Write densely. Give each fact one time. Do not describe what the diff already shows.
- Bullet fragments can omit articles: `- bump Hilt to 2.60.1`. Full sentences keep their articles.
- Do not wrap lines. Write each paragraph and each bullet on one line. Only the subject has a length limit.
- Use `-` for bullets.

## Trailers

Put the trailers in the last paragraph, in this order:

1. `Co-Authored-By:` is for each Agent and Model that put code or text into the diff.
2. `Planned-By:` is for the Agent and Model that planned the change. Add it only if no `Co-Authored-By:` trailer has that Agent and Model.
3. `Reviewed-By:` is for the Agent and Model that reviewed the change. Add it only if no `Co-Authored-By:` trailer has that Agent and Model.

The value is always `Agent (Model) <email>`:
- `Agent` is the Coding Agent, for example `Claude Code`.
- `Model` is the Model that did the work, for example `Claude Opus 5.5`.
- `email` is the noreply address that the vendor of the Agent uses by default. Do not make up an email address.

Example: Opus planned and reviewed a change, and Sonnet wrote the code.

```
Co-Authored-By: Claude Code (Claude Sonnet 5.5) <noreply@anthropic.com>
Planned-By: Claude Code (Claude Opus 5.5) <noreply@anthropic.com>
Reviewed-By: Claude Code (Claude Opus 5.5) <noreply@anthropic.com>
```

Put AI attribution only in these trailers.

## Examples

```
build: bump Kotlin, AGP, Hilt, Compose
```

```
fix(mbank): correct typo in "mbank_home" value
```

```
build!: bump Gradle, AGP, Kotlin, targetSdk to 37

- Gradle 9.9.2, AGP 9.5.2 with built-in Kotlin, Kotlin 2.4.21
- compileSdk 37.2, targetSdk 37

BREAKING CHANGE: minSdk goes from 21 to 24. Android 5.x and 6.x are not supported. AndroidX requires this minimum.

Co-Authored-By: Claude Code (Claude Sonnet 5.5) <noreply@anthropic.com>
```

## Corrections from the Human

When the Human corrects a commit message, find the rule that the correction implies.
Add or change that rule in this doc, in an `agents:` commit.

## References

- [Conventional Commits 1.0.0](https://www.conventionalcommits.org/en/v1.0.0/)
- [Angular commit message guidelines](https://github.com/angular/angular/blob/22b96b9/CONTRIBUTING.md#-commit-message-guidelines)
