package com.example.gather.repository;

import com.example.gather.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ProductRepository extends JpaRepository<Product, Integer> {

    List<Product> findAll();
    List<Product> findByProductNameIgnoreCase(String productName);
}
