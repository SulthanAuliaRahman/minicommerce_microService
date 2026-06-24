package com.example.minicommerce.order.Repository;

import com.example.minicommerce.order.Entity.Order;

import java.util.List;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderRepository extends JpaRepository<Order, UUID> { 
}