package com.example.quotes.api;

import com.example.quotes.core.Discount;
import com.example.quotes.core.LineItem;
import com.example.quotes.core.QuoteCalculator;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

/**
 * {@code POST /quotes}: the total of a quote. Stateless: nothing is stored.
 */
@RestController
public class QuoteController {

    private final QuoteCalculator calculator;

    public QuoteController(QuoteCalculator calculator) {
        this.calculator = calculator;
    }

    public record LineRequest(@NotBlank String sku, @Min(1) int quantity, @Min(0) long unitPriceCents) {
    }

    public record QuoteRequest(@NotEmpty List<@Valid LineRequest> lines, int discountPercent) {
    }

    public record QuoteResponse(long totalCents) {
    }

    public record ErrorResponse(String error) {
    }

    @PostMapping("/quotes")
    public QuoteResponse quote(@Valid @RequestBody QuoteRequest request) {
        List<LineItem> lines = request.lines().stream()
                .map(line -> new LineItem(line.sku(), line.quantity(), line.unitPriceCents()))
                .toList();
        return new QuoteResponse(calculator.totalCents(lines, new Discount(request.discountPercent())));
    }

    @ExceptionHandler(IllegalArgumentException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public ErrorResponse badRequest(IllegalArgumentException e) {
        return new ErrorResponse(e.getMessage());
    }
}
