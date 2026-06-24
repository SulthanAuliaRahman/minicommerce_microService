package com.example.minicommerce.catalog.Service;

import java.util.List;
import java.util.UUID;

import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PostMapping;

import com.example.minicommerce.catalog.DTO.ProductRequest;
import com.example.minicommerce.catalog.DTO.ProductResponse;
import com.example.minicommerce.catalog.DTO.UpdateStockRequest;
import com.example.minicommerce.catalog.Entity.Prouduct;
import com.example.minicommerce.catalog.Repository.ProductRepository;
import com.example.minicommerce.catalog.exception.ProductNotFoundException;

@Service
public class ProductService {

    private ProductRepository repository;

    public ProductService(ProductRepository repository) {
        this.repository = repository;
    }

    private ProductResponse toResponse(Prouduct product) {

        return new ProductResponse(
                product.getId(),
                product.getSku(),
                product.getNama(),
                product.getStock(),
                product.getPrice(),
                product.getDeskripsi(),
                product.getStatus()
        );
    }

    public ProductResponse create(ProductRequest request) {
        // POST /api/products  Buat produk baru
        Prouduct product = new Prouduct(
                request.getSku(),
                request.getNama(),
                request.getStock(),
                request.getPrice(),
                request.getDeskripsi()
        );

        Prouduct saved = repository.save(product);

        return toResponse(saved);
    }

    public List<ProductResponse> findAll() {
        // GET 	/api/products 	Daftar produk
        return repository.findAll().stream().map(this::toResponse).toList();
    }

    public List<ProductResponse> findActiveProduct(){
        // untuk seluruh yang bisa di beli
        return repository.findByStatus(true).stream().map(this::toResponse).toList();
    }

    public ProductResponse findById(UUID id) {
        // GET 	/api/products/{id} 	Detail produk
        Prouduct product = repository.findById(id).orElseThrow(ProductNotFoundException::new);
        
        return toResponse(product);
    }
    
    public ProductResponse updateStock(UUID id,UpdateStockRequest request) {
        // PATCH 	/api/products/{id}/stock 	Update stok
        Prouduct product = repository.findById(id).orElseThrow(ProductNotFoundException::new);
        product.setStock(request.getStock());
        Prouduct save = repository.save(product);
        
        return toResponse(save);
    }

    public ProductResponse tambahStock(UUID id,Integer jumlah) {
        // ketika di cancel pakai ini
        Prouduct product = repository.findById(id).orElseThrow(ProductNotFoundException::new);
        product.addStock(jumlah);
        repository.save(product);

        return toResponse(product);
    }

    
    public ProductResponse pembelian(UUID id,Integer jumlahDibeli,Double price) {
        ///POST {id}/dibeli
        Prouduct product = repository.findById(id).orElseThrow(ProductNotFoundException::new);
        product.dibeli(jumlahDibeli,price);
        repository.save(product);
        
        return toResponse(product);
    }

    public ProductResponse updateStatus(UUID id) {
        // PATCH 	/api/products/{id}/stock 	Update stok
        Prouduct product = repository.findById(id).orElseThrow(ProductNotFoundException::new);
        product.setStatus(!product.getStatus()); // kebalikan true -> false -> true
        Prouduct save = repository.save(product);

        return toResponse(save);
    }

    
}