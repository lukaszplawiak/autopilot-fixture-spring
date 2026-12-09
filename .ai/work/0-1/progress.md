# #0-1 A discount over 100% or below 0% gives a wrong total

Append-only. One line per step: `- [<stage> r<round>] <result>` — never rewrite an earlier line. The
autopilot reads the last `NEXT:` line to resume an interrupted run.

- [picker] picked; branch `<prefix>/<item-id>-<slug>`; base `<sha>`
- [architect] plan: <one line>; ADR: <none | NNNN (Proposed)>
- [implementer r0] commits <sha>..<sha>; <n> files; tests: <classes>
- [tests r0] PASS | FAIL (exit <code>, log `.ai/runs/<item>/tests-r0.log`)
- [review r1] general APPROVE · architecture APPROVE · security CHANGES_REQUESTED (sec-7f3a) · …
- [implementer r1] fixed sec-7f3a in <sha>
- [acceptance] ACCEPT | REJECT (AC2 missing evidence) | NEEDS_HUMAN (<reason>)
NEXT: <stage>
- [start] started by start-item.sh; branch `fix/0-1-discount-percent-range-check`; base `3bbc1a089af38893743c7c7c66a590b44a2c1b15`
NEXT: architect
- [architect] plan: compact constructor in `Discount` refuses percent outside 0..100 with IllegalArgumentException naming the range (as `LineItem` does); api production unchanged (`QuoteController.badRequest` maps it to 400 `{"error"}`); new `DiscountTest`, one case in `QuoteCalculatorTest`, two in `QuoteControllerTest`; ADR: none; modules: core, api; rules: GEN-01, GEN-24, GEN-30, ARC-02, ARC-03, SEC-20, SEC-21, DOC-10
NEXT: implementer
- [implementer r0] Discount range check in core; tests: DiscountTest, QuoteCalculatorTest, QuoteControllerTest; verify passed
- [implementer rules] GEN-01: DiscountTest, QuoteControllerTest refuses* | GEN-24: only Discount and tests changed | GEN-30: tests assert "0 to 100" | ARC-02: Discount only | ARC-03: not applicable: controller untouched | SEC-20: Discount constructor, said in handoff.md | SEC-21: message carries range and value only | DOC-10: Discount javadoc
NEXT: tests
