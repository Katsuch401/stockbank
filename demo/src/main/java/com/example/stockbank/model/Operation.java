package com.example.stockbank.model;

import java.time.Instant;

public record Operation(
        String id,
        Instant timestamp,
        OperationType type,
        String walletId,
        String stockName,
        OperationStatus status,
        String errorCode
)
{}

