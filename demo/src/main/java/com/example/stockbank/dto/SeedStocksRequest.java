package com.example.stockbank.dto;

import java.util.List;

public record SeedStocksRequest(
        List<StockDto> stocks
) {
}
