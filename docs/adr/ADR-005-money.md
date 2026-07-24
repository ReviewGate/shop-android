# ADR-005. Money — whole cents (Long)

## Context
`0.1 + 0.2 != 0.3`. Dollars in a `Float`/`Double` on cart totals diverge from the receipt, and it is
caught in production.

## Decision
- Money is stored and passed as a whole number of cents (`Long`) at every level (DTO, model,
  screen state).
- `Float`/`Double` and arithmetic over dollars are banned for money.
- Formatting into dollars goes only through `Money.formatCents`, on output.

## Consequences
Cents add up as integers, so there are no rounding errors.

Checked automatically: the rule `money-in-minor-units`.
