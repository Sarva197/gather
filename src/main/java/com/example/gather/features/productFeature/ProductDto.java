package com.example.gather.features.productFeature;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ProductDto {

    private Integer productId;

    private String productName;

    private double price;

    private int quantity;

    private double mrp;

    private String unit;

    private String displayName;

    private boolean isAvailable;
}
