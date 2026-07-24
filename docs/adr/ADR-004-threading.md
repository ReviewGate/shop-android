# ADR-004. I/O stays off the main thread

## Context
A network or disk call on the main thread blocks drawing: the system shows an ANR, and the
user closes the app.

## Decision
- Network and disk operations run on `Dispatchers.IO` (`withContext(Dispatchers.IO)`)
  inside the `data` layer.
- UI state is updated from the main thread (the default for `viewModelScope`).

## Consequences
The main thread stays free to draw; no ANR comes from I/O.

Checked automatically: the rule `io-off-main-thread`.
