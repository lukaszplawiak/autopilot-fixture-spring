# Proofs: #0-1

| Criterion | Evidence | Kind |
|---|---|---|
| AC1 | `DiscountTest#refusesADiscountOverAHundredPercent` | test |
| AC2 | `DiscountTest#refusesANegativeDiscount` | test |
| AC3 | `DiscountTest#acceptsZeroAndAHundredPercent`, `QuoteCalculatorTest#aFullDiscountMakesTheQuoteFree`, `QuoteCalculatorTest#sumsTheLines` | test |
| AC4 | `QuoteControllerTest#refusesADiscountOverAHundredPercent` | test |
| AC5 | `QuoteControllerTest#refusesANegativeDiscount` | test |
| AC6 | `QuoteControllerTest#pricesAQuote`, `QuoteCalculatorTest#takesTheDiscountOffRoundedDownToACent` | test |

Test run: `./mvnw -q verify -pl api -am` — PASS; the gate's log goes to `.ai/runs/0-1/`.
