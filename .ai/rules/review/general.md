# Review dimension: general (correctness, tests, conventions)

Owned by the maintainer; agents never edit it. Read by `review-general` for every change it is put on, and by the
implementer. Each rule says what is true of the code; its "Check:" line is what to look for in a diff. A blocking
finding cites a rule (`plugins/autopilot/rules/review/_common.md`).

## 1. Test adequacy

- **GEN-01 Every behaviour the change adds or changes has a test that fails when it breaks.** Each new branch,
  condition, return value and error path is pinned by a test, `Class#method`. Backed by: JaCoCo's `check` (60% of a
  module's lines). Check: each behaviour of the diff against the tests, asking which one would fail without it.
- **GEN-02 A test asserts an outcome, not only that the code ran.** Check: a test with no assertion, or one that
  asserts only "no exception".
- **GEN-03 A test does not depend on the clock, the network or the order of other tests.** Check: `Thread.sleep`,
  `now()` without a fixed clock, shared mutable state between tests.

## 2. Conventions

- **GEN-20 A non-obvious decision says why, where it is made.** Check: a magic number, an unusual branch or a choice
  of two equal options without a comment.
- **GEN-23 A commit message is Conventional Commits with the module as its scope** (`fix(core): ...`). Check: the
  run's commits.
- **GEN-24 The diff does only what the item asks.** Check: an edit no acceptance criterion needs.

## 3. General correctness

- **GEN-30 The code does what each acceptance criterion says.** Check: each criterion against the diff.
- **GEN-31 Money is whole cents in a `long`, never a floating-point type, and arithmetic overflow is refused**
  (`Math.addExact`, `Math.multiplyExact`). Check: a `double` or `float` for an amount, a plain `+` or `*` on cents.

## Output notes

A manual review's report includes the behaviour → test map.

## Calibration

Added only by `/autopilot:apply-audit` from accepted audit recommendations. Empty until the first audit.
