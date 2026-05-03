package com.example.stockbank.exception;

public class WalletNotFoundException extends BusinessException {
    public WalletNotFoundException(String walletId) {
        super("WALLET_NOT_FOUND", "Wallet not found: " + walletId);
    }
}
