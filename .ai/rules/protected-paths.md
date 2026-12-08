# Protected paths

What no agent of the factory writes: the owner's. The format is the plugin's
(`plugins/autopilot/rules/protected-paths-format.md`); `.factory/autopilot.json` names this file.

## Owner-only

A change to one needs the owner; an item whose `**Touches:**` names one is not autopilot work.

<!-- protected:start -->
- `.ai/rules/` — the rules every agent is judged by
- `.ai/plan/` — the execution queue the owner approves
- `.ai/audit/decisions.md` — the owner's decisions on audit recommendations
- `.claude/` — the session's settings, written by the generator
- `.github/` — CI, the checks that guard `main`
- `.factory/` — the product's configuration for the plugin
- `plugins/` — the plugin's pinned copy and the product's marketplace
- `.devcontainer/` — the sandbox the autopilot runs in
<!-- protected:end -->

## Build configuration

What every verification runs.

<!-- build-config:start -->
- `.mvn/` — the Maven wrapper's configuration
- `mvnw` — the Maven wrapper
- `mvnw.cmd` — the Maven wrapper (Windows)
<!-- build-config:end -->

## Runtime state

The autopilot's own state and git's, not repository content; the hooks protect it.

<!-- runtime:start -->
- `.git/` — the repository itself: refs, config, hooks
- `.ai/runs/LOCK` — the lock that keeps a second autopilot run away
- `.ai/runs/state.json` — the run state and the breaker's count
- `.ai/runs/ops-calls/` — one mark per factory-ops run
- `.ai/runs/isolation/` — which agent type sent a run's isolation probe
- `.ai/runs/plugin-hooks-live` — the time a hook of the plugin saw the preflight
- `.ai/STOP` — the autopilot's stop switch
<!-- runtime:end -->
