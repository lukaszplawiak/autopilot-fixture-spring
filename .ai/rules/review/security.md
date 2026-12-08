# Review dimension: security (input, secrets, dependencies)

Owned by the maintainer; agents never edit it. Read by `review-security` for every change it is put on, and by the
implementer. Each rule says what is true of the code; its "Check:" line is what to look for in a diff. A blocking
finding cites a rule (`plugins/autopilot/rules/review/_common.md`).

This product has no user, tenant or stored data: no authentication, no customer to keep apart. What there is to
guard is its input and its build.

- **SEC-20 Every value from a request is validated before it is used** (Bean Validation on the request records, the
  domain's own checks in `core`). Check: a request field reaching `core` without a constraint, or a constraint
  removed.
- **SEC-21 An error answer carries no stack trace or internal detail beyond the reason.** Check: an exception
  handler that returns `e.toString()` or a stack trace.
- **SEC-30 No secret is written into a tracked file.** Check: a key, token or password literal.
- **SEC-50 A new dependency is one the item asks for, from Maven Central, at a version with no known
  vulnerability.** Check: `pom.xml` changes.

## Calibration

Added only by `/autopilot:apply-audit` from accepted audit recommendations. Empty until the first audit.
