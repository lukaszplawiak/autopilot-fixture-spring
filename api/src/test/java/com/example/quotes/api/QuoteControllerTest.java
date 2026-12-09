package com.example.quotes.api;

import static org.hamcrest.Matchers.containsString;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

/** The application's own configuration supplies the calculator (QuotesApplication). */
@WebMvcTest(QuoteController.class)
class QuoteControllerTest {

    @Autowired
    private MockMvc mvc;

    @Test
    void pricesAQuote() throws Exception {
        mvc.perform(post("/quotes").contentType(MediaType.APPLICATION_JSON).content("""
                        {"lines": [{"sku": "A-1", "quantity": 2, "unitPriceCents": 1000}], "discountPercent": 10}
                        """))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.totalCents").value(1800));
    }

    @Test
    void refusesAQuoteWithNoLine() throws Exception {
        mvc.perform(post("/quotes").contentType(MediaType.APPLICATION_JSON).content("""
                        {"lines": [], "discountPercent": 0}
                        """))
                .andExpect(status().isBadRequest());
    }

    @Test
    void refusesADiscountOverAHundredPercent() throws Exception {
        mvc.perform(post("/quotes").contentType(MediaType.APPLICATION_JSON).content("""
                        {"lines": [{"sku": "A-1", "quantity": 1, "unitPriceCents": 1000}], "discountPercent": 150}
                        """))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.error").value(containsString("0 to 100")));
    }

    @Test
    void refusesANegativeDiscount() throws Exception {
        mvc.perform(post("/quotes").contentType(MediaType.APPLICATION_JSON).content("""
                        {"lines": [{"sku": "A-1", "quantity": 1, "unitPriceCents": 1000}], "discountPercent": -10}
                        """))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.error").value(containsString("0 to 100")));
    }

    @Test
    void refusesALineWithNoQuantity() throws Exception {
        mvc.perform(post("/quotes").contentType(MediaType.APPLICATION_JSON).content("""
                        {"lines": [{"sku": "A-1", "quantity": 0, "unitPriceCents": 1000}], "discountPercent": 0}
                        """))
                .andExpect(status().isBadRequest());
    }
}
