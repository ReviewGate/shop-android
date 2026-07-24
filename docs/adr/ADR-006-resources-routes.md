# ADR-006. Text through resources, routes through constants

## Context
Text and route string literals scattered across composables can be neither translated nor
edited centrally. Moving a route written as a string breaks navigation silently.

## Decision
- User-facing text is set through `stringResource(R.string...)` rather than as a string
  literal in a composable. The strings live in `res/values/strings.xml`.
- Navigation routes come only from the constants in `ui/navigation/Routes`.

## Consequences
Text becomes translatable and is edited in one place; a route move is fixed by the compiler.

Checked automatically: the rules `text-via-string-resources`, `routes-from-constants`.
