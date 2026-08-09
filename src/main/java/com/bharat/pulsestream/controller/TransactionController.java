package com.bharat.pulsestream.controller;

import com.bharat.pulsestream.dto.TransactionRequest;
import com.bharat.pulsestream.dto.TransactionResponse;
import com.bharat.pulsestream.service.TransactionService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/transactions")
@RequiredArgsConstructor
public class TransactionController {

    private final TransactionService transactionService;

    @PostMapping
    public ResponseEntity<TransactionResponse> ingest(@Valid @RequestBody TransactionRequest request) {
        TransactionResponse response = transactionService.ingest(request);
        return ResponseEntity.created(URI.create("/api/v1/transactions/" + response.id()))
                .body(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<TransactionResponse> getById(@PathVariable UUID id) {
        return ResponseEntity.ok(transactionService.getById(id));
    }

    @GetMapping
    public ResponseEntity<Page<TransactionResponse>> getByAccount(
            @RequestParam String accountId,
            Pageable pageable) {
        return ResponseEntity.ok(transactionService.getByAccount(accountId, pageable));
    }

    @GetMapping("/health")
    public ResponseEntity<String> health() {
        return ResponseEntity.status(HttpStatus.OK).body("transaction-service is up");
    }
}