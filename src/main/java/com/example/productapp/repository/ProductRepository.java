package com.example.productapp.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.productapp.entity.Product;

public interface ProductRepository extends JpaRepository<Product, Long> {
}
