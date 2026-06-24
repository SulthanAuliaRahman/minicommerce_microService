package com.example.minicommerce.order.Exception;


import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import com.example.minicommerce.order.Exception.ErrorResponse;
import com.example.minicommerce.order.Exception.ProductException;

import com.example.minicommerce.order.Exception.notPendingStatusException;
import com.example.minicommerce.order.Exception.CustomeRuntimeException;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(ProductException.class)
    public ResponseEntity<ErrorResponse> handleProductException(ProductException ex) {
        return ResponseEntity.status(ex.getError().status()).body(ex.getError());
    }

    @ExceptionHandler(notPendingStatusException.class)
    public ResponseEntity<ErrorResponse> notPendingStatusException(notPendingStatusException message){
         ErrorResponse error = new ErrorResponse(409,message.getMessage());

         return ResponseEntity.status(HttpStatus.CONFLICT).body(error);
    }

    @ExceptionHandler(ProductNotFoundException.class)
    public ResponseEntity<ErrorResponse> ProductNotFoundException(ProductNotFoundException message){
         ErrorResponse error = new ErrorResponse(404,message.getMessage());

         return ResponseEntity.status(HttpStatus.NOT_FOUND).body(error);
    }

    @ExceptionHandler(CustomeRuntimeException.class)
    public ResponseEntity<ErrorResponse> customeException(CustomeRuntimeException message){

        ErrorResponse error = new ErrorResponse(403,message.getMessage());
        
        return ResponseEntity.status(HttpStatus.FORBIDDEN).body(error);
    }
}   