package com.example.stockbank.dto;

import com.example.stockbank.model.OperationType;

public record TradeStockRequest(
        OperationType type
) {
}
