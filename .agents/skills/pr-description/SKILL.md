---
name: pr-description
description: Use before you open or update a GitHub pull request. Writes the title and body from the branch diff.
user-invocable: false
metadata:
  credits:
    structure: "https://github.com/genkovich/agentic-engineering-course-public/pull/10"
    diagrams: "https://github.com/humanlayer/skills/blob/main/plugins/show-me/skills/show-me/SKILL.md"
---

Write the title and the body of the pull request (PR) for the current branch.
The source of truth is the committed diff between `origin/main` and `HEAD`.

## Steps

### 1. Collect the diff

1. Run `git fetch origin main`.
2. Run `git status --porcelain`. If the output is not empty, stop. Ask the Human to commit the changes or to continue without them.
3. Read the commits: `git log --format='%h %s%n%b' origin/main..HEAD`.
4. Read the diff: `git diff origin/main...HEAD`.
5. Find an existing PR: `gh pr view --json number,url,title,body`. If a PR exists, also follow [Update of an existing PR](#update-of-an-existing-pr).

The PR describes only the committed diff. When the Human continues with uncommitted changes, they stay out of every section and out of every check.

Done when: each changed file belongs to one scope (see [What changed](#what-changed)).

### 2. Run the automatic checks

Choose the tasks from this table. Run all of them in one `./gradlew` call.

| Changed area | Automatic checks | Manual checks (the Human) |
|---|---|---|
| Kotlin code in any module | `test ktlintCheck` | |
| `ui` Layer module, `app`, `demos:comida-app`, Android resources | `lint assembleDebug` | `installDebug`, then open each changed screen |
| Gradle files, `gradle/libs.versions.toml`, `gradle/plugins` | `test lint assembleDebug` | `installDebug`, then open each Demo app |
| `minSdk` or `targetSdk` | | Run the app on the lowest and the highest API level |
| Only Markdown, `.agents/`, `.claude/` | none | none |

When the working directory has uncommitted changes, run the checks on a clean copy of `HEAD`:

1. `git worktree add <temp-dir>/pr-check HEAD`, with `<temp-dir>` outside the repo.
2. `cp local.properties <temp-dir>/pr-check/`.
3. Run the checks in `<temp-dir>/pr-check`.
4. `git worktree remove --force <temp-dir>/pr-check`.

If a check fails, stop and show the failure to the Human. The fix belongs in this PR, so the body waits until each check passes.

Done when: each check from the table has a result.

### 3. Draft the title and the body

Use the [Template](#template) and the [Section rules](#section-rules).

### 4. Confirm with the Human

Ask all of these in one message:

- The draft of "Why". When no reason is clear, ask the open question: "Why does this PR exist?"
- The issue number for `Closes #N`. It is optional.
- The "Out of scope" items. The diff does not show them.
- The manual checks from the table: which ones the Human did, and the result.
- The screenshots, if the diff changes the UI and adds no `-before` or `-after` images.

Then complete the body with the answers.

### 5. Publish

1. Show the title and the full body to the Human.
2. Make sure that `HEAD` is on `origin`. If it is not, get the approval of the Human, then push.
3. After an explicit "yes", write the body to a temporary file.
4. If no PR exists, run `gh pr create --base main --title "<title>" --body-file <file>`.
5. If a PR exists, run `gh pr edit <number> --title "<title>" --body-file <file>`.
6. If the UI changed and the PR has no screenshots, remind the Human to add them in the GitHub web editor.

### Update of an existing PR

- Keep these parts of the current body: "Why", `Closes #N`, the "Out of scope" items and the screenshots.
- Write "What changed", "How it was checked" and "Risks and after merge" again from the new diff.
- In step 4, ask only about new items.
- In step 5, show only the changed sections.

## Template

```markdown
## Why

<the reason; the "before" evidence>

Closes #<N>

## What changed

<diagram>

- **<scope>.** <what changed and the effect>

<Not changed and Out of scope paragraph>

## How it was checked

- `./gradlew <tasks>`: <result>
- <manual check>: <result>

<"after" evidence>

## Risks and after merge

**Blast radius:** <Demo apps and Common modules>

**Door:** one-way. <reason>

- <after-merge action>

🤖 Generated with [<Agent>](<official website of the Agent>) (<Model>)
```

Leave out each `<...>` line that has no content, except **Blast radius** and the footer.

## Title

Follow the subject rules in `docs/commits.md`: the type, the scope, the `!` and the length limit. A squash merge uses the title as the commit subject.

## Section rules

### Why

- Give the problem or the need that caused the PR. The changes go in "What changed".
- Draft it from the commit bodies, the branch name and the diff. When these show no reason, ask the Human.
- Give the "before" evidence: the name of the failed test and its error line, or the `-before` screenshot.

### What changed

- **Diagram.** Read [`DIAGRAMS.md`](DIAGRAMS.md) when the diff adds, moves or removes modules, or changes module dependencies, a Compose screen tree, an MVIKotlin flow, the logic of a Use case or a Store, or library versions.
- **Bullets.** Write one bullet for each scope. The scopes are the scopes in `docs/commits.md`, plus `build` and `agents`. Start with the scope in bold. Then give 1 or 2 sentences: what changed and the effect. Keep to the high level: modules and behavior, not files.
- **Not changed and Out of scope.** Write one paragraph after the bullets. "Not changed" items are areas that a reviewer can expect in this PR, for example the same screen in the other Demo app. Draft them from the diff. "Out of scope" items come from the Human. Give a reason for each item.

### How it was checked

- List only the checks that ran. Give each check with its result.
- For an automatic check, give the exact command. For a manual check, give the action, the device and the API level.
- Give the "after" evidence: the test from "Why" now passes, or the `-after` screenshot.

### Risks and after merge

- **Blast radius** is always the first line. Name the Demo apps and the Common modules that the PR changes, directly or through a dependency. Find the dependents in the `build.gradle.kts` files. Example: `designsystem`, and through it `app`, `comida` and `mbank`.
- **Door: one-way** is only for these changes, with the reason:
  - a new application ID
  - a new signing key (`keystore/`)
  - a higher `minSdk`
  - a stored-data format that an older build cannot read
- **After-merge actions.** Examine each case below. Add an action only when the diff shows it. Each action tells what happens if nobody does it.
  1. A new Gradle task, command or `DEV.md` entry: "From now on, run `./gradlew …` to …".
  2. A new tool version after an AGP or Gradle bump: JDK, or the minimum Android Studio version.
  3. A Gradle sync, `./gradlew clean` or an IDE cache reset after a module moves, gets a new name or is removed.
  4. A new key in `local.properties` or a new environment variable.
  5. A reinstall: `uninstallDebug` after a signing change, or `adb shell pm clear` after a stored-data change.
  6. A rebase of other open branches after a large move or a full-repo `ktlintFormat`.
  7. A follow-up PR that this PR needs, with the link to its issue.

## Screenshots

- A screenshot is a `png`, `jpg`, `webp` or `gif` file that the diff adds. Pair the files by the suffixes `-before` and `-after`.
- Link each file with the SHA of `HEAD` at publish time: `https://github.com/<owner>/<repo>/blob/<sha>/<path>?raw=true`. Get `<owner>/<repo>` from `gh repo view --json nameWithOwner`.
- A SHA link stays valid after a branch deletion, a squash merge and a later removal of the file. GitHub keeps each PR head commit in `refs/pull/<N>/head`.
- Put a single `-before` file in "Why" and a single `-after` file in "How it was checked".
- Put a pair in "How it was checked" as a 2-column table. "Why" then describes the problem in words.

  ```markdown
  | Before | After |
  |---|---|
  | ![before](<url>) | ![after](<url>) |
  ```

- The screenshot folder belongs to the Human. Do not edit the content of the images. The Images step in `docs/commits.md` converts them to WebP before the commit.

## Writing

- Follow the Writing rules in `AGENTS.md`. Use the terms from `GLOSSARY.md`.
- Write densely. Give each fact one time. Write each paragraph and each bullet on one line.
- Footer: give the name of the Coding Agent that runs this skill, its official website and the Model. When the website is not known, give only the name.
