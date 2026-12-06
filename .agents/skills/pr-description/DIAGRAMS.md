# Diagrams for "What changed"

A diagram lets the reviewer see the shape of the change before the bullets.
Put it at the top of "What changed".

## Rules

- Use 1 diagram. Use 2 only for a large PR.
- Show only the changed part and the context around it that a reviewer needs.
- Use a diagram only when it shows something that the bullets do not. Formatting, renames, small fixes and changes in one file get no diagram.

## Choose the kind

| Change | Diagram |
|---|---|
| New, moved or removed modules or Layer modules | `diff` of a file tree |
| New or removed dependencies between modules or Layers | Mermaid `flowchart` with the changed edges |
| A new structure of a Compose screen | `diff` of a Compose tree |
| A new MVIKotlin flow (Intent → Store → Use case → State) | Mermaid `sequenceDiagram` |
| New logic in a Use case or in a Store reducer | `diff` of pseudocode |
| Library or tool versions | Table: library, old version, new version |

## Examples

File tree:

```diff
 common/
 ├── currency/
+├── datetime/
+│   ├── domain/
+│   └── presentation/
 └── designsystem/
```

Module dependencies (dotted edge: removed):

```mermaid
flowchart LR
    mbankUi[":demos:mbank-app:ui"] --> dt[":common:datetime:presentation"]
    mbankPres[":demos:mbank-app:presentation"] --> dt
    mbankPres -.-> strings[":common:strings:presentation"]
```

Compose tree:

```diff
 HomeScreen
   TopBar
   BalanceCard
+    CurrencyBadge
   TransactionList
-    TransactionRow
+    TransactionGroup
+      TransactionRow
```

MVIKotlin flow:

```mermaid
sequenceDiagram
    participant View
    participant Store
    participant Usecase as GetTransactionsUsecase
    View->>Store: Intent.Refresh
    Store->>Usecase: invoke()
    Usecase-->>Store: List<Transaction>
    Store-->>View: State(items, isLoading = false)
```

Pseudocode:

```diff
 on(Intent.Refresh)
+  if isLoading
+    return
   set isLoading
   load transactions
```

Versions:

| Library | Old | New |
|---|---|---|
| AGP | 9.5.1 | 9.5.2 |
| Gradle | 9.9.1 | 9.9.2 |
