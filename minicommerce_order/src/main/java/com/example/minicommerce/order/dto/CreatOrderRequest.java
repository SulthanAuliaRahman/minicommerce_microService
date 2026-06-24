package com.example.minicommerce.order.dto;

import java.util.UUID;

import com.example.minicommerce.order.Enum.OrderStatus;

import java.security.PublicKey;
import java.util.Objects;

public class CreatOrderRequest {
    private String namaCustomer;
    private String emailCustomer;
    private UUID productID;
    private Integer jumlahDibeli;
    private Double price; // harga di bayar nya meuren kalau misal ada  kembalian

    public CreatOrderRequest() {
    }

    public CreatOrderRequest(String namaCustomer, String emailCustomer, UUID productID, Integer jumlahDibeli, Double price) {
        this.namaCustomer = namaCustomer;
        this.emailCustomer = emailCustomer;
        this.productID = productID;
        this.jumlahDibeli = jumlahDibeli;
        this.price = price;
    }
    public void setNamaCustomer(String namaCustomer) {
        this.namaCustomer = namaCustomer;
    }
    public void setEmailCustomer(String emailCustomer) {
        this.emailCustomer = emailCustomer;
    }
    public void setProductID(UUID productID) {
        this.productID = productID;
    }
    public void setJumlahDibeli(Integer jumlahDibeli) {
        this.jumlahDibeli = jumlahDibeli;
    }

    public Double getPrice() {
        return this.price;
    }

    public void setPrice(Double price) {
        this.price = price;
    }

    public CreatOrderRequest namaCustomer(String namaCustomer) {
        setNamaCustomer(namaCustomer);
        return this;
    }

    public CreatOrderRequest emailCustomer(String emailCustomer) {
        setEmailCustomer(emailCustomer);
        return this;
    }

    public CreatOrderRequest productID(UUID productID) {
        setProductID(productID);
        return this;
    }

    public CreatOrderRequest jumlahDibeli(Integer jumlahDibeli) {
        setJumlahDibeli(jumlahDibeli);
        return this;
    }

    public CreatOrderRequest price(Double price) {
        setPrice(price);
        return this;
    }

    @Override
    public boolean equals(Object o) {
        if (o == this)
            return true;
        if (!(o instanceof CreatOrderRequest)) {
            return false;
        }
        CreatOrderRequest creatOrderRequest = (CreatOrderRequest) o;
        return Objects.equals(namaCustomer, creatOrderRequest.namaCustomer) && Objects.equals(emailCustomer, creatOrderRequest.emailCustomer) && Objects.equals(productID, creatOrderRequest.productID) && Objects.equals(jumlahDibeli, creatOrderRequest.jumlahDibeli) && Objects.equals(price, creatOrderRequest.price);
    }

    @Override
    public int hashCode() {
        return Objects.hash(namaCustomer, emailCustomer, productID, jumlahDibeli, price);
    }

    @Override
    public String toString() {
        return "{" +
            " namaCustomer='" + getNamaCustomer() + "'" +
            ", emailCustomer='" + getEmailCustomer() + "'" +
            ", productID='" + getProductID() + "'" +
            ", jumlahDibeli='" + getJumlahDibeli() + "'" +
            ", price='" + getPrice() + "'" +
            "}";
    }


    public String getNamaCustomer() {
        return this.namaCustomer;
    }

    public String getEmailCustomer() {
        return this.emailCustomer;
    }

    public UUID getProductID() {
        return this.productID;
    }

    public Integer getJumlahDibeli() {
        return this.jumlahDibeli;
    }
    
}