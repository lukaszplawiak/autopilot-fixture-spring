package com.example.quotes.core;

/**
 * A percentage taken off a quote's subtotal, as whole percent from 0 to 100.
 */
public record Discount(int percent) {

    public Discount {
        if (percent < 0 || percent > 100) {
            throw new IllegalArgumentException("discount must be from 0 to 100 percent, was " + percent);
        }
    }

    /** No discount. */
    public static final Discount NONE = new Discount(0);

    /** The amount this discount takes off a subtotal, rounded down to a whole cent. */
    public long amountOffCents(long subtotalCents) {
        return subtotalCents * percent / 100;
    }
}
