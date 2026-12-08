# Review dimension: docs

Owned by the maintainer; agents never edit it. Read by `review-docs` for every change it is put on, and by the
implementer. Each rule says what is true of the code; its "Check:" line is what to look for in a diff. A blocking
finding cites a rule (`plugins/autopilot/rules/review/_common.md`).

- **DOC-01 A new decision or pattern is written where its readers look:** an ADR in `.ai/decisions/`, a line in
  `.ai/context/architecture.md`. Check: a choice the diff makes that no document names.
- **DOC-02 An item the diff finishes is moved to `BACKLOG-DONE.md`.** Check: the item's section set Done and not
  moved.
- **DOC-10 No document is left saying what the diff made untrue.** Check: grep each name or claim the diff removes or
  changes in `README.md`, `CLAUDE.md` and `.ai/`.

## Calibration

Added only by `/autopilot:apply-audit` from accepted audit recommendations. Empty until the first audit.
