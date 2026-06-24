package com.example.minicommerce.order.Service;


import java.util.List;
import java.util.UUID;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.minicommerce.order.dto.ProductResponse;

import com.example.minicommerce.order.Exception.ProductNotFoundException;

import com.example.minicommerce.order.dto.CreatOrderRequest;
import com.example.minicommerce.order.dto.OrderResponse;
import com.example.minicommerce.order.Entity.Order;
import com.example.minicommerce.order.Repository.OrderRepository;
import com.example.minicommerce.order.client.ProductClient;

@Service
public class OrderService {

    private OrderRepository repository;
    private ProductClient productClient;
    
    public OrderService(
        OrderRepository repository,
        ProductClient productClient
    ) {
        this.repository = repository;
        this.productClient = productClient;
    }

    private OrderResponse toResponse(Order order){
        return new OrderResponse(
            order.getId(),
            order.getNamaCustomer(),
            order.getEmailCustomer(),
            order.getProductID(),
            order.getProductName(),
            order.getPrice(), 
            order.getJumlahDibeli(),
            order.getStatus()
        );
    }

    public OrderResponse create(CreatOrderRequest request){
        // POST /api/orders Buat orderbaru
        ProductResponse product = productClient.createOrder(request.getProductID(),request.getJumlahDibeli(),request.getPrice());

        Order order = new Order(
            request.getNamaCustomer(),
            request.getEmailCustomer(),
            request.getProductID(),
            product.getNama(),
            product.getPrice(), // yang di request itu harga dibayar nya
            request.getJumlahDibeli()
        );

        Order saved = repository.save(order);

        return toResponse(saved);
    }

    public List<OrderResponse> findAll(){
        //GET 	/api/orders 		Daftar orde
        return repository.findAll().stream().map(this::toResponse).toList();
    }

    public OrderResponse findById(UUID id){
        // GET 	/api/products/{id} 	Detail produk
        Order order = repository.findById(id).orElseThrow(ProductNotFoundException::new);
        return toResponse(order);
    }

    public OrderResponse diBayar(UUID id) {
        // PATCH 	/api/products/{id}/pay 	Bayar order
        Order order = repository.findById(id).orElseThrow(ProductNotFoundException::new);
        order.diBayar();
        repository.save(order);
        
        return toResponse(order);
    }

    @Transactional
    public OrderResponse diCancel(UUID id){
        // PATCH	/api/orders/{id}/cancel	Batalkan order
        Order orderan = repository.findById(id).orElseThrow(ProductNotFoundException::new);
        orderan.diCancel();
        productClient.restoreStock(orderan.getProductID(), orderan.getJumlahDibeli());
        repository.save(orderan);

        return toResponse(orderan);
    }

    
    
}