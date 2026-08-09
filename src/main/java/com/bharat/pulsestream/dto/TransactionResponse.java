package com.bharat.pulsestream.dto;

import com.bharat.pulsestream.model.Transaction;
import com.bharat.pulsestream.model.TransactionStatus;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

public record TransactionResponse(
        UUID id,
        String accountId,
        String merchant,
        String category,
        BigDecimal amount,
        String currency,
        String region,
        TransactionStatus status,
        Instant createdAt
) {
    public static TransactionResponse from(Transaction t) {
        return new TransactionResponse(
                t.getId(), t.getAccountId(), t.getMerchant(), t.getCategory(),
                t.getAmount(), t.getCurrency(), t.getRegion(), t.getStatus(), t.getCreatedAt()
        );
    }
}