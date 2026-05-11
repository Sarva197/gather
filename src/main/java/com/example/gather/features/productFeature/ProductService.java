package com.example.gather.features.productFeature;

import com.example.gather.model.Product;

import java.util.List;

public interface ProductService {

    Product addProduct(Product product);

    List<ProductDto> findAll();

    List<ProductDto> findByName(String name);

    List<ProductDto> findByProductNameIgnoreCase(String productName);

    Void delete(int id);

    Product findById(int id);

}
