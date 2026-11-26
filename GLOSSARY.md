# Composed

Android Jetpack Compose implementations of sample apps. The repo holds Demo apps and the Common modules that they share.

## Language

### Structure

**Layer**:
One of four parts of a feature: `domain`, `data`, `presentation` or `ui`.
_Avoid_: tier, level, slice

**Layer module**:
A Gradle module that implements exactly one Layer. Example: `:demos:mbank-app:data`.
_Avoid_: submodule

**Layer set**:
The Layer modules of one feature or capability. They share one parent folder. Example: the four `mbank-app` modules.
_Avoid_: module group, module family

**Free-form module**:
A module that is not split into Layers. It can use its own approach. Legacy modules are Free-form modules, but a new module can be one too.
_Avoid_: flat module, unlayered module, legacy module

**Convention plugin**:
A Gradle plugin in `gradle/plugins` that configures one kind of Layer module.
_Avoid_: build plugin, base plugin

**Demo app**:
A complete sample app under `demos/`. Examples: Comida and mBank.
_Avoid_: sample, showcase

**Common module**:
A Layer module under `common/`. Demo apps share it.
_Avoid_: shared module, core module

### Code

**Entity**:
A domain object in the `domain` Layer.
_Avoid_: model, DTO

**Use case**:
One business action. The `domain` Layer declares it. The `data` Layer implements it.
_Avoid_: interactor, service

**Stub**:
Fixed data, or a Use case implementation that returns fixed data. It lives in the `data` Layer. Compose previews and unit tests use it.
_Avoid_: mock, fake, dummy

**Display string**:
Text that the `presentation` Layer prepares for the `ui` Layer to show. The `ui` Layer can only do simple substitution or concatenation with it.
_Avoid_: formatted text, label

### Working with Coding Agents

**Coding Agent**:
An AI tool that edits this repo. Examples: Claude Code and Codex.
_Avoid_: bot, assistant, AI

**Human**:
The person who talks with a Coding Agent.
_Avoid_: user (a "user" is a person who uses a Demo app)

**Context reset**:
A loss of earlier conversation for a Coding Agent. It happens at a new session or after compaction. After it, the Coding Agent knows only `AGENTS.md`, this glossary and the files.
_Avoid_: amnesia
