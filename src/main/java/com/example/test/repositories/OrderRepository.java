package com.example.test.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.test.entities.Order;

public interface OrderRepository extends  JpaRepository<Order,Long>{
  
}
