package com.example.minicommerce.catalog.exception;

public record ErrorResponse(
    Integer status,
    String message
) {
    
}