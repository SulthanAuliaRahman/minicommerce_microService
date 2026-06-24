package com.example.minicommerce.order.Exception;


import com.example.minicommerce.order.Exception.ErrorResponse;;
public class ProductException extends RuntimeException {

    private ErrorResponse error;

    public ProductException(ErrorResponse error) {
        super(error.message());
        this.error = error;
    }

    public ErrorResponse getError() {
        return error;
    }
}