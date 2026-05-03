package com.example.stockbank.controller;

import com.example.stockbank.dto.SeedStocksRequest;
import com.example.stockbank.dto.StocksResponse;
import com.example.stockbank.service.BankService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/stocks")

public class StocksController {

    private final BankService  bankService;

    public StocksController(BankService bankService) {
        this.bankService = bankService;
    }

    @GetMapping
    public ResponseEntity<StocksResponse> getStocks(){
        return ResponseEntity.ok(bankService.getStocks());
    }

    @PostMapping
    public void setStocks(@RequestBody SeedStocksRequest request){
        bankService.seedStocks(request);
    }

}
