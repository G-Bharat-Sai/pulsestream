package com.bharat.pulsestream.service;

import com.bharat.pulsestream.dto.TransactionEvent;
import com.bharat.pulsestream.dto.TransactionRequest;
import com.bharat.pulsestream.dto.TransactionResponse;
import com.bharat.pulsestream.exception.TransactionNotFoundException;
import com.bharat.pulsestream.model.Transaction;
import com.bharat.pulsestream.model.TransactionStatus;
import com.bharat.pulsestream.repository.TransactionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class TransactionService {

    private final TransactionRepository repository;
    private final TransactionEventProducer eventProducer;

    @Transactional
    public TransactionResponse ingest(TransactionRequest request) {
        Transaction transaction = Transaction.builder()
                .accountId(request.accountId())
                .merchant(request.merchant())
                .category(request.category())
                .amount(request.amount())
                .currency(request.currency())
                .region(request.region())
                .status(TransactionStatus.PENDING)
                .build();

        Transaction saved = repository.save(transaction);

        eventProducer.publish(TransactionEvent.from(saved));

        return TransactionResponse.from(saved);
    }

    @Transactional(readOnly = true)
    public TransactionResponse getById(UUID id) {
        return repository.findById(id)
                .map(TransactionResponse::from)
                .orElseThrow(() -> new TransactionNotFoundException(id));
    }

    @Transactional(readOnly = true)
    public Page<TransactionResponse> getByAccount(String accountId, Pageable pageable) {
        return repository.findByAccountId(accountId, pageable)
                .map(TransactionResponse::from);
    }
}