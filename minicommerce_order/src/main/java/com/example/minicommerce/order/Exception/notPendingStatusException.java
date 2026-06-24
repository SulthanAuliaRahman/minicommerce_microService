package com.example.minicommerce.order.Exception;

public class notPendingStatusException extends RuntimeException {
    public notPendingStatusException() {
        super("Status Bukan Pending");
    }
}