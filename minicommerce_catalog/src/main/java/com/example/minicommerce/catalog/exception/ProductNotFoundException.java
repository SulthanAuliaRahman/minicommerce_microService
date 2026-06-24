package com.example.minicommerce.catalog.exception;

public class ProductNotFoundException extends RuntimeException {
    public ProductNotFoundException() {
        super("Product dengan tidak ditemukan");
    }
}