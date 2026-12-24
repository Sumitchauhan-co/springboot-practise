package com.example.test.services;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.test.entities.Product;
import com.example.test.repositories.ProductRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ProductService {

  private final ProductRepository productRepository;

  public Product createProduct( Product product) {
    return productRepository.save(product);
  }


  public Product updateProduct(Long id, Product product) {
    Product existingProduct = productRepository.findById(id)
        .orElseThrow(() -> new RuntimeException("Product not found with " + id));

    existingProduct.setName(product.getName());
    existingProduct.setDescription(product.getDescription());
    existingProduct.setCategory(product.getCategory());
    existingProduct.setPrice(product.getPrice());
    existingProduct.setStockQuantity(product.getStockQuantity());
    
    return productRepository.save(existingProduct);
  }

  public List<Product> getProducts() {
    return productRepository.findAll();
  }

  public Product getproductById(Long id) {
    return productRepository.findById(id)
    .orElseThrow(()-> new RuntimeException("Product not found with "+id));
  }

  public void deleteProduct(Long id) {
    productRepository.deleteById(id);
  }
}
