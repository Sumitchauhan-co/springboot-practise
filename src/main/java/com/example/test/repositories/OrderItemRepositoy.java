package com.example.test.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.test.entities.OrderItem;

public interface OrderItemRepositoy extends JpaRepository<OrderItem,Long> {
  
}
