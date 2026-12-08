# Review dimension: architecture (boundaries, decided patterns)

Owned by the maintainer; agents never edit it. Read by `review-architecture` for every change it is put on, and by the
implementer. Each rule says what is true of the code; its "Check:" line is what to look for in a diff. A blocking
finding cites a rule (`plugins/autopilot/rules/review/_common.md`).

The principles are `.ai/context/architecture.md`.

- **ARC-01 `core` holds the rules and no framework: no Spring, no HTTP, no persistence.** Check: an import of
  `org.springframework` or `jakarta` in `core`.
- **ARC-02 One mechanism per problem: a rule lives once, in `core`.** Check: a price, discount or validation rule
  written again in `api`.
- **ARC-03 `api` only maps requests to `core` and answers to responses.** Check: arithmetic or a business rule in a
  controller.
- **ARC-05 A change that contradicts an ADR comes with a new ADR.** Check: the diff against `.ai/decisions/`.

## Calibration

Added only by `/autopilot:apply-audit` from accepted audit recommendations. Empty until the first audit.
