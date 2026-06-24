package com.example.minicommerce.order.Exception;

public record ErrorResponse(
    Integer status,
    String message
) {
}