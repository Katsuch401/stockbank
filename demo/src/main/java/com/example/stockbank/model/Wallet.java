package com.example.stockbank.model;

import com.example.stockbank.exception.NoStockInWalletException;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class Wallet {
    private final String walletId;
    private final Map<String, Integer> holdings = new LinkedHashMap<>();

    public Wallet(String walletId) {
        this.walletId = walletId;
    }

    public int getQuantity(String stockName) {
        return holdings.getOrDefault(stockName, 0);
    }

    public void addStock(String stockName) {
        holdings.merge(stockName, 1, Integer::sum);
    }

    public void removeStock(String stockName) {
        int currentQuantity = getQuantity(stockName);

        if (currentQuantity <= 0) {
            throw new NoStockInWalletException(walletId, stockName);
        }

        if (currentQuantity == 1) {
            holdings.remove(stockName);
        }  else {
            holdings.put(stockName, currentQuantity - 1);
        }
    }

    public String getWalletId() {
        return walletId;
    }

    public List<Holding> holdings() {
        return holdings.entrySet()
                .stream()
                .map(entry -> new Holding(entry.getKey(), entry.getValue()))
                .toList();
    }
}
