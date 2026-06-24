package com.example.minicommerce.order.dto;

import java.util.UUID;

import com.example.minicommerce.order.Enum.OrderStatus;

import java.security.PublicKey;
import java.util.Objects;

public class OrderRequest {
    private UUID id;
    private String namaCustomer;
    private String emailCustomer;
    private Double price;
    private UUID productID;
    private String productName;
    private Integer jumlahDibeli;
    private OrderStatus status;

    public UUID getId() {
        return this.id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public String getNamaCustomer() {
        return this.namaCustomer;
    }

    public String getEmailCustomer() {
        return this.emailCustomer;
    }

    public Double getPrice() {
        return this.price;
    }

    public UUID getProductID() {
        return this.productID;
    }

    public String getProductName(){
        return this.productName;
    }

    public Integer getJumlahDibeli() {
        return this.jumlahDibeli;
    }

    public OrderStatus getStatus() {
        return this.status;
    }


    
}