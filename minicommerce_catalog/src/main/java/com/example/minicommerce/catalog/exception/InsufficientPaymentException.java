package com.example.minicommerce.catalog.exception;

public class InsufficientPaymentException extends RuntimeException {
    public InsufficientPaymentException() {
        super("Duit tidak cukup");
    }
}