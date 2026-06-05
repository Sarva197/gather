package com.example.gather.features.productFeature;

import com.example.gather.util.ApiResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.data.domain.Pageable;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("api/v1/product")
public class ProductController {

    private final ProductService productService;
    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @GetMapping
    public ApiResponse getProducts(@RequestParam(required = false) String productName,
                                   @RequestParam(defaultValue = "0") int page,
                                   @RequestParam(defaultValue = "0") int size) {
        Page<ProductDto> productDto;
        Pageable pageable = PageRequest.of(page, size);
        if(productName != null) {
            productDto = productService.findByProductNameIgnoreCase(productName, pageable);
        }else{
            productDto =  productService.findAll(pageable);
        }
        if(!productDto.isEmpty()){
            return ApiResponse.builder()
                    .statusCode(HttpStatus.OK.value())
                    .data(productDto)
                    .error(null)
                    .build();
        }else{
            return ApiResponse.builder()
                    .statusCode(HttpStatus.NOT_FOUND.value())
                    .data(new ArrayList<ProductDto>())
                    .error("Product not found")
                    .build();
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<List<ProductDto>> findById(@PathVariable int id) {
        return ResponseEntity.status(HttpStatus.OK).body(productService.findById(id));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<List<ProductDto>> deleteById(@PathVariable int id) {
        return null;
    }

    @PutMapping("/update")
    public ApiResponse updateProduct(@RequestBody ProductDto productDto) {
        productService.updateProduct(productDto);
        return ApiResponse.builder()
                .statusCode(HttpStatus.OK.value())
                .message("Product updated successfully")
                .error(null)
                .build();
    }
}
