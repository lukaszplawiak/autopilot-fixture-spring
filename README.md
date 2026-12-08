# autopilot-fixture-spring

A minimal Maven multi-module Spring Boot product: `POST /quotes` prices a quote (lines, a discount) in whole cents.
It exists to run the [autopilot plugin](plugins/autopilot/README.md) outside the repository it is built in
(incident-platform, backlog #0-350): every difficulty a run meets should be the plugin's or its instructions', not
this product's.

```bash
./mvnw verify                              # build, test, JaCoCo
./mvnw spring-boot:run -pl api -am         # http://localhost:8080
curl -s localhost:8080/quotes -H 'Content-Type: application/json' \
  -d '{"lines":[{"sku":"A-1","quantity":2,"unitPriceCents":1000}],"discountPercent":10}'
```

The plugin is a pinned copy (`.factory/plugin.pin`, `plugins/autopilot/bin/autopilot-vendor --check`); the autopilot's
settings are generated (`plugins/autopilot/bin/autopilot-settings --check`). See `CLAUDE.md`.
