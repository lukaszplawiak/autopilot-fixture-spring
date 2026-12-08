# Architecture

The product's architectural principles: the ready-checker and the architect read them before any design
(`plugins/autopilot/README.md`, step 6).

- **Style:** a small modular monolith, two Maven modules. `core` holds the quote rules as plain Java (records, one
  calculator), with no framework; `api` is the Spring Boot application that exposes them over HTTP.
- **Money** is whole cents in a `long`; overflow is refused with `Math.*Exact`, never wrapped.
- **Validation** is twice on purpose: Bean Validation on the request records (the HTTP contract) and the domain's own
  checks in `core`'s constructors (what `core` accepts from any caller). A rule is the domain's when `core` would be
  wrong without it.
- **Rejected:** persistence (nothing is stored), a service layer between the controller and `core` (one call, no
  orchestration), floating-point money.
