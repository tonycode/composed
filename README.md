# composed

[![Platform](https://img.shields.io/badge/platform-Android-brightgreen.svg?logo=android&style=flat)](https://developer.android.com)
[![Kotlin](https://img.shields.io/badge/Kotlin-v2.4.21-blueviolet?logo=kotlin)](https://kotlinlang.org/)
[![Jetpack Compose](https://img.shields.io/badge/Compose%20BOM-2026.11.01-4285F4?logo=jetpackcompose)](https://developer.android.com/develop/ui/compose/bom/bom-mapping)
[![License](https://img.shields.io/badge/License-MIT-blue.svg)](LICENSE)
[![API](https://img.shields.io/badge/API-24%2B-blue.svg?style=flat)](https://apilevels.com)

Android Jetpack Compose implementations of various demo apps.


## Tech stack

- **Kotlin** 2.4.21, **Coroutines**
- **Jetpack Compose** (BOM 2026.11.01) with **Material 3**
- **Hilt** with **KSP**
- **Gradle** 9.9 with **Kotlin DSL**, a version catalog and **Convention plugins**
- **AGP** 9.5, **Java** 17
- `minSdk` 24, `targetSdk` 37
- **ktlint**


## Structure

```shell
- app/            # the launcher: a list of the Demo apps
- common/*        # Common modules that the Demo apps share
- demos/*         # the Demo apps
- gradle/plugins/ # Convention plugins, one for each Layer
```

A Layer module contains one Layer: `domain`, `data`, `presentation` or `ui`. Each Layer has its own Convention plugin. See [`AGENTS.md`](https://github.com/tonycode/composed/blob/main/AGENTS.md#modules-and-layers) for the dependency rules.

Each Demo app is a separate Activity. The `app` launcher starts it with an explicit Intent.

Common modules:
- `designsystem`: the `Skeleton` placeholder, the grouping of cards into joined groups, and multipreview annotations
- `currency`: amount formatting
- `datetime`: date formatting with "today" and "yesterday"
- Unit tests (JUnit 4, Truth) for the formatters and the card grouping


## Demo apps

### Comida - Food Delivery App

The main screen of a food delivery app: categories, special offers and restaurants. The data comes from a simulated backend (Stub repositories with a delay). The images load from the network.

<a href="docs/media/Comida-showcase.webp"><img src="docs/media/Comida-showcase.webp" /></a>

#### What's implemented?

- **Custom floating bottom navigation bar** with a selection indicator and a badge counter (capped at "99+")
- **Custom top app bar** with a delivery-address selector
- **Shimmer skeleton placeholders** for each section while its data loads. All cards share one shimmer, so the sweep stays in sync.
- **Content transitions**: a cross-fade from the skeleton to the content, and a fade-in for each list item
- **Image placeholders** and a cross-fade while Coil loads remote images
- **Custom blurred-shadow modifier** (`BlurMaskFilter`). It draws no shadow below API 28.
- **Horizontal carousels** (`LazyRow`) for categories, offers and restaurants. Scrolling is off while a carousel loads.
- **Compose previews** for each component in the loading state and the data state

#### Tech stack

- Hilt `ViewModel` with Compose `State`
- [Coil 3](https://coil-kt.github.io/coil/) (OkHttp) for remote images
- [compose-shimmer](https://github.com/valentinilk/compose-shimmer) for skeleton placeholders

Code: [`demos/comida-app`](demos/comida-app/src/main/kotlin/dev/tonycode/composed/comida/ui/ComidaAppActivity.kt) ·
Design: Ola Hamdy - [dribbble](https://dribbble.com/shots/23157137-Comida-Food-Delivery-App-UI-Kit)

### mBank - Redesigned App

The home screen of a banking app: a greeting, the balance, the monthly spending and the recent transactions. The data comes from a simulated backend (Stub Use cases with a delay).

<a href="docs/media/mBank-showcase.webp"><img src="docs/media/mBank-showcase.webp" /></a>

#### What's implemented?

- **Layer set**: `domain`, `data`, `presentation`, `ui`, with one Convention plugin for each Layer
- **MVIKotlin Store**. The Store stays alive across configuration changes (Essenty `InstanceKeeper`).
- **Staged loading**. First the profile loads. Then the summary, the stats and the transactions load in parallel. Each widget appears when its data arrives. A failure in one job does not stop the other jobs.
- **Shimmer skeleton** for each widget while its data loads. The skeleton size comes from the line height of the text that it replaces.
- **Grouped transaction cards**: transactions from the same day join into one card group. The grouping algorithm is in a Common module and has unit tests.
- **Custom bottom navigation bar** with a cross-fade pill indicator. The bar is drawn behind the system navigation bar.
- **Custom top app bar** with a cross-fade to the greeting
- **Custom design system** without `MaterialTheme`: its own color scheme (light and dark) and typography
- **Currency and date formatting** in the `presentation` Layer, with relative dates ("today", "yesterday")
- **Light and dark previews** for each loading state

#### Tech stack

- [MVIKotlin](https://github.com/arkivanov/MVIKotlin) with [Essenty](https://github.com/arkivanov/Essenty) for the Store and its lifecycle
- [compose-shimmer](https://github.com/valentinilk/compose-shimmer) for skeleton placeholders

Code: [`demos/mbank-app`](demos/mbank-app/ui/src/main/kotlin/dev/tonycode/composed/mbank/ui/MbankAppActivity.kt) ·
Design: DarkPlayer - [figma](https://www.figma.com/community/file/1189539388777252188)


## Running

- Android Studio: run the `app` configuration.
- CLI: `./gradlew installDebug`.

The launcher shows a list of the Demo apps. Tap a card to open a Demo app. See [`DEV.md`](DEV.md) for more Gradle tasks.


## License

[MIT](LICENSE)
