package com.example.stockbank.service;

import com.example.stockbank.dto.StockResponse;
import com.example.stockbank.dto.WalletResponse;
import com.example.stockbank.exception.StockNotFoundException;
import com.example.stockbank.exception.WalletNotFoundException;
import com.example.stockbank.model.Holding;
import com.example.stockbank.model.Wallet;
import com.example.stockbank.repository.InMemStocksRepository;
import com.example.stockbank.repository.InMemWalletRepository;
import org.springframework.stereotype.Service;


@Service
public class WalletService {

    private final InMemWalletRepository walletRepository;
    private final InMemStocksRepository stocksRepository;

    public WalletService(InMemWalletRepository walletRepository,  InMemStocksRepository stocksRepository) {
        this.walletRepository = walletRepository;
        this.stocksRepository = stocksRepository;
    }

    public WalletResponse getWallet(String walletId) {
        return toResponse(getWalletById(walletId));
    }

    public int getStockAmountForWallet(String walletId, String stockName) {

        if (!stocksRepository.exists(stockName)){
            throw new StockNotFoundException(stockName);
        }

        Wallet wallet = getWalletById(walletId);

        return wallet.holdings().stream()
                .filter(h -> h.stockName().equals(stockName))
                .map(Holding::quantity)
                .findFirst()
                .orElse(0);
    }

    private Wallet getWalletById(String walletId) {
        return walletRepository.get(walletId)
                .orElseThrow(() -> new WalletNotFoundException(walletId));
    }

    private WalletResponse toResponse(Wallet wallet) {
        return new WalletResponse(
                wallet.getWalletId(),
                wallet.holdings()
                        .stream()
                        .map(holding -> new StockResponse(
                                holding.stockName(),
                                holding.quantity()
                        ))
                        .toList()
        );
    }
}
