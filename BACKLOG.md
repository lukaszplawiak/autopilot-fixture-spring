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

**Type:** bug · **Priority:** Medium · **Status:** In progress — autopilot run 20261209-172937.
**Autopilot:** ready · **Risk:** low · **Complexity:** low · **Depends on:** none
**Touches:** core (com.example.quotes.core), api (com.example.quotes.api, test only)

**Problem.** `core`'s `Discount` takes any whole percent, and `QuoteCalculator.totalCents` subtracts what it gives:
150% makes a quote's total negative, and -10% makes it higher than its subtotal. `POST /quotes` passes the request's
`discountPercent` through unchecked, so a caller gets such a total as an answer.

**Approach.** A discount is a whole percent from 0 to 100; anything else is refused where a `Discount` is made, in
`core` (the domain's own check, `.ai/context/architecture.md`), so the API answers 400 with the reason, as it does for
a line with no quantity.

**Acceptance criteria.**

- **AC1.** In `core`, `new Discount(101)` and `new Discount(150)` throw `IllegalArgumentException` whose message gives
  the allowed range, 0 to 100 (e.g. "discount must be from 0 to 100 percent, was 150"; the range, not the exact text);
  this fails today, the constructor accepts any int.
- **AC2.** In `core`, `new Discount(-1)` and `new Discount(-10)` throw `IllegalArgumentException`.
- **AC3.** In `core`, `new Discount(0)` and `new Discount(100)` are accepted; with a 100% discount
  `QuoteCalculator.totalCents` returns 0; `Discount.NONE` still works.
- **AC4.** In `api` (`QuoteControllerTest`), `POST /quotes` with `discountPercent` 150 answers 400, and the body's
  `$.error` contains the range.
- **AC5.** In `api`, `POST /quotes` with `discountPercent` -10 answers 400, and the body's `$.error` contains the range.
- **AC6.** The existing `pricesAQuote` (10% gives 1800) and `takesTheDiscountOffRoundedDownToACent` tests still pass.

Impact: backend `core` (`Discount`), `api` tests only; no frontend; API: `POST /quotes` answers 400 instead of 200 for
a `discountPercent` outside 0 to 100, request and answer shapes unchanged; no migration (nothing is stored).

**Reproduction.**
1. Start the API (`./mvnw spring-boot:run -pl api -am`).
2. `POST /quotes` with one line (sku `A-1`, quantity 1, unitPriceCents 1000) and `discountPercent` 150.
3. Repeat with `discountPercent` -10.

Expected: both answer 400 with an `error` that gives the range, a discount being a whole percent from 0 to 100.
Evidence: today the first answers 200 with `totalCents` -500, the second 200 with `totalCents` 1100 (placeholder sku
and amounts, no customer's data; from reading the code, see the Ready check).

**Owner's check.** Run `./mvnw spring-boot:run -pl api -am`, then `POST /quotes` with
`{"lines":[{"sku":"A-1","quantity":1,"unitPriceCents":1000}],"discountPercent":150}`: 400 and a JSON body
`{"error": "..."}` that names the discount's range. With `discountPercent` 100: 200 and `totalCents` 0. With 10: 200
and `totalCents` 900.

**Ready check.** `/autopilot:ready #0-1`, 2026-12-09. The checker: `ready.md` points 2–6 held (no open decision, no
irreversible step, one PR, no dependency, no ADR conflict); points 1, 7–11 did not (no criteria, Risk/Complexity,
Touches, owner's check, reproduction, impact) and were drafted; no protected path is needed; recommendation: ready
once the owner confirms. Questions and answers: 0 and 100 both valid? Yes, 100% gives a free quote, total 0 (AC3).
A specific 400 message? No exact text, but it must give the allowed range (AC1, AC4, AC5). Is 200 → 400 a contract
change making Risk high? No, Risk low: no other service calls this API. README "Infrastructure Hardening",
`.ai/context/` or an ADR? No: input validation of a business rule, no security control, the rule already in
`architecture.md` "Validation". `api` production code? No change: `QuoteController.badRequest` already maps
`IllegalArgumentException` to 400 `{"error": message}`. The Approach's "as it does for a line with no quantity" is
loose: that 400 comes from Bean Validation (`@Min(1)`) with Spring's default body; the criteria rely on `badRequest`,
"with the reason", not on the same body. The Reproduction's Evidence comes from reading the code, not from a run
(arithmetic checked: 1000 − 1500 = −500, 1000 − (−100) = 1100). Owner differed from the draft only in AC1/AC4/AC5:
the message must give the range.
