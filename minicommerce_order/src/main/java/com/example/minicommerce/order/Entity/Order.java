package com.example.minicommerce.order.Entity;

import java.util.UUID;
import com.example.minicommerce.order.Enum.OrderStatus;
import com.example.minicommerce.order.Exception.notPendingStatusException;
import com.example.minicommerce.order.Exception.CustomeRuntimeException;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.ForeignKey;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Email;

import java.util.Objects;

@Entity
@Table(name = "orders")
public class Order {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;
    
    @Column(nullable = false)
    private String namaCustomer;

    @Column(nullable = false)
    @Email(message = "Format email tidak valid")
    private String emailCustomer;

    @Column(nullable = false)
    private Double price; // kan bisa aja produk ganti harga (ini gunan nya juga jadi snapshot)

    //terkait Produk
    @Column(nullable = false)
    private UUID productID; // barang dibeli harus ada 
    
    @Column(nullable = false)
    private String productName;

    @Column(nullable = false)
    private Integer jumlahDibeli;
    
    @Enumerated(EnumType.STRING)
    private OrderStatus status;

    public Order(
        String namaCustomer,
        String emailCustomer,
        UUID productID,
        String productName,
        Double price,
        Integer jumlahDibeli
    ){
        if (productID == null) {
            throw new CustomeRuntimeException("tidak ada produk nya");
        }

        if (productName.isEmpty()) {
            throw new CustomeRuntimeException("produk apa yang dibeli?");
        }

        if (namaCustomer.isEmpty()) {
            throw new CustomeRuntimeException("siapa yang beli?");
        }

        if (emailCustomer.isEmpty()) {
            throw new CustomeRuntimeException("email belum disi");
        }

        if (jumlahDibeli <= 0) {
            throw new CustomeRuntimeException("berapa jumlah yang dibeli nya?");
        }

        if (price < 0) {
            //kalau 0 bisa aja kan lagi buy 1 get 1 
            throw new CustomeRuntimeException("Harga tidak mungkin negatif");
        }
        this.productID = productID;
        this.productName = productName;
        this.price = price;
        this.namaCustomer = namaCustomer;
        this.emailCustomer = emailCustomer;
        this.jumlahDibeli = jumlahDibeli;
        
        this.status = status.PENDING;
    }

    public void diBayar(){
        if (this.getStatus() != OrderStatus.PENDING) {
            //  tidak bisa dibayar
            // berarti sudah di cancle atau di bayar
            throw new notPendingStatusException();
        }

        this.status = OrderStatus.PAID;

    }

    public void diCancel(){
        if (this.getStatus() != OrderStatus.PENDING) {
            // tidak bisa diCancel
            // berarti sudah di cancel atau di bayar
            throw new notPendingStatusException();
        }

        this.status = OrderStatus.CANCELLED;
    }

    public Order() {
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

    public Double getPrice() {
        return this.price;
    }

    public void setPrice(Double price) {
        this.price = price;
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

    public Order id(UUID id) {
        setId(id);
        return this;
    }

    public Order namaCustomer(String namaCustomer) {
        setNamaCustomer(namaCustomer);
        return this;
    }

    public Order emailCustomer(String emailCustomer) {
        setEmailCustomer(emailCustomer);
        return this;
    }

    public Order price(Double price) {
        setPrice(price);
        return this;
    }

    public Order productID(UUID productID) {
        setProductID(productID);
        return this;
    }

    public Order productName(String productName) {
        setProductName(productName);
        return this;
    }

    public Order jumlahDibeli(Integer jumlahDibeli) {
        setJumlahDibeli(jumlahDibeli);
        return this;
    }

    public Order status(OrderStatus status) {
        setStatus(status);
        return this;
    }

    @Override
    public boolean equals(Object o) {
        if (o == this)
            return true;
        if (!(o instanceof Order)) {
            return false;
        }
        Order order = (Order) o;
        return Objects.equals(id, order.id) && Objects.equals(namaCustomer, order.namaCustomer) && Objects.equals(emailCustomer, order.emailCustomer) && Objects.equals(price, order.price) && Objects.equals(productID, order.productID) && Objects.equals(productName, order.productName) && Objects.equals(jumlahDibeli, order.jumlahDibeli) && Objects.equals(status, order.status);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, namaCustomer, emailCustomer, price, productID, productName, jumlahDibeli, status);
    }

    @Override
    public String toString() {
        return "{" +
            " id='" + getId() + "'" +
            ", namaCustomer='" + getNamaCustomer() + "'" +
            ", emailCustomer='" + getEmailCustomer() + "'" +
            ", price='" + getPrice() + "'" +
            ", productID='" + getProductID() + "'" +
            ", productName='" + getProductName() + "'" +
            ", jumlahDibeli='" + getJumlahDibeli() + "'" +
            ", status='" + getStatus() + "'" +
            "}";
    }
    
}
