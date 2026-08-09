package com.bharat.pulsestream.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;

import java.math.BigDecimal;

public record TransactionRequest(

        @NotBlank(message = "accountId is required")
        String accountId,

        @NotBlank(message = "merchant is required")
        String merchant,

        @NotBlank(message = "category is required")
        String category,

        @NotNull(message = "amount is required")
        @DecimalMin(value = "0.01", message = "amount must be greater than 0")
        BigDecimal amount,

        @NotBlank
        @Pattern(regexp = "[A-Z]{3}", message = "currency must be a 3-letter ISO code, e.g. USD")
        String currency,

        @NotBlank(message = "region is required")
        String region
) {
}