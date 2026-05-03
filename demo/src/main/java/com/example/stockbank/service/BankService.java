package com.example.stockbank.service;

import com.example.stockbank.dto.SeedStocksRequest;
import com.example.stockbank.dto.StockDto;
import com.example.stockbank.dto.StocksResponse;
import com.example.stockbank.exception.BusinessException;
import com.example.stockbank.exception.NoStockInBankException;
import com.example.stockbank.exception.StockNotFoundException;
import com.example.stockbank.model.BankStock;
import com.example.stockbank.model.OperationStatus;
import com.example.stockbank.model.OperationType;
import com.example.stockbank.model.Wallet;
import com.example.stockbank.repository.InMemStocksRepository;
import com.example.stockbank.repository.InMemWalletRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BankService {
    private final InMemStocksRepository inMemStocksRepository;
    private final InMemWalletRepository inMemWalletRepository;
    private final LogService logService;

    public BankService(
            InMemStocksRepository inMemStocksRepository,
            InMemWalletRepository inMemWalletRepository,
            LogService logService
    ){
        this.inMemStocksRepository = inMemStocksRepository;
        this.inMemWalletRepository = inMemWalletRepository;
        this.logService = logService;
    }

    public void tradeStock(String walletId, String stockName, OperationType operationType){

        try{
            if (!inMemStocksRepository.exists(stockName)){
                throw new StockNotFoundException(stockName);
            }

            Wallet wallet = inMemWalletRepository.getOrCreate(walletId);

            switch (operationType){
                case BUY -> walletBuyStock(wallet, stockName);
                case SELL -> walletSellStock(wallet, stockName);
            }

            inMemWalletRepository.save(wallet);

            logService.LogOperation(
                    operationType,
                    walletId,
                    stockName,
                    OperationStatus.SUCCESS,
                    null
            );
        } catch (BusinessException e) {
            logService.LogOperation(
                    operationType,
                    walletId,
                    stockName,
                    OperationStatus.FAILURE,
                    e.errorCode()
            );

            throw e;
        }
    }

    public void seedStocks(SeedStocksRequest request){

        List<BankStock> stocksToSeed = request.stocks().stream()
                .map(dto -> new BankStock(dto.name(), dto.quantity()))
                .toList();

        inMemStocksRepository.replaceAll(stocksToSeed);
    }

    public StocksResponse getStocks(){
        return new StocksResponse(
                inMemStocksRepository.getAll().stream()
                        .map(stock -> new StockDto(stock.stockName(), stock.quantity()))
                        .toList()
        );
    }

    private void walletSellStock(Wallet wallet, String stockName){
        wallet.removeStock(stockName);
        increaseBankStock(stockName);
    }

    private void walletBuyStock(Wallet wallet, String stockName){
        wallet.addStock(stockName);
        decreaseBankStock(stockName);
    }

    private void decreaseBankStock(String stockName){
        if (inMemStocksRepository.getQuantity(stockName) <= 0)
            throw new NoStockInBankException(stockName);

        inMemStocksRepository.decreaseQuantity(stockName);
    }

    private void increaseBankStock(String stockName){
        inMemStocksRepository.increaseQuantity(stockName);
    }
}
