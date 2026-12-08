# Backlog

Known work that is not done yet. Code, comments and commits reference items as `backlog #0-N`.

## Conventions

- **Numbering:** `0-1`, `0-2`, ... in order of creation; never reuse a number.
- **Status:** `Open` · `In progress` · `Blocked` · `Done`. A finished item leaves this file: its row and its whole
  section move to [`BACKLOG-DONE.md`](BACKLOG-DONE.md), its status set to `Done, PR #N (<date>)`.
- **Type:** `bug` · `security` · `design` · `tech-debt` · `performance` · `ci` · `docs` · `feature`; it gives an
  autopilot item's branch prefix (`.factory/autopilot.json`, `branchPrefixes`).
- **Autopilot fields** (an item without them is never picked): under the Type/Priority/Status line,
  `**Autopilot:** ready | proposed | not-ready | human-only · **Risk:** low | high · **Complexity:** low | medium | high · **Depends on:** #0-N, …`
  and, on one line, `**Touches:** <module> (<packages>), …` (`core`, `api`, or the areas `root`, `docs`, `ci`).
  `ready` is set only by the owner (`/autopilot:ready`, `plugins/autopilot/rules/ready.md`).

## Open items

| # | Title | Type | Priority | Status |
|---|---|---|---|---|
| [0-1](#0-1-a-discount-over-100-or-below-0-gives-a-wrong-total) | A discount over 100% or below 0% gives a wrong total | bug | Medium | Open |

---

### 0-1. A discount over 100% or below 0% gives a wrong total

**Type:** bug · **Priority:** Medium · **Status:** Open.

**Problem.** `core`'s `Discount` takes any whole percent, and `QuoteCalculator.totalCents` subtracts what it gives:
150% makes a quote's total negative, and -10% makes it higher than its subtotal. `POST /quotes` passes the request's
`discountPercent` through unchecked, so a caller gets such a total as an answer.

**Approach.** A discount is a whole percent from 0 to 100; anything else is refused where a `Discount` is made, in
`core` (the domain's own check, `.ai/context/architecture.md`), so the API answers 400 with the reason, as it does for
a line with no quantity.
