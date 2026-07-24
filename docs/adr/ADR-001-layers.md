# ADR-001. Layers: the network in data, screen state in a ViewModel

## Context
A Composable that goes to the network itself can be neither tested nor reused: the loading logic
is spread across the UI and runs on every recomposition.

## Decision
- Network calls live only in the `data` layer (`api/` + `*Repository`). A ViewModel or a Composable never reaches for
  the Retrofit interface directly.
- A screen receives data and actions only through a **ViewModel** (`StateFlow` + methods). A Composable
  never creates a repository or reaches into the data layer itself.

## Consequences
The screen depends on a single source of state; how the data is obtained changes without touching the UI.

Checked automatically: the rules `state-through-viewmodel`, `network-only-in-data-layer`.
