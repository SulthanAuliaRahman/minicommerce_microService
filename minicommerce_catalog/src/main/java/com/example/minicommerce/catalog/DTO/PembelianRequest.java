package com.example.minicommerce.catalog.DTO;
import java.util.Objects;
import java.util.UUID;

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

    public PembelianRequest productId(UUID productId) {
        setProductId(productId);
        return this;
    }

    public PembelianRequest(Integer jumlahDibeli, Double hargaDibayar) {
        this.jumlahDibeli = jumlahDibeli;
        this.hargaDibayar = hargaDibayar;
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
        return Objects.equals(jumlahDibeli, pembelianRequest.jumlahDibeli) && Objects.equals(hargaDibayar, pembelianRequest.hargaDibayar);
    }

    @Override
    public int hashCode() {
        return Objects.hash(jumlahDibeli, hargaDibayar);
    }

    @Override
    public String toString() {
        return "{" +
            " jumlahDibeli='" + getJumlahDibeli() + "'" +
            ", hargaDibayar='" + getHargaDibayar() + "'" +
            "}";
    }
    

}
