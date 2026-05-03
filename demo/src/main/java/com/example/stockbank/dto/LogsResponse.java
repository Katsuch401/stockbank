package com.example.stockbank.dto;

import java.util.List;

public record LogsResponse(
        List<LogDto> log
) {
}
