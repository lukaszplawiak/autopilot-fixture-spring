# Handoff: #0-1

## Changed
- core `Discount`: compact constructor refuses a percent below 0 or above 100 with IllegalArgumentException("discount must be from 0 to 100 percent, was <n>"); javadoc states the range.
- core `DiscountTest` (new), `QuoteCalculatorTest#aFullDiscountMakesTheQuoteFree`.
- api `QuoteControllerTest#refusesADiscountOverAHundredPercent`, `#refusesANegativeDiscount`.
- api production code unchanged: `QuoteController.badRequest` maps the exception to 400 `{"error": message}`.
- `QuoteRequest.discountPercent` has no @Min/@Max on purpose: core's `Discount` constructor is the validation of that field (SEC-20, ARC-02); Bean Validation's default body has no `$.error`.

## How to verify
- `./mvnw -q verify -pl api -am` — passes.

## Deliberately out of scope
- Overflow handling in `amountOffCents`: bounded by existing exact arithmetic on the subtotal.

## Noticed, not touched
- none

## Follow-up needed

## Disputed
