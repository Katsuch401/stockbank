package com.example.stockbank.exception;

public class NoStockInBankException extends BusinessException {
    public NoStockInBankException(String stockName){
        super("NO_STOCK_IN_BANK", "Bank contains no: " + stockName);
    }
}
