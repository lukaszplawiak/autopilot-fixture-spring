package com.example.quotes.core;

import java.util.Objects;

/**
 * One line of a quote: a product, how many, and the price of one, in cents (an integer, so no rounding error builds up
 * over a quote's lines).
 */
public record LineItem(String sku, int quantity, long unitPriceCents) {

    public LineItem {
        Objects.requireNonNull(sku, "sku");
        if (sku.isBlank()) {
            throw new IllegalArgumentException("sku must not be blank");
        }
        if (quantity < 1) {
            throw new IllegalArgumentException("quantity must be at least 1, was " + quantity);
        }
        if (unitPriceCents < 0) {
            throw new IllegalArgumentException("unitPriceCents must not be negative, was " + unitPriceCents);
        }
    }

    /** The line's price before any discount: quantity times the price of one. */
    public long subtotalCents() {
        return Math.multiplyExact(quantity, unitPriceCents);
    }
}
