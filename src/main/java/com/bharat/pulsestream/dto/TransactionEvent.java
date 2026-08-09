package com.bharat.pulsestream.dto;

import com.bharat.pulsestream.model.Transaction;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

public record TransactionEvent(
        UUID transactionId,
        String accountId,
        String merchant,
        String category,
        BigDecimal amount,
        String currency,
        String region,
        Instant createdAt
) {
    public static TransactionEvent from(Transaction t) {
        return new TransactionEvent(
                t.getId(), t.getAccountId(), t.getMerchant(), t.getCategory(),
                t.getAmount(), t.getCurrency(), t.getRegion(), t.getCreatedAt()
        );
    }
}