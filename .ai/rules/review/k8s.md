# Review dimension: k8s (build files and their supply chain)

Owned by the maintainer; agents never edit it. Read by `review-k8s` for every change it is put on, and by the
implementer. Each rule says what is true of the code; its "Check:" line is what to look for in a diff. A blocking
finding cites a rule (`plugins/autopilot/rules/review/_common.md`).

This product has no container image or manifest; the profile puts this reviewer on the panel for its build files.

- **K8S-08 A module's `pom.xml` takes its plugin and dependency versions from the parent, adding none of its own
  without the item asking.** Check: a `<version>` added in a module's `pom.xml`.
- **K8S-09 The surefire `argLine` keeps `@{argLine}` first**, or the JaCoCo agent is dropped and the coverage check
  passes on no data. Check: the root `pom.xml`'s surefire configuration.

## Calibration

Added only by `/autopilot:apply-audit` from accepted audit recommendations. Empty until the first audit.
