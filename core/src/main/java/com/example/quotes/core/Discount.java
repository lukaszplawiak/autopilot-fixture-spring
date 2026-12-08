package com.example.quotes.core;

/**
 * A percentage taken off a quote's subtotal, as whole percent.
 */
public record Discount(int percent) {

    /** No discount. */
    public static final Discount NONE = new Discount(0);

    /** The amount this discount takes off a subtotal, rounded down to a whole cent. */
    public long amountOffCents(long subtotalCents) {
        return subtotalCents * percent / 100;
    }
}
