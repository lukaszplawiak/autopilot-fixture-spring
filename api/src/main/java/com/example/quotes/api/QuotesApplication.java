package com.example.quotes.api;

import com.example.quotes.core.QuoteCalculator;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class QuotesApplication {

    public static void main(String[] args) {
        SpringApplication.run(QuotesApplication.class, args);
    }

    /** core holds no Spring: the API makes its calculator a bean here. */
    @Bean
    QuoteCalculator quoteCalculator() {
        return new QuoteCalculator();
    }
}
