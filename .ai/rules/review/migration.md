# Review dimension: migration

Owned by the maintainer; agents never edit it. Read by `review-migration` for every change it is put on, and by the
implementer. Each rule says what is true of the code; its "Check:" line is what to look for in a diff. A blocking
finding cites a rule (`plugins/autopilot/rules/review/_common.md`).

This product has no database today; the profile puts this reviewer on the panel for a migration file or an entity
annotation, which this product does not have.

- **MIG-01 A change that adds a database adds it through an item that asks for it, with its migrations versioned.**
  Check: a datasource, a JPA entity or a migration file in the diff.

## Calibration

Added only by `/autopilot:apply-audit` from accepted audit recommendations. Empty until the first audit.
