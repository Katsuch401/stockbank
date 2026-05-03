package com.example.stockbank.service;

import com.example.stockbank.dto.LogDto;
import com.example.stockbank.dto.LogsResponse;
import com.example.stockbank.model.Operation;
import com.example.stockbank.model.OperationStatus;
import com.example.stockbank.model.OperationType;
import com.example.stockbank.repository.InMemOperationRepository;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.UUID;

@Service
public class LogService {

    private final InMemOperationRepository inMemOperationRepository;

    public LogService(InMemOperationRepository inMemOperationRepository) {
        this.inMemOperationRepository = inMemOperationRepository;
    }

    public void LogOperation(
            OperationType type,
            String walletId,
            String stockName,
            OperationStatus status,
            String errorCode
    ){
        inMemOperationRepository.save(
                new Operation(
                        UUID.randomUUID().toString(),
                        Instant.now(),
                        type,
                        walletId,
                        stockName,
                        status,
                        errorCode
                )
        );
    }

    public LogsResponse getSuccessfulLogs() {
        return new LogsResponse(
                inMemOperationRepository.getAll().stream()
                        .filter(log -> log.status().equals(OperationStatus.SUCCESS))
                        .map(log -> new LogDto(
                                log.type(),
                                log.walletId(),
                                log.stockName()
                        ))
                        .toList()
        );
    }
}
