package com.example.test.services;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;

import com.example.test.dto.OrderItemRequest;
import com.example.test.dto.OrderRequest;
import com.example.test.entities.Order;
import com.example.test.entities.OrderItem;
import com.example.test.entities.Product;
import com.example.test.repositories.OrderRepository;
import com.example.test.repositories.ProductRepository;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class OrderService {
  private final OrderRepository orderRepository;
  private final ProductRepository productRepository;

  @Transactional
  public Order createOrder(OrderRequest orderRequest) {
    List<OrderItem> orderItems = new ArrayList<>();
    BigDecimal totalPrice = BigDecimal.ZERO;

    Order order = new Order();

    order.setCustomerName(orderRequest.getCustomerName());
    order.setCustomerEmail(orderRequest.getCustomerEmail());
    order.setStatus("CONFIRMED");

    for (OrderItemRequest itemRequest : orderRequest.getItems()) {
      Product product = productRepository.findById(itemRequest.getProductId())
          .orElseThrow(() -> new RuntimeException("Product not found with id " + itemRequest.getProductId()));

      // Check the product stock
      if (product.getStockQuantity() < itemRequest.getQuantity()) {
        throw new RuntimeException("Not enough stock for " + itemRequest.getProductId());
      }

      // Calculate total price
      BigDecimal priceOfItem = product.getPrice().multiply(BigDecimal.valueOf(itemRequest.getQuantity()));
      totalPrice = totalPrice.add(priceOfItem);

      product.setStockQuantity(product.getStockQuantity() - itemRequest.getQuantity());

      productRepository.save(product);

      // Builder pattern to make new obj
      OrderItem orderItem = OrderItem.builder()
          .order(order)
          .product(product)
          .quantity(itemRequest.getQuantity())
          .priceAtPurchase(product.getPrice())
          .build();

      orderItems.add(orderItem);

      order.setTotalPrice(totalPrice);
      order.setOrderItems(orderItems);

    }

    return orderRepository.save(order);
  }
  
  public List<Order> getOrders() {
    return orderRepository.findAll();
  }

  public Order getOrderById(Long id) {
    return orderRepository.findById(id)
    .orElseThrow(()-> new RuntimeException("Order not found with "+id));
  }
}
