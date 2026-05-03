package com.example.stockbank.controller;

import com.example.stockbank.dto.TradeStockRequest;
import com.example.stockbank.dto.WalletResponse;
import com.example.stockbank.service.BankService;
import com.example.stockbank.service.WalletService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/wallets")

public class WalletsController {

    private final WalletService walletService;
    private final BankService bankService;

    public WalletsController(WalletService walletService,  BankService bankService) {
        this.walletService = walletService;
        this.bankService = bankService;
    }

    @GetMapping("/{wallet_id}")
    public ResponseEntity<WalletResponse> getWallet(@PathVariable String wallet_id) {
        return ResponseEntity.ok(walletService.getWallet(wallet_id));
    }
    @GetMapping("/{wallet_id}/stocks/{stock_name}")
    public Integer getStock(@PathVariable String wallet_id, @PathVariable String stock_name) {
        return walletService.getStockAmountForWallet(wallet_id, stock_name);
    }
    @PostMapping("/{wallet_id}/stocks/{stock_name}")
    public void modifyWallet(@PathVariable String wallet_id, @PathVariable String stock_name, @RequestBody TradeStockRequest request) {
        bankService.tradeStock(wallet_id, stock_name, request.type());
    }
}