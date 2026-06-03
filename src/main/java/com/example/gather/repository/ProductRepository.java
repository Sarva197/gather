package com.example.gather.repository;

import com.example.gather.model.Product;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ProductRepository extends JpaRepository<Product, Integer> {

    Page<Product> findAll(Pageable pageable);
    Page<Product> findByProductNameIgnoreCase(String productName, Pageable pageable);
}
