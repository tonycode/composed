## Build
- [ ] Consider `git-info` removal for Debug type, as every new commit invalidates the configuration cache

## Compatibility
- [ ] Comida restaurant images do not load on Android 7.0 (API 24). `picsum.photos` redirects to `fastly.picsum.photos`, which has only a Let's Encrypt chain (ISRG Root X1), and Android 7.0 does not trust that root. The offer images from `tonycode.dev` (redirect to `demos.tonycode.dev`) load on API 24. Each image host must have a certificate chain that API 24 trusts. Options: see "Trust store on Android 7.0" in `docs/maintenance-notes.md`.

## UI issues
- [ ] mBank: "Spent this month" shows `1 234.56` without the currency (`PLN`) on API 34 and 37. API 24 shows `PLN`. The text is probably clipped.
- [ ] mBank: the weekly card shows only the day names (`Mon Tue Wed Thu Fri`), with no chart.
- [ ] Comida: the top-right button of the main screen has no icon.
- [ ] Comida: no dark mode. The dark color scheme is commented out in `ComidaTheme.kt`.
- [ ] Comida: the Cart screen (`CartScreen.kt`) has no entry point. Only its preview shows it.

## Code
- [ ] mBank: `HomeScreen.kt` creates the `*UsecaseImpl()` classes directly. Hilt `DataModule` provides them, but no code injects them.
- [ ] mBank: `TransactionCard.kt` formats dates with `DateTimeFormatter` in the `ui` Layer. The `presentation` Layer must do this formatting.
- [ ] Unused dependencies: `material-icons-extended` in `app`, Comida and mBank `ui`; `coil-compose` and `constraintlayout-compose` in mBank `ui`. `navigation-compose` is in the version catalog, but no module uses it.
