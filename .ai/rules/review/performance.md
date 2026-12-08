# Review dimension: performance

Owned by the maintainer; agents never edit it. Read by `review-performance` for every change it is put on, and by the
implementer. Each rule says what is true of the code; its "Check:" line is what to look for in a diff. A blocking
finding cites a rule (`plugins/autopilot/rules/review/_common.md`).

- **PERF-01 A request's work is bounded by its input: no loop over anything but the request's own lines.** Check: a
  nested loop or a call per line that could be one pass.
- **PERF-02 No blocking call in a request thread beyond the computation itself** (this product calls nothing
  outside itself). Check: an HTTP client, a sleep or a file read in a controller or in `core`.

## Calibration

Added only by `/autopilot:apply-audit` from accepted audit recommendations. Empty until the first audit.
