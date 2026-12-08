package com.example.quotes.core;

import java.util.List;
import java.util.Objects;

/**
 * Prices a quote: the sum of its lines, less its discount.
 */
public final class QuoteCalculator {

    /**
     * The quote's total in cents.
     *
     * @throws IllegalArgumentException when the quote has no line
     */
    public long totalCents(List<LineItem> lines, Discount discount) {
        Objects.requireNonNull(lines, "lines");
        Objects.requireNonNull(discount, "discount");
        if (lines.isEmpty()) {
            throw new IllegalArgumentException("a quote needs at least one line");
        }
        long subtotal = 0;
        for (LineItem line : lines) {
            subtotal = Math.addExact(subtotal, line.subtotalCents());
        }
        return subtotal - discount.amountOffCents(subtotal);
    }
}
