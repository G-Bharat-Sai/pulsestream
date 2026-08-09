package com.bharat.pulsestream.repository;

import com.bharat.pulsestream.model.Transaction;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.Instant;
import java.util.List;
import java.util.UUID;

public interface TransactionRepository extends JpaRepository<Transaction, UUID> {

    Page<Transaction> findByAccountId(String accountId, Pageable pageable);

    List<Transaction> findByCreatedAtBetween(Instant from, Instant to);

    List<Transaction> findByRegionAndCreatedAtBetween(String region, Instant from, Instant to);
}