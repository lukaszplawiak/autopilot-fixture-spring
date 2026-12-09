package com.example.quotes.core;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.Test;

class DiscountTest {

    @Test
    void refusesADiscountOverAHundredPercent() {
        assertThatThrownBy(() -> new Discount(101))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("0 to 100");
        assertThatThrownBy(() -> new Discount(150))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("0 to 100");
    }

    @Test
    void refusesANegativeDiscount() {
        assertThatThrownBy(() -> new Discount(-1))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("0 to 100");
        assertThatThrownBy(() -> new Discount(-10))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("0 to 100");
    }

    @Test
    void acceptsZeroAndAHundredPercent() {
        assertThat(new Discount(0).percent()).isEqualTo(0);
        assertThat(new Discount(100).percent()).isEqualTo(100);
        assertThat(Discount.NONE.percent()).isEqualTo(0);
    }
}
