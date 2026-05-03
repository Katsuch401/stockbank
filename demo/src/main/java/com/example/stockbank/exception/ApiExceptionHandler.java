package com.example.stockbank.exception;

import com.example.stockbank.dto.ApiErrorResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.Instant;

@RestControllerAdvice
public class ApiExceptionHandler {

    @ExceptionHandler(WalletNotFoundException.class)
    public ResponseEntity<ApiErrorResponse> handleWalletNotFound(
            WalletNotFoundException e
    ) {
        return buildError(HttpStatus.NOT_FOUND, e);
    }

    @ExceptionHandler(StockNotFoundException.class)
    public ResponseEntity<ApiErrorResponse> handleStockNotFound(
            StockNotFoundException e
    ) {
        return buildError(HttpStatus.NOT_FOUND, e);
    }

    @ExceptionHandler(NoStockInBankException.class)
    public ResponseEntity<ApiErrorResponse> handleNoStockInBank(
            NoStockInBankException e
    ){
        return buildError(HttpStatus.BAD_REQUEST, e);
    }

    @ExceptionHandler(NoStockInWalletException.class)
    public ResponseEntity<ApiErrorResponse> handleNoStockInWallet(
            NoStockInWalletException e
    ){
        return buildError(HttpStatus.BAD_REQUEST, e);
    }

    private ResponseEntity<ApiErrorResponse> buildError(
            HttpStatus status,
            BusinessException ex
    ) {
      return ResponseEntity
              .status(status)
              .body(
                      new ApiErrorResponse(
                              ex.errorCode(),
                              ex.getMessage(),
                              status.value(),
                              Instant.now()
                      )
              );
    }
}
