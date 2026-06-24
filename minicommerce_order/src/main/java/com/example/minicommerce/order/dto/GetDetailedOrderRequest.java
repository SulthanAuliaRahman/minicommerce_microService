package com.example.minicommerce.order.dto;

import java.util.UUID;
import java.util.Objects;

public class GetDetailedOrderRequest {
    private UUID productID;

    public GetDetailedOrderRequest() {
    }

    public GetDetailedOrderRequest(UUID productID) {
        this.productID = productID;
    }

    public UUID getProductID() {
        return this.productID;
    }

    public void setProductID(UUID productID) {
        this.productID = productID;
    }

    public GetDetailedOrderRequest productID(UUID productID) {
        setProductID(productID);
        return this;
    }

    @Override
    public boolean equals(Object o) {
        if (o == this)
            return true;
        if (!(o instanceof GetDetailedOrderRequest)) {
            return false;
        }
        GetDetailedOrderRequest getDetailedOrderRequest = (GetDetailedOrderRequest) o;
        return Objects.equals(productID, getDetailedOrderRequest.productID);
    }


    @Override
    public String toString() {
        return "{" +
            " productID='" + getProductID() + "'" +
            "}";
    }
}