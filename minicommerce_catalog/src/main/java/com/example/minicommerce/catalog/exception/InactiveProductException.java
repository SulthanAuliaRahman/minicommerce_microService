package com.example.minicommerce.catalog.exception;

public class InactiveProductException extends RuntimeException {
    public InactiveProductException() {
        super("Product tidak dijual");
    }
}