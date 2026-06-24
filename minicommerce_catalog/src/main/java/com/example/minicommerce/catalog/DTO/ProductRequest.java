package com.example.minicommerce.catalog.DTO;
import java.util.UUID;

public class ProductRequest {

    private UUID id;
    private String sku;
    private String nama;
    private Integer stock;
    private Double price;
    private String deskripsi;

    public String getNama() {
        return nama;
    }

    public Integer getStock() {
        return stock;
    }

    public Double getPrice() {
        return price;
    }

    public String getDeskripsi() {
        return deskripsi;
    }

    public String getSku(){
        return sku;
    }

    public UUID getId(){
        return id;
    }
}

