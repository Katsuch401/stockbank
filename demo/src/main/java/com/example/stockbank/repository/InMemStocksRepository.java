package com.example.stockbank.repository;

import com.example.stockbank.model.BankStock;
import org.springframework.stereotype.Repository;

import java.util.*;

@Repository
public class InMemStocksRepository {
    private final Map<String, Integer> stocks = new LinkedHashMap<>();

    public void replaceAll(List<BankStock> bankStocks) {
        stocks.clear();

        for (BankStock bankStock : bankStocks) {
            stocks.put(bankStock.stockName(), bankStock.quantity());
        }
    }

    public List<BankStock> getAll(){
        return stocks.entrySet().stream()
                .map(entry -> new BankStock(entry.getKey(), entry.getValue()))
                .toList();
    }

    public boolean exists(String name){
        return stocks.containsKey(name);
    }

    public int getQuantity(String name){
        return stocks.get(name);
    }

    public void increaseQuantity(String name){
        stocks.put(name, stocks.get(name) + 1);
    }

    public void decreaseQuantity(String name){
        stocks.put(name, stocks.get(name) - 1);
    }
}
