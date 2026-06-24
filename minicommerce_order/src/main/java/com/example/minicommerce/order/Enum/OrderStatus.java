package com.example.minicommerce.order.Enum;

public enum OrderStatus {
    PENDING,
    PAID,
    CANCELLED;

    public boolean bisaDiCancel(){
        return this == PENDING;
    }
}
