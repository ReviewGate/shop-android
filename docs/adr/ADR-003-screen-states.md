# ADR-003. Screen states and lists

## Context
A screen that draws the "success" case only shows an endless spinner on a network error, and emptiness with no
explanation on an empty result. `items()` without a `key` makes Compose match elements by
position: after filtering, state sticks to the wrong card.

## Decision
- Every load handles **three states**: loading, error, empty result. The error
  branch is mandatory (the screen state is modelled as a `sealed interface`).
- `items()` in a `LazyColumn`/`LazyRow` carries a `key` holding a stable element identifier.

## Consequences
The screen stays alive on failure; lists reuse their items correctly when the contents change.

Checked automatically: the rules `three-states-on-load`, `stable-list-keys`.
