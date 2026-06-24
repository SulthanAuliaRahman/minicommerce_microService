package com.example.minicommerce.order.Controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.PathVariable;


import com.example.minicommerce.order.dto.CreatOrderRequest;
import com.example.minicommerce.order.dto.OrderRequest;
import com.example.minicommerce.order.dto.OrderResponse;
import com.example.minicommerce.order.Entity.Order;
import com.example.minicommerce.order.Service.OrderService;
import com.example.minicommerce.order.Service.OrderService;
import com.example.minicommerce.order.dto.GetDetailedOrderRequest;

import java.util.List;
import java.util.UUID;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.RequestBody;



@RestController
@RequestMapping("/api/order")
public class OrderController {

    private OrderService service;

    public OrderController(OrderService service) {
        this.service = service;
    }

    @PostMapping
    public OrderResponse create(@RequestBody CreatOrderRequest request) {
        return service.create(request);
    }
    
    @GetMapping
    public List<OrderResponse> getAllOrder() {
        return service.findAll();
    }

    @GetMapping("/{id}")
    public OrderResponse getDetailOrder(@PathVariable UUID id) {
        return service.findById(id);
    }
    
    @PatchMapping("{id}/pay")
    public OrderResponse bayarOrder(@PathVariable UUID id){
        return service.diBayar(id);
    }

    @PatchMapping("{id}/cancel")
    public OrderResponse cancelOrder(@PathVariable UUID id){
        return service.diCancel(id);

    }
}