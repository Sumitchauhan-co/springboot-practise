package com.example.test.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.test.entities.Product;

public interface ProductRepository extends JpaRepository<Product, Long> {
  
}
