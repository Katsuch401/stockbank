package com.example.stockbank.dto;

import java.util.List;

public record WalletResponse(
        String id,
        List<StockResponse> stocks
) {}
