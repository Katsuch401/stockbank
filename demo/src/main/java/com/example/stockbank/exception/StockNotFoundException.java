package com.example.stockbank.exception;

public class StockNotFoundException extends BusinessException {
    public StockNotFoundException(String stockName) {
        super("STOCK_NOT_FOUND", "Stock not found: " + stockName);
    }
}
