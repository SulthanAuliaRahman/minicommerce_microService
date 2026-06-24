package com.example.minicommerce.order.Exception;

public class ProductNotFoundException extends RuntimeException {
    public ProductNotFoundException() {
            super("product tidak ditemukan");
    }
}