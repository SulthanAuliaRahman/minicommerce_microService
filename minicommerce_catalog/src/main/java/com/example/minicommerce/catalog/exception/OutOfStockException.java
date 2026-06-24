package com.example.minicommerce.catalog.exception;

public class OutOfStockException extends RuntimeException {
    public OutOfStockException() {
        super("Stock Tidak Mencukupi");
    }
}