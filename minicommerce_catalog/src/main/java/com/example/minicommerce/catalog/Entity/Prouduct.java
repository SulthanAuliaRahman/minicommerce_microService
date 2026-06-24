package com.example.minicommerce.catalog.Entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.util.Objects;
import java.util.UUID;
import java.util.function.DoubleBinaryOperator;

import com.example.minicommerce.catalog.exception.CustomeRuntimeException;
import com.example.minicommerce.catalog.exception.InactiveProductException;
import com.example.minicommerce.catalog.exception.InsufficientPaymentException;
import com.example.minicommerce.catalog.exception.OutOfStockException;

@Entity
@Table(name = "products")
public class Prouduct {
    
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(unique = true, nullable = false) //SKU wajib unik — tidak boleh duplikat
    private String sku;

    @Column(nullable = false)
    private String nama;
    private Integer stock;
    private Double price;
    private String deskripsi;
    private Boolean status;

    public Prouduct(
        String sku,String nama,
        Integer stock, Double price,
        String deskripsi
    ) {

        if (nama.isEmpty()){
            // Name wajib diisi, price harus > 0
            throw new CustomeRuntimeException("Nama Wajib diisi");
        }

        if (price < 0){
            //price harus > 0
            throw new CustomeRuntimeException("Harga harus lebih dari 0");
        }

        if (stock < 0){
            // Stock minimal 0 (tidak boleh negatif)
            throw new CustomeRuntimeException("stock tidak boleh negatif");
        }

        this.sku = sku;
        this.nama = nama;
        this.stock = stock;
        this.price = price;
        this.deskripsi = deskripsi;
        this.status = true; // Status hanya ACTIVE atau INACTIVE & Status default saat create: ACTIVE
    }

    protected Prouduct() {
    }

    public void addStock(int jumlah) {
        this.stock += jumlah;
    }

    public void dibeli(int jumlah, Double price) {
        if (this.stock < jumlah) {
            throw new OutOfStockException();
        }

        if (this.getPrice() > price) {
            throw new InsufficientPaymentException();
        }

        if (this.getStatus() ==false) {
           throw new InactiveProductException(); 
        }

        this.stock -= jumlah;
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

    public Prouduct id(UUID id) {
        setId(id);
        return this;
    }

    public Prouduct sku(String sku) {
        setSku(sku);
        return this;
    }

    public Prouduct nama(String nama) {
        setNama(nama);
        return this;
    }

    public Prouduct stock(Integer stock) {
        setStock(stock);
        return this;
    }

    public Prouduct price(Double price) {
        setPrice(price);
        return this;
    }

    public Prouduct deskripsi(String deskripsi) {
        setDeskripsi(deskripsi);
        return this;
    }

    public Prouduct status(Boolean status) {
        setStatus(status);
        return this;
    }

    @Override
    public boolean equals(Object o) {
        if (o == this)
            return true;
        if (!(o instanceof Prouduct)) {
            return false;
        }
        Prouduct prouduct = (Prouduct) o;
        return Objects.equals(id, prouduct.id) && Objects.equals(sku, prouduct.sku) && Objects.equals(nama, prouduct.nama) && Objects.equals(stock, prouduct.stock) && Objects.equals(price, prouduct.price) && Objects.equals(deskripsi, prouduct.deskripsi) && Objects.equals(status, prouduct.status);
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