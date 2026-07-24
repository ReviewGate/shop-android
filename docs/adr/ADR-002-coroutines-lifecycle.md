# ADR-002. Coroutines, the lifecycle and effects

## Context
`GlobalScope.launch` outlives the screen: the work carries on after it closes, touches dead
state and leaks. A ViewModel holding a `Context`/`View` keeps the Activity alive after a rotation.
A side effect in the composable body runs on every recomposition.

## Decision
- Coroutines are launched in `viewModelScope` (ViewModel) or through `LaunchedEffect` /
  `rememberCoroutineScope` (Compose). `GlobalScope` and a home-made `CoroutineScope` without
  cancellation are banned.
- A ViewModel never holds a `Context`, an `Activity` or a `View`. If a resource is needed, the value is passed in
  or `applicationContext` is taken through `AndroidViewModel`.
- Side effects (loading, subscribing, navigation, logging) belong only in
  `LaunchedEffect`/`DisposableEffect`/`SideEffect`, not in the composable body.

## Consequences
The work is cancelled with its owner; no Activity leaks; effects are not duplicated by recomposition.

Checked automatically: the rules `no-leaking-coroutine`, `viewmodel-holds-no-context`,
`side-effect-in-composable-body`.
