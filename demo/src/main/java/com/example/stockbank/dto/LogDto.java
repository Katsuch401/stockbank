package com.example.stockbank.dto;

import com.example.stockbank.model.OperationType;

public record LogDto(
        OperationType type,
        String wallet_id,
        String stock_name
) {
}
