package com.example.stockbank.exception;

public class NoStockInWalletException extends BusinessException {
    public NoStockInWalletException(String walletId, String stockName) {
        super("NO_STOCK_IN_WALLET", walletId + " contains no " + stockName);
    }
}
