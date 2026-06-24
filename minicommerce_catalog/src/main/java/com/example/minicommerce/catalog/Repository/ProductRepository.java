package com.example.minicommerce.catalog.Repository;

import com.example.minicommerce.catalog.Entity.Prouduct;

import java.util.List;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Prouduct, UUID> { 
        List<Prouduct> findByStatus(Boolean status);
}