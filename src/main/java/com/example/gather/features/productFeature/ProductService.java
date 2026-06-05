package com.example.gather.features.productFeature;

import com.example.gather.model.Product;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface ProductService {

    Product addProduct(Product product);

    Page<ProductDto> findAll(Pageable pageable);

    Page<ProductDto> findByProductNameIgnoreCase(String productName, Pageable pageable);

    void deleteById(int id);

    List<ProductDto> findById(int id);

    void updateProduct(ProductDto ProductDto);
}
