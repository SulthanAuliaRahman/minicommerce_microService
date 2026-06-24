package com.example.minicommerce.order.dto;

import java.util.UUID;

import com.example.minicommerce.order.Enum.OrderStatus;

import java.util.Objects;


public class OrderResponse {

    private UUID id;
    private String namaCustomer;
    private String emailCustomer;
    private UUID productID;
    private String productName;
    private Double price;
    private Integer jumlahDibeli;
    private OrderStatus status;

    public OrderResponse(
        UUID id,
        String namaCustomer,
        String emailCustomer,
        UUID productID,
        String productName,
        Double price,
        Integer jumlahDibeli,
        OrderStatus status
        ) {
        this.id = id;
        this.namaCustomer = namaCustomer;
        this.emailCustomer = emailCustomer;
        this.productID = productID;
        this.productName = productName;
        this.price = price;
        this.jumlahDibeli = jumlahDibeli;
        this.status = status;
    }

    public OrderResponse() {
    }

    public UUID getId() {
        return this.id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public String getNamaCustomer() {
        return this.namaCustomer;
    }

    public void setNamaCustomer(String namaCustomer) {
        this.namaCustomer = namaCustomer;
    }

    public String getEmailCustomer() {
        return this.emailCustomer;
    }

    public void setEmailCustomer(String emailCustomer) {
        this.emailCustomer = emailCustomer;
    }

    public UUID getProductID() {
        return this.productID;
    }

    public void setProductID(UUID productID) {
        this.productID = productID;
    }

    public String getProductName() {
        return this.productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public Double getPrice() {
        return this.price;
    }

    public void setPrice(Double price) {
        this.price = price;
    }

    public Integer getJumlahDibeli() {
        return this.jumlahDibeli;
    }

    public void setJumlahDibeli(Integer jumlahDibeli) {
        this.jumlahDibeli = jumlahDibeli;
    }

    public OrderStatus getStatus() {
        return this.status;
    }

    public void setStatus(OrderStatus status) {
        this.status = status;
    }

    public OrderResponse id(UUID id) {
        setId(id);
        return this;
    }

    public OrderResponse namaCustomer(String namaCustomer) {
        setNamaCustomer(namaCustomer);
        return this;
    }

    public OrderResponse emailCustomer(String emailCustomer) {
        setEmailCustomer(emailCustomer);
        return this;
    }

    public OrderResponse productID(UUID productID) {
        setProductID(productID);
        return this;
    }

    public OrderResponse productName(String productName) {
        setProductName(productName);
        return this;
    }

    public OrderResponse price(Double price) {
        setPrice(price);
        return this;
    }

    public OrderResponse jumlahDibeli(Integer jumlahDibeli) {
        setJumlahDibeli(jumlahDibeli);
        return this;
    }

    public OrderResponse status(OrderStatus status) {
        setStatus(status);
        return this;
    }

    @Override
    public boolean equals(Object o) {
        if (o == this)
            return true;
        if (!(o instanceof OrderResponse)) {
            return false;
        }
        OrderResponse orderResponse = (OrderResponse) o;
        return Objects.equals(id, orderResponse.id) && Objects.equals(namaCustomer, orderResponse.namaCustomer) && Objects.equals(emailCustomer, orderResponse.emailCustomer) && Objects.equals(productID, orderResponse.productID) && Objects.equals(productName, orderResponse.productName) && Objects.equals(price, orderResponse.price) && Objects.equals(jumlahDibeli, orderResponse.jumlahDibeli) && Objects.equals(status, orderResponse.status);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, namaCustomer, emailCustomer, productID, productName, price, jumlahDibeli, status);
    }

    @Override
    public String toString() {
        return "{" +
            " id='" + getId() + "'" +
            ", namaCustomer='" + getNamaCustomer() + "'" +
            ", emailCustomer='" + getEmailCustomer() + "'" +
            ", productID='" + getProductID() + "'" +
            ", productName='" + getProductName() + "'" +
            ", price='" + getPrice() + "'" +
            ", jumlahDibeli='" + getJumlahDibeli() + "'" +
            ", status='" + getStatus() + "'" +
            "}";
    }
    
    
}