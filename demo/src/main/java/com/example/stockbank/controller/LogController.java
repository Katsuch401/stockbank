package com.example.stockbank.controller;

import com.example.stockbank.dto.LogsResponse;
import com.example.stockbank.service.LogService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/log")

public class LogController {

    private final LogService logService;

    public LogController(LogService logService) {
        this.logService = logService;
    }

    @GetMapping
    public LogsResponse log(){
        return logService.getSuccessfulLogs();
    }
}
