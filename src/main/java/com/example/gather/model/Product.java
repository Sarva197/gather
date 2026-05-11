package com.example.gather.model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "product")
@Data
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "product_id")
    private int productId;

    @Column(name = "product_name", nullable = false, length = 100)
    private String productName;

    @Column(name = "price", nullable = false)
    private double price;

    @Column(name = "quantity", nullable = false)
    private int quantity;

    @Column(name = "mrp")
    private double mrp;

    @Column(name = "unit", length = 20)
    private String unit;

    @Column(name = "product_source", length = 100)
    private String productSource;

    @Column(name = "img_url", length = 255)
    private String imgUrl;

    @Column(name = "group_id")
    private int groupId;

    @Column(name = "display_name", length = 150)
    private String displayName;

    @Column(name = "is_available", nullable = false)
    private boolean isAvailable;

    @Column(name = "unavailable_quantity")
    private int unavailableQuantity;
}