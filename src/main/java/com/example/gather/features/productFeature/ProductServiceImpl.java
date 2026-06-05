package com.example.gather.features.productFeature;

import com.example.gather.model.Product;
import com.example.gather.repository.ProductRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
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
                .available(product.isAvailable())
                .imgUrl(product.getImgUrl())
                .build();
    }

    @Override
    public Product addProduct(Product product) {
        return null;
    }

    @Override
    public Page<ProductDto> findAll(Pageable pageable) {
       return productRepository.findAll(pageable).map(this::mapToDto);
    }

    @Override
    public Page<ProductDto> findByProductNameIgnoreCase(String productName, Pageable pageable) {
         return productRepository.findByProductNameIgnoreCase(productName, pageable).map(this::mapToDto);
    }

    @Override
    public void deleteById(int id) {
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found with id: " + id));
        productRepository.delete(product);
    }

    @Override
    public List<ProductDto> findById(int id) {
        List <ProductDto> productDtoList = new ArrayList<>();
        Product product = productRepository.findById(id)
                        .orElseThrow(()-> new RuntimeException("product not found" + id));
        productDtoList.add(mapToDto(product));
        return productDtoList;
    }

    @Override
    public void updateProduct(ProductDto productDto) {
        Product product = productRepository.findById(productDto.getProductId())
                .orElseThrow(() -> new RuntimeException("product not found" + productDto.getProductId()));
        product.setPrice(productDto.getPrice());
        productRepository.save(product);
    }

}
