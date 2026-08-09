package com.bharat.pulsestream.model;

public enum TransactionStatus {
    PENDING,
    CLEARED,
    FLAGGED,   // set by the anomaly detection layer later on
    REJECTED
}