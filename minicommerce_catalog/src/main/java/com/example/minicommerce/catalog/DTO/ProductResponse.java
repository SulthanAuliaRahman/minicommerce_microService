package com.example.minicommerce.catalog.DTO;
import java.util.Objects;
import java.util.UUID;

public class ProductResponse {

    private UUID id;
    private String sku;
    private String nama;
    private Integer stock;
    private Double price;
    private String deskripsi;
    private  Boolean status;

    public ProductResponse(
            UUID id,
            String sku,
            String nama,
            Integer stock,
            Double price,
            String deskripsi,
            Boolean status) {

        this.id = id;
        this.sku = sku;
        this.nama = nama;
        this.stock = stock;
        this.price = price;
        this.deskripsi = deskripsi;
        this.status = status;
    }


    public ProductResponse() {
    }

    public UUID getId() {
        return this.id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public String getSku() {
        return this.sku;
    }

    public void setSku(String sku) {
        this.sku = sku;
    }

    public String getNama() {
        return this.nama;
    }

    public void setNama(String nama) {
        this.nama = nama;
    }

    public Integer getStock() {
        return this.stock;
    }

    public void setStock(Integer stock) {
        this.stock = stock;
    }

    public Double getPrice() {
        return this.price;
    }

    public void setPrice(Double price) {
        this.price = price;
    }

    public String getDeskripsi() {
        return this.deskripsi;
    }

    public void setDeskripsi(String deskripsi) {
        this.deskripsi = deskripsi;
    }

    public Boolean isStatus() {
        return this.status;
    }

    public Boolean getStatus() {
        return this.status;
    }

    public void setStatus(Boolean status) {
        this.status = status;
    }

    public ProductResponse id(UUID id) {
        setId(id);
        return this;
    }

    public ProductResponse sku(String sku) {
        setSku(sku);
        return this;
    }

    public ProductResponse nama(String nama) {
        setNama(nama);
        return this;
    }

    public ProductResponse stock(Integer stock) {
        setStock(stock);
        return this;
    }

    public ProductResponse price(Double price) {
        setPrice(price);
        return this;
    }

    public ProductResponse deskripsi(String deskripsi) {
        setDeskripsi(deskripsi);
        return this;
    }

    public ProductResponse status(Boolean status) {
        setStatus(status);
        return this;
    }

    @Override
    public boolean equals(Object o) {
        if (o == this)
            return true;
        if (!(o instanceof ProductResponse)) {
            return false;
        }
        ProductResponse productResponse = (ProductResponse) o;
        return Objects.equals(id, productResponse.id) && Objects.equals(sku, productResponse.sku) && Objects.equals(nama, productResponse.nama) && Objects.equals(stock, productResponse.stock) && Objects.equals(price, productResponse.price) && Objects.equals(deskripsi, productResponse.deskripsi) && Objects.equals(status, productResponse.status);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, sku, nama, stock, price, deskripsi, status);
    }

    @Override
    public String toString() {
        return "{" +
            " id='" + getId() + "'" +
            ", sku='" + getSku() + "'" +
            ", nama='" + getNama() + "'" +
            ", stock='" + getStock() + "'" +
            ", price='" + getPrice() + "'" +
            ", deskripsi='" + getDeskripsi() + "'" +
            ", status='" + isStatus() + "'" +
            "}";
    }
    
    
}