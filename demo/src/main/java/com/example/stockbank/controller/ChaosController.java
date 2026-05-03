package com.example.stockbank.controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/chaos")

public class ChaosController {
    @PostMapping
    public String kill(){
        return "...";
    }
}
