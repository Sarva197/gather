package com.example.gather.features.productFeature;

import com.example.gather.model.Product;
import com.example.gather.repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class ProductServiceImpl implements ProductService {

    private final ProductRepository productRepository;
    public ProductServiceImpl(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    private ProductDto mapToDto(Product product) {
        return ProductDto.builder()
                .productId(product.getProductId())
                .productName(product.getProductName())
                .price(product.getPrice())
                .mrp(product.getMrp())
                .unit(product.getUnit())
                .displayName(product.getDisplayName())
                .isAvailable(product.isAvailable())
                .build();
    }

    @Override
    public Product addProduct(Product product) {
        return null;
    }

    @Override
    public List<ProductDto> findAll() {
       return productRepository.findAll()
                .stream()
                .map(this::mapToDto)
                .toList();
    }

    @Override
    public List<ProductDto> findByName(String productName) {
        List<Product> products = productRepository.findByProductNameIgnoreCase(productName);
        return products.stream()
                .map(this::mapToDto)
                .toList();
    }

    @Override
    public List<ProductDto> findByProductNameIgnoreCase(String name) {
        return List.of();
    }

    @Override
    public Void delete(int id) {
        return null;
    }

    @Override
    public Product findById(int id) {
        return null;
    }

}
