package com.example.stockbank.repository;

import com.example.stockbank.model.Wallet;
import org.springframework.stereotype.Repository;

import java.util.*;

@Repository
public class InMemWalletRepository {
    private final Map<String, Wallet> wallets = new LinkedHashMap<>();

    public void save(Wallet wallet) {
        wallets.put(wallet.getWalletId(), wallet);
    }

    public Wallet getOrCreate(String walletId) {
        return wallets.computeIfAbsent(walletId, Wallet::new);
    }

    public Optional<Wallet> get(String walletId) {
        return Optional.ofNullable(wallets.get(walletId));
    }
}