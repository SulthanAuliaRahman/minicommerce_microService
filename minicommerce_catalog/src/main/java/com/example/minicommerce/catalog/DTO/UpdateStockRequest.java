package com.example.minicommerce.catalog.DTO;

public class UpdateStockRequest {
    private Integer stock;

    public Integer getStock(){
        return stock;
    }

    public void setStock(Integer stock){
        this.stock = stock;
    }
}