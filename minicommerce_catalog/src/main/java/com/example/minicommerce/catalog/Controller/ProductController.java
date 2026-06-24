package com.example.minicommerce.catalog.Controller;

import java.util.List;
import java.util.UUID;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.minicommerce.catalog.DTO.PembelianRequest;
import com.example.minicommerce.catalog.DTO.ProductRequest;
import com.example.minicommerce.catalog.DTO.ProductResponse;
import com.example.minicommerce.catalog.DTO.UpdateStockRequest;
import com.example.minicommerce.catalog.Service.ProductService;

@RestController
@RequestMapping("/api/products")
public class ProductController {

    private ProductService service;

    public ProductController(ProductService service) {
        this.service = service;
    }

    @PostMapping
    public ProductResponse create(@RequestBody ProductRequest request) {
        return service.create(request);
    }

    @GetMapping
    public List<ProductResponse> getAll() {
        return service.findAll();
    }

    @GetMapping("/{id}")
    public ProductResponse getById(@PathVariable UUID id) {

        return service.findById(id);
    }

    @PatchMapping("/{id}/stock")
    public ProductResponse updateStock(@PathVariable UUID id, @RequestBody UpdateStockRequest request){
        return service.updateStock(id,request);
    }

    @PatchMapping("/{id}/stock/tambah")
    public ProductResponse tambahStock(@PathVariable UUID id, @RequestBody UpdateStockRequest request){
        return service.tambahStock(id,request.getStock());
    }

    @PatchMapping("/{id}/status")
    public ProductResponse updateStatus(@PathVariable UUID id){
        return service.updateStatus(id);
    }

    @PostMapping("/dibeli")
    public ProductResponse terjadiPembelian(@RequestBody PembelianRequest request){
        return service.pembelian(request.getProductId(), request.getJumlahDibeli(),request.getHargaDibayar());
    }
}
