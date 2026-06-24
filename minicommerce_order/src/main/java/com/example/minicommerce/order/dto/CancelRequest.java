package com.example.minicommerce.order.dto;

import java.util.Objects;
import java.util.UUID;

public class CancelRequest {
    private UUID productId;
    private Integer stock;

    public CancelRequest() {
    }

    public CancelRequest(UUID productId, Integer jumlahDiCancel) {
        this.productId = productId;
        this.stock = jumlahDiCancel;
    }

    public UUID getProductId() {
        return this.productId;
    }

    public Integer getStock(){
        return this.stock;
    }

}