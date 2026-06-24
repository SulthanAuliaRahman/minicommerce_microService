package com.example.minicommerce.order.dto;

import java.util.UUID;
import java.util.Objects;

public class PembelianRequest {
    private UUID productId;
    private Integer jumlahDibeli;
    private Double hargaDibayar;


    public PembelianRequest() {
    }

    public PembelianRequest(UUID productId, Integer jumlahDibeli, Double hargaDibayar) {
        this.productId = productId;
        this.jumlahDibeli = jumlahDibeli;
        this.hargaDibayar = hargaDibayar;
    }

    public UUID getProductId() {
        return this.productId;
    }

    public void setProductId(UUID productId) {
        this.productId = productId;
    }

    public Integer getJumlahDibeli() {
        return this.jumlahDibeli;
    }

    public void setJumlahDibeli(Integer jumlahDibeli) {
        this.jumlahDibeli = jumlahDibeli;
    }

    public Double getHargaDibayar() {
        return this.hargaDibayar;
    }

    public void setHargaDibayar(Double hargaDibayar) {
        this.hargaDibayar = hargaDibayar;
    }

    public PembelianRequest productId(UUID productId) {
        setProductId(productId);
        return this;
    }

    public PembelianRequest jumlahDibeli(Integer jumlahDibeli) {
        setJumlahDibeli(jumlahDibeli);
        return this;
    }

    public PembelianRequest hargaDibayar(Double hargaDibayar) {
        setHargaDibayar(hargaDibayar);
        return this;
    }

    @Override
    public boolean equals(Object o) {
        if (o == this)
            return true;
        if (!(o instanceof PembelianRequest)) {
            return false;
        }
        PembelianRequest pembelianRequest = (PembelianRequest) o;
        return Objects.equals(productId, pembelianRequest.productId) && Objects.equals(jumlahDibeli, pembelianRequest.jumlahDibeli) && Objects.equals(hargaDibayar, pembelianRequest.hargaDibayar);
    }

    @Override
    public int hashCode() {
        return Objects.hash(productId, jumlahDibeli, hargaDibayar);
    }

    @Override
    public String toString() {
        return "{" +
            " productId='" + getProductId() + "'" +
            ", jumlahDibeli='" + getJumlahDibeli() + "'" +
            ", hargaDibayar='" + getHargaDibayar() + "'" +
            "}";
    }

}