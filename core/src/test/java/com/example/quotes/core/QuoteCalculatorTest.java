package com.example.quotes.core;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.List;
import org.junit.jupiter.api.Test;

class QuoteCalculatorTest {

    private final QuoteCalculator calculator = new QuoteCalculator();

    @Test
    void sumsTheLines() {
        var lines = List.of(new LineItem("A-1", 2, 1_000), new LineItem("B-2", 1, 250));

        assertThat(calculator.totalCents(lines, Discount.NONE)).isEqualTo(2_250);
    }

    @Test
    void takesTheDiscountOffRoundedDownToACent() {
        var lines = List.of(new LineItem("A-1", 1, 999));

        assertThat(calculator.totalCents(lines, new Discount(10))).isEqualTo(900);
    }

    @Test
    void aFullDiscountMakesTheQuoteFree() {
        var lines = List.of(new LineItem("A-1", 2, 1_000));

        assertThat(calculator.totalCents(lines, new Discount(100))).isEqualTo(0);
    }

    @Test
    void refusesAQuoteWithNoLine() {
        assertThatThrownBy(() -> calculator.totalCents(List.of(), Discount.NONE))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("at least one line");
    }

    @Test
    void refusesALineWithoutAProduct() {
        assertThatThrownBy(() -> new LineItem(" ", 1, 100)).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void refusesALineWithNoQuantity() {
        assertThatThrownBy(() -> new LineItem("A-1", 0, 100)).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void refusesANegativePrice() {
        assertThatThrownBy(() -> new LineItem("A-1", 1, -1)).isInstanceOf(IllegalArgumentException.class);
    }
}
